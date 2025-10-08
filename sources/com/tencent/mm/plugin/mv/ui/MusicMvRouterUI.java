package com.tencent.mm.plugin.mv.ui;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bb3.c1;
import bb3.f1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.m2;
import da3.t1;
import gb0.z0;
import gi3.b;
import gi3.c;
import gi3.i;
import hb0.m0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oy1.e;
import tw4.a;
import tw4.e1;

@a(7)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/MusicMvRouterUI;", "Lcom/tencent/mm/plugin/mv/ui/BaseMusicMvUI;", "Lgi3/c;", "<init>", "()V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MusicMvRouterUI extends BaseMusicMvUI implements c {

    /* renamed from: h */
    public static final /* synthetic */ int f142074h = 0;

    /* renamed from: f */
    public int f142075f = -1;

    /* renamed from: g */
    public final x0 f142076g = y0.i(y0.b(), r3.a(null, 1, null));

    @Override // gi3.c
    public boolean F0(Context context, Bundle bundle, b bVar) {
        return false;
    }

    public final void L6(Intent intent) {
        Intent intent2 = new Intent(this, (Class<?>) MusicMvMainUI.class);
        intent2.addFlags(67108864);
        byte[] byteArrayExtra = intent.getByteArrayExtra("key_track_data");
        if (byteArrayExtra != null) {
            intent2.putExtra("key_track_data", byteArrayExtra);
        }
        intent2.putExtra("key_seek_to_start", intent.getBooleanExtra("key_seek_to_start", false));
        overridePendingTransition(R.anim.ea, -1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/MusicMvRouterUI", "createMainUI", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/mv/ui/MusicMvRouterUI", "createMainUI", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void M6() {
        int i16 = this.f142075f;
        i iVar = i.f247264a;
        t1 t1Var = t1.f209529a;
        if (i16 == 1) {
            VideoTransPara videoTransParaFa = ((z0) ((m0) n0.c(m0.class))).fa();
            m2.j("MicroMsg.Mv.MusicMvRouterUI", "videoParams " + videoTransParaFa, null);
            RecordConfigProvider recordConfigProviderF = RecordConfigProvider.f(t1Var.a(), t1Var.b(), videoTransParaFa, videoTransParaFa.f66757h * 1000, 14);
            Boolean bool = Boolean.FALSE;
            recordConfigProviderF.f146470v = bool;
            recordConfigProviderF.f146467s = bool;
            Boolean bool2 = Boolean.TRUE;
            recordConfigProviderF.f146469u = bool2;
            int intExtra = getIntent().getIntExtra("KEY_MIN_RECORD_DURATION", 1000);
            int intExtra2 = getIntent().getIntExtra("KEY_MAX_RECORD_DURATION", 1000);
            boolean booleanExtra = getIntent().getBooleanExtra("KEY_IS_FIX_CLIP_MODE", true);
            m2.j("MicroMsg.Mv.MusicMvRouterUI", "record require duration:" + intExtra + ", maxVideoDuration:" + intExtra2, null);
            recordConfigProviderF.f146472x = intExtra;
            recordConfigProviderF.f146471w = intExtra2;
            if (intExtra > 0 && booleanExtra) {
                recordConfigProviderF.R = getContext().getString(R.string.ht9, String.valueOf((int) (intExtra / 1000.0f)));
            }
            boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_effect_finder_enable_beautify, true);
            XEffectConfig xEffectConfig = recordConfigProviderF.Q;
            xEffectConfig.f178381e = zNa;
            xEffectConfig.f178383g = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_effect_finder_beautify_skin_smooth, -1);
            xEffectConfig.f178384h = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_effect_finder_beautify_eye_morph, -1);
            xEffectConfig.f178385i = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_effect_finder_beautify_face_morph, -1);
            xEffectConfig.f178386m = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_effect_finder_beautify_skin_bright, -1);
            xEffectConfig.f178387n = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_effect_finder_beautify_eye_bright, -1);
            go.b bVar = new go.b();
            bVar.e(true);
            bVar.g(true);
            UICustomParam uICustomParam = bVar.f254736a;
            ((HashMap) uICustomParam.f61692h).put("plugin_photo_crop", bool2);
            bVar.c(false);
            bVar.b(true);
            bVar.d(true);
            bVar.h(true);
            bVar.a(true);
            bVar.f(true);
            recordConfigProviderF.f146463o = uICustomParam;
            recordConfigProviderF.f146464p = k1.CONTAIN;
            recordConfigProviderF.a(2, "com.tencent.mm.plugin.recordvideo.plugin.parent.MusicMvEditVideoPluginLayout");
            gi3.e.f247261c.f247262a = this;
            iVar.c(this, 233, R.anim.e0, R.anim.e1, recordConfigProviderF);
            return;
        }
        if (i16 == 2) {
            VideoTransPara videoTransParaFa2 = ((z0) ((m0) n0.c(m0.class))).fa();
            m2.j("MicroMsg.Mv.MusicMvRouterUI", "videoParams " + videoTransParaFa2, null);
            RecordConfigProvider recordConfigProviderF2 = RecordConfigProvider.f(t1Var.a(), t1Var.b(), videoTransParaFa2, 0, 14);
            Boolean bool3 = Boolean.FALSE;
            recordConfigProviderF2.f146470v = bool3;
            Boolean bool4 = Boolean.TRUE;
            recordConfigProviderF2.f146467s = bool4;
            recordConfigProviderF2.f146468t = bool3;
            recordConfigProviderF2.f146473y = true;
            UICustomParam uICustomParam2 = new UICustomParam((go.a) null);
            HashMap map = (HashMap) uICustomParam2.f61692h;
            map.put("plugin_filter", bool4);
            map.put("plugin_video_crop", bool4);
            map.put("plugin_photo_crop", bool4);
            recordConfigProviderF2.f146463o = uICustomParam2;
            recordConfigProviderF2.a(1, "com.tencent.mm.plugin.recordvideo.plugin.parent.MusicMvEditPhotoPluginLayout");
            gi3.e.f247261c.f247262a = this;
            iVar.c(this, 233, R.anim.e0, R.anim.e1, recordConfigProviderF2);
            return;
        }
        if (i16 == 3) {
            Intent intent = new Intent(this, (Class<?>) MusicMvMakerUI.class);
            byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_track_data");
            if (byteArrayExtra != null) {
                intent.putExtra("key_track_data", byteArrayExtra);
            }
            v.g(intent, getIntent(), "key_mv_music_duration", 0);
            v.g(intent, getIntent(), "key_mv_from_scene", 0);
            v.g(intent, getIntent(), "key_mv_enter_maker_ui_from_scene", 0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/MusicMvRouterUI", "createMv", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/mv/ui/MusicMvRouterUI", "createMv", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (i16 == 5) {
            L6(getIntent());
            finish();
            return;
        }
        if (i16 == 6) {
            l.d(this.f142076g, null, null, new c1(this, this, null), 3, null);
            return;
        }
        if (i16 != 7) {
            m2.e("MicroMsg.Mv.MusicMvRouterUI", "unknown router: " + this.f142075f, null);
            finish();
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) MusicMvPostUI.class);
        byte[] byteArrayExtra2 = getIntent().getByteArrayExtra("key_track_data");
        if (byteArrayExtra2 != null) {
            intent2.putExtra("key_track_data", byteArrayExtra2);
        }
        v.g(intent2, getIntent(), "key_mv_music_duration", 0);
        v.g(intent2, getIntent(), "key_mv_from_scene", 0);
        v.g(intent2, getIntent(), "key_mv_enter_maker_ui_from_scene", 0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/MusicMvRouterUI", "createPostMv", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList2.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/mv/ui/MusicMvRouterUI", "createPostMv", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    @Override // gi3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h3(android.content.Context r4, com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel r5, android.os.Bundle r6) {
        /*
            r3 = this;
            java.lang.String r6 = "MicroMsg.Mv.MusicMvRouterUI"
            java.lang.String r0 = "onMediaGenerated"
            r1 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r6, r0, r1)
            if (r5 != 0) goto Lb
            return
        Lb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "record video path:"
            r0.<init>(r2)
            java.lang.String r2 = r5.f146447e
            r0.append(r2)
            r2 = 32
            r0.append(r2)
            java.lang.String r2 = r5.f146448f
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r0, r1)
            int r6 = r3.f142075f
            r0 = -1
            r1 = 0
            r2 = 1
            if (r6 != r2) goto L54
            java.lang.String r6 = r5.f146447e
            if (r6 == 0) goto L3b
            int r6 = r6.length()
            if (r6 != 0) goto L3a
            goto L3b
        L3a:
            r2 = r1
        L3b:
            if (r2 != 0) goto L54
            android.content.Intent r6 = new android.content.Intent
            r6.<init>()
            java.lang.String r1 = r5.f146447e
            java.lang.String r2 = "KEY_RECORD_VIDEO_PATH"
            r6.putExtra(r2, r1)
            java.lang.String r5 = r5.f146448f
            java.lang.String r1 = "KEY_RECORD_VIDEO_THUMB_PATH"
            r6.putExtra(r1, r5)
            r3.setResult(r0, r6)
            goto L79
        L54:
            int r6 = r3.f142075f
            r2 = 2
            if (r6 != r2) goto L76
            java.lang.String r6 = "getPhoto(...)"
            java.lang.Boolean r2 = r5.f146450h
            kotlin.jvm.internal.o.f(r2, r6)
            boolean r6 = r2.booleanValue()
            if (r6 == 0) goto L76
            android.content.Intent r6 = new android.content.Intent
            r6.<init>()
            java.lang.String r5 = r5.f146448f
            java.lang.String r1 = "KEY_RECORD_PHOTO_PATH"
            r6.putExtra(r1, r5)
            r3.setResult(r0, r6)
            goto L79
        L76:
            r3.setResult(r1)
        L79:
            java.lang.String r5 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.o.e(r4, r5)
            android.app.Activity r4 = (android.app.Activity) r4
            r4.finish()
            r3.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.MusicMvRouterUI.h3(android.content.Context, com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel, android.os.Bundle):void");
    }

    @Override // gi3.c
    public void n3(boolean z16, RecordMediaReportInfo recordMediaReportInfo, Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 233 && i17 == 0) {
            m2.j("MicroMsg.Mv.MusicMvRouterUI", "cancel take photo", null);
            setResult(0);
            finish();
        }
    }

    @Override // com.tencent.mm.plugin.mv.ui.BaseMusicMvUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f142075f = getIntent().getIntExtra("KEY_MUSIC_ROUTER", -1);
        M6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.Mv.MusicMvRouterUI", "onDestroy", null);
        super.onDestroy();
        y0.e(this.f142076g, null, 1, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            int intExtra = intent.getIntExtra("KEY_MUSIC_ROUTER", -1);
            if (intExtra == 4) {
                overridePendingTransition(R.anim.ea, -1);
                finish();
            } else {
                if (intExtra != 5) {
                    return;
                }
                L6(intent);
                finish();
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.Mv.MusicMvRouterUI", "onPause", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        if (grantResults.length == 0) {
            m2.j("MicroMsg.Mv.MusicMvRouterUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.Mv.MusicMvRouterUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(grantResults[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 == 16) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                M6();
                return;
            } else {
                e1.B(getContext(), is4.a.r(getContext(), R.string.hh8), is4.a.r(getContext(), R.string.hht), is4.a.r(getContext(), R.string.g6z), is4.a.r(getContext(), R.string.hh9), false, new bb3.e1(this), new f1(this));
                return;
            }
        }
        if (i16 != 80) {
            return;
        }
        if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
            M6();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        m2.j("MicroMsg.Mv.MusicMvRouterUI", "onResume", null);
        super.onResume();
    }
}
