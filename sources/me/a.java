package me;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.View;
import androidx.activity.j;
import io.flutter.Log;
import io.flutter.embedding.engine.systemchannels.PlatformChannel;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public class a implements PlatformChannel.PlatformMessageHandler {

    /* renamed from: a */
    public final /* synthetic */ e f304371a;

    public a(e eVar) {
        this.f304371a = eVar;
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public boolean clipboardHasStrings() {
        ClipDescription primaryClipDescription;
        ClipboardManager clipboardManager = (ClipboardManager) this.f304371a.f304379a.getSystemService("clipboard");
        if (clipboardManager.hasPrimaryClip() && (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) != null) {
            return primaryClipDescription.hasMimeType("text/*");
        }
        return false;
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public CharSequence getClipboardData(PlatformChannel.ClipboardContentFormat clipboardContentFormat) throws FileNotFoundException {
        Activity activity = this.f304371a.f304379a;
        ClipboardManager clipboardManager = (ClipboardManager) activity.getSystemService("clipboard");
        if (!clipboardManager.hasPrimaryClip()) {
            return null;
        }
        try {
            ClipData primaryClip = clipboardManager.getPrimaryClip();
            if (primaryClip == null) {
                return null;
            }
            if (clipboardContentFormat != null && clipboardContentFormat != PlatformChannel.ClipboardContentFormat.PLAIN_TEXT) {
                return null;
            }
            ClipData.Item itemAt = primaryClip.getItemAt(0);
            if (itemAt.getUri() != null) {
                activity.getContentResolver().openTypedAssetFileDescriptor(itemAt.getUri(), "text/*", null);
            }
            return itemAt.coerceToText(activity);
        } catch (FileNotFoundException unused) {
            return null;
        } catch (SecurityException e16) {
            Log.w("SkylinePlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", e16);
            return null;
        }
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public void playSystemSound(PlatformChannel.SoundType soundType) {
        e eVar = this.f304371a;
        eVar.getClass();
        if (soundType == PlatformChannel.SoundType.CLICK) {
            eVar.f304379a.getWindow().getDecorView().playSoundEffect(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public void popSystemNavigator() {
        e eVar = this.f304371a;
        d dVar = eVar.f304381c;
        Activity activity = eVar.f304379a;
        if (!(activity instanceof j)) {
            activity.finish();
        } else {
            try {
                ((j) activity).getOnBackPressedDispatcher().c();
            } catch (Exception unused) {
            }
        }
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public void restoreSystemUiOverlays() {
        this.f304371a.b();
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public void setApplicationSwitcherDescription(PlatformChannel.AppSwitcherDescription description) {
        e eVar = this.f304371a;
        if (eVar.f304381c != null) {
            o.g(description, "description");
            return;
        }
        int i16 = Build.VERSION.SDK_INT;
        Activity activity = eVar.f304379a;
        if (i16 < 28) {
            activity.setTaskDescription(new ActivityManager.TaskDescription(description.label, (Bitmap) null, description.color));
        }
        if (i16 >= 28) {
            activity.setTaskDescription(new ActivityManager.TaskDescription(description.label, 0, description.color));
        }
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public void setClipboardData(String str) {
        ((ClipboardManager) this.f304371a.f304379a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", str));
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public void setFrameworkHandlesBack(boolean z16) {
        this.f304371a.f304381c.getClass();
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public void setPreferredOrientations(int i16) {
        this.f304371a.f304379a.setRequestedOrientation(i16);
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public void setSystemUiChangeListener() {
        e eVar = this.f304371a;
        View decorView = eVar.f304379a.getWindow().getDecorView();
        decorView.setOnSystemUiVisibilityChangeListener(new b(eVar, decorView));
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public void setSystemUiOverlayStyle(PlatformChannel.SystemChromeStyle systemChromeStyle) {
        this.f304371a.a(systemChromeStyle);
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public void share(String str) {
        e eVar = this.f304371a;
        eVar.getClass();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        Activity activity = eVar.f304379a;
        Intent intentCreateChooser = Intent.createChooser(intent, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentCreateChooser);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/luggage/skyline/plugin/SkylinePlatformPlugin", oa.a.SHARE, "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/luggage/skyline/plugin/SkylinePlatformPlugin", oa.a.SHARE, "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public void showSystemOverlays(List list) {
        e eVar = this.f304371a;
        eVar.getClass();
        int i16 = list.size() == 0 ? 5894 : 1798;
        for (int i17 = 0; i17 < list.size(); i17++) {
            int i18 = c.f304377b[((PlatformChannel.SystemUiOverlay) list.get(i17)).ordinal()];
            if (i18 == 1) {
                i16 &= -5;
            } else if (i18 == 2) {
                i16 = i16 & (-513) & (-3);
            }
        }
        eVar.f304383e = i16;
        eVar.b();
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public void showSystemUiMode(PlatformChannel.SystemUiMode systemUiMode) {
        int i16;
        e eVar = this.f304371a;
        eVar.getClass();
        if (systemUiMode == PlatformChannel.SystemUiMode.LEAN_BACK) {
            i16 = 1798;
        } else if (systemUiMode == PlatformChannel.SystemUiMode.IMMERSIVE) {
            i16 = 3846;
        } else if (systemUiMode == PlatformChannel.SystemUiMode.IMMERSIVE_STICKY) {
            i16 = 5894;
        } else if (systemUiMode != PlatformChannel.SystemUiMode.EDGE_TO_EDGE || Build.VERSION.SDK_INT < 29) {
            return;
        } else {
            i16 = 1792;
        }
        eVar.f304383e = i16;
        eVar.b();
    }

    @Override // io.flutter.embedding.engine.systemchannels.PlatformChannel.PlatformMessageHandler
    public void vibrateHapticFeedback(PlatformChannel.HapticFeedbackType hapticFeedbackType) {
        View decorView = this.f304371a.f304379a.getWindow().getDecorView();
        int i16 = c.f304376a[hapticFeedbackType.ordinal()];
        if (i16 == 1) {
            decorView.performHapticFeedback(0);
            return;
        }
        if (i16 == 2) {
            decorView.performHapticFeedback(1);
            return;
        }
        if (i16 == 3) {
            decorView.performHapticFeedback(3);
        } else if (i16 == 4) {
            decorView.performHapticFeedback(6);
        } else {
            if (i16 != 5) {
                return;
            }
            decorView.performHapticFeedback(4);
        }
    }
}
