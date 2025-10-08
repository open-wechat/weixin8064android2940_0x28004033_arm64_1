package dw4;

import android.content.Context;
import android.media.AudioManager;
import android.os.SystemClock;
import android.os.Vibrator;
import android.provider.Settings;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes12.dex */
public class c {

    /* renamed from: a */
    public AccessibilityManager f216877a;

    /* renamed from: b */
    public final Context f216878b;

    /* renamed from: c */
    public TextToSpeech f216879c = null;

    /* renamed from: d */
    public Vibrator f216880d;

    /* renamed from: e */
    public boolean f216881e;

    /* renamed from: f */
    public long f216882f;

    public c(Context context) {
        this.f216878b = context;
        this.f216877a = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public static final c f() {
        return b.f216875a;
    }

    public final void a(View view, int i16, String str) {
        Context context;
        if (!g(true) || (context = this.f216878b) == null || view == null) {
            return;
        }
        int iMax = Math.max(i16, 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(context.getResources().getQuantityString(R.plurals.d, iMax, Integer.valueOf(iMax)));
        if (arrayList.size() <= 0) {
            return;
        }
        Iterator it = arrayList.iterator();
        String str2 = "";
        while (it.hasNext()) {
            str2 = str2 + ((String) it.next()) + ",";
        }
        view.setContentDescription(str2);
    }

    public final void b(View view, String str, int i16, String str2, String str3) {
        Context context;
        if (!g(true) || (context = this.f216878b) == null || view == null || str == null || str2 == null || str3 == null) {
            return;
        }
        d dVar = new d();
        dVar.a(str);
        if (i16 > 0) {
            dVar.a(context.getResources().getQuantityString(R.plurals.e, 1, Integer.valueOf(i16)));
        }
        dVar.a(str2);
        dVar.a(str3);
        dVar.b(view);
    }

    public final void c(View view, TextView textView, TextView textView2, TextView textView3, String str, TextView textView4, boolean z16, TextView textView5, String str2, String str3, int i16) {
        Context context;
        if (!g(true) || (context = this.f216878b) == null || view == null || textView == null || textView2 == null || textView3 == null || textView5 == null) {
            return;
        }
        d dVar = new d();
        dVar.a(textView.getText().toString());
        dVar.a(str);
        if (textView4 != null && textView4.getText() != null) {
            dVar.a(textView4.getText().toString());
        }
        if (z16) {
            dVar.a(context.getString(R.string.bkv));
        }
        if (i16 == 1) {
            dVar.a(context.getString(R.string.bkt));
        } else if (i16 > 1) {
            dVar.a(context.getString(R.string.bku));
        }
        if (textView3.getText() != null) {
            dVar.a(textView3.getText().toString());
        }
        if (textView2.getText() != null) {
            dVar.a(textView2.getText().toString());
        }
        if (textView5.getText() != null) {
            dVar.a(textView5.getText().toString());
        }
        if (str2 != null) {
            dVar.a(str2);
        }
        if (str3 != null) {
            dVar.a(str3);
        }
        dVar.b(view);
    }

    public final void d(View view, String str, String str2, int i16) {
        Context context;
        if (!g(true) || view == null || x8.K0(str) || (context = this.f216878b) == null) {
            return;
        }
        d dVar = new d();
        dVar.a(str);
        int i17 = 0;
        if (!x8.K0(str2)) {
            try {
                int iO = x8.O(str2, 0);
                if (iO > 0) {
                    i17 = iO;
                }
            } catch (Exception unused) {
            }
        }
        if (i17 > 0) {
            dVar.a(context.getResources().getQuantityString(R.plurals.a5, 1, Integer.valueOf(i17)));
        }
        dVar.a(context.getResources().getQuantityString(R.plurals.a6, 5, 3, Integer.valueOf(i16 + 1)));
        dVar.b(view);
    }

    public void e(View view) {
        if (view == null) {
            return;
        }
        try {
            Method method = View.class.getMethod("clearAccessibilityFocus", new Class[0]);
            method.setAccessible(true);
            method.invoke(view, new Object[0]);
            Method method2 = View.class.getMethod("requestAccessibilityFocus", new Class[0]);
            method2.setAccessible(true);
            method2.invoke(view, new Object[0]);
        } catch (Exception e16) {
            m2.n("MicroMsg.Accessibility.AccessibilityHelper", e16, "", new Object[0]);
        }
        if (this.f216880d != null) {
            this.f216880d = (Vibrator) a3.f181960a.getSystemService("vibrator");
        }
        Vibrator vibrator = this.f216880d;
        if (vibrator != null) {
            vibrator.vibrate(50L);
        }
    }

    public boolean g(boolean z16) {
        if (!z16 || SystemClock.uptimeMillis() - this.f216882f > 2000) {
            AccessibilityManager accessibilityManager = this.f216877a;
            if (accessibilityManager == null) {
                if (accessibilityManager == null) {
                    this.f216877a = (AccessibilityManager) this.f216878b.getSystemService("accessibility");
                }
                if (!(this.f216877a != null)) {
                    return false;
                }
            }
            this.f216881e = this.f216877a.isEnabled() && this.f216877a.isTouchExplorationEnabled();
            this.f216882f = SystemClock.uptimeMillis();
        }
        return this.f216881e;
    }

    public boolean h() {
        Context context = this.f216878b;
        return g(true) && (Settings.Secure.getInt(context.getContentResolver(), "speak_password", 0) != 0 || ((AudioManager) context.getSystemService("audio")).isWiredHeadsetOn());
    }

    public void i(View view, String str) {
        TextToSpeech textToSpeech = this.f216879c;
        if (textToSpeech == null) {
            this.f216879c = new TextToSpeech(this.f216878b, new a(this, str));
        } else {
            textToSpeech.setLanguage(k2.j() ? Locale.CHINESE : Locale.ENGLISH);
            this.f216879c.speak(str, 0, null);
        }
        e(view);
    }
}
