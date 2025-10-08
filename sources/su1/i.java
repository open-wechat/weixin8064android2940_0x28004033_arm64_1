package su1;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.ui.EmojiCaptureUI;
import com.tencent.mm.plugin.emojicapture.ui.StickerPreviewUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.a0;
import gb0.z0;
import gl.d4;
import hb0.m0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import mu0.r;
import ou0.j;
import rg0.j1;
import xu1.t;
import xu1.u;
import xu1.v;

/* loaded from: classes10.dex */
public abstract class i {
    public static void a(Context context) {
        try {
            int i16 = StickerPreviewUI.f93095h;
            Intent intent = new Intent(context, (Class<?>) StickerPreviewUI.class);
            intent.putExtra("sticker_url", (String) null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/api/TakeEmojiCapture", "startStickerPreview", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/emojicapture/api/TakeEmojiCapture", "startStickerPreview", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (ClassNotFoundException e16) {
            m2.n("MicroMsg.TakeEmojiCapture", e16, "start sticker preview failed", new Object[0]);
        }
    }

    public static void b(Context context, int i16, String str) {
        d(context, null, 1111, i16, null, str);
    }

    public static void c(Context context, int i16, String str, String str2) {
        d(context, str, 1111, x8.K0(str) ? 2 : 1, null, str2);
    }

    public static void d(Context context, String str, int i16, int i17, String str2, String str3) {
        boolean z16;
        boolean z17;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z18 = !x8.K0(str);
        ((v) ((g) n0.c(g.class))).getClass();
        int iR = j1.u().d().r(y2.USERINFO_EMOJI_STICKER_ENABLE_INT, 0);
        boolean z19 = iR == 1 || iR != 2;
        ((v) ((g) n0.c(g.class))).getClass();
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_emoji_sticker_recommend_count, 9);
        if (i17 == 1 || i17 == 6) {
            g0.INSTANCE.c(15982, 2, Long.valueOf(jCurrentTimeMillis), 0, 0, 0, 0, 0, 0, 0, Integer.valueOf(i17), "", 0, 0, 0, "", 0, Integer.valueOf(iSa));
        } else if (i17 == 2) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            g0.INSTANCE.c(15982, 1, Long.valueOf(jCurrentTimeMillis), 0, 0, 0, 0, 0, 0, 0, Integer.valueOf(i17), "", 0, Long.valueOf(jCurrentTimeMillis2 - j1.u().d().t(y2.USERINFO_EMOJI_CAPTURE_PANEL_FROM_TIPS_TIME_LONG, jCurrentTimeMillis2)), 0, "", 0, Integer.valueOf(iSa));
        }
        try {
            int i18 = EmojiCaptureUI.f93063v;
            Intent intent = new Intent(context, (Class<?>) EmojiCaptureUI.class);
            ((z0) ((m0) n0.c(m0.class))).getClass();
            intent.putExtra("key_video_params", r.Ka().Ia());
            intent.putExtra("key_enter_time", jCurrentTimeMillis);
            intent.putExtra("enter_scene", i17);
            intent.putExtra("key_capture_max_duration", ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("EmoticonCameraCaptureMaxDuration", 5));
            if (z18) {
                intent.putExtra("key_imitated_md5", str);
            }
            intent.putExtra("sticker_enable", z19);
            if (str2 != null) {
                intent.putExtra("lens_id", str2);
            }
            intent.putExtra(d4.COL_USERNAME, str3);
            g gVar = (g) n0.c(g.class);
            h hVar = new h(context, intent, i16);
            v vVar = (v) gVar;
            vVar.getClass();
            o.g(context, "context");
            j.b().getClass();
            ((qw.a) ((rw.r) n0.c(rw.r.class))).aa(57);
            boolean zG = gp.b.g(context);
            String str4 = vVar.f427667d;
            if (zG || gp.b.C(context) || gp.b.v(context) || gp.b.c(context, true)) {
                m2.j(str4, "camera check false", null);
                z16 = false;
            } else {
                z16 = true;
            }
            if (z16) {
                bq.v vVar2 = bq.v.f17352a;
                vVar2.a(false);
                if (vVar2.c().getBoolean("capture_full", false)) {
                    com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                    aVar.f198315a = c05.b.a(context).getString(R.string.bpx);
                    aVar.f198335s = c05.b.a(context).getString(R.string.bpw);
                    aVar.f198338v = c05.b.a(context).getString(R.string.bpv);
                    aVar.E = new u(context);
                    aVar.f198339w = c05.b.a(context).getString(R.string.bpu);
                    com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
                    g0Var.e(aVar);
                    a0 a0Var = aVar.f198329m;
                    if (a0Var != null) {
                        a0Var.a(g0Var.f198412r);
                    }
                    g0Var.show();
                    m2.j(str4, "over size check false", null);
                    z17 = false;
                } else {
                    z17 = true;
                }
                if (z17) {
                    if (i17 != 2) {
                        hVar.a(true);
                        return;
                    }
                    r2 r2VarD = j1.u().d();
                    y2 y2Var = y2.USERINFO_EMOJI_CAPTURE_OPENED_BOOLEAN;
                    Object objM = r2VarD.m(y2Var, null);
                    if (objM != null && (objM instanceof Boolean) && ((Boolean) objM).booleanValue()) {
                        hVar.a(true);
                        return;
                    }
                    if (!j.b().f322476a) {
                        g0.INSTANCE.z(933L, 2L);
                    }
                    Resources resources = context.getResources();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(R.drawable.emoji_capture_first_open_notice));
                    arrayList.add(resources);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/model/PluginEmojiCapture", "firstOpenCheck", "(Landroid/content/Context;Lcom/tencent/mm/plugin/emojicapture/api/IPluginEmojiCapture$CheckCallback;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                    Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
                    ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/emojicapture/model/PluginEmojiCapture", "firstOpenCheck", "(Landroid/content/Context;Lcom/tencent/mm/plugin/emojicapture/api/IPluginEmojiCapture$CheckCallback;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                    com.tencent.mm.ui.widget.dialog.a aVar2 = new com.tencent.mm.ui.widget.dialog.a();
                    aVar2.f198315a = c05.b.a(context).getString(R.string.bpt);
                    aVar2.f198333q = bitmapDecodeResource;
                    aVar2.D = false;
                    aVar2.T = 0;
                    aVar2.f198335s = c05.b.a(context).getString(R.string.bps);
                    aVar2.f198338v = c05.b.a(context).getString(R.string.bpq);
                    aVar2.H = new t(hVar);
                    com.tencent.mm.ui.widget.dialog.g0 g0Var2 = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
                    g0Var2.e(aVar2);
                    a0 a0Var2 = aVar2.f198329m;
                    if (a0Var2 != null) {
                        a0Var2.a(g0Var2.f198412r);
                    }
                    g0Var2.show();
                    j1.u().d().x(y2Var, Boolean.TRUE);
                    m2.j(str4, "first open check false", null);
                }
            }
        } catch (ClassNotFoundException e16) {
            m2.n("MicroMsg.TakeEmojiCapture", e16, "takeEmojiCapture failed", new Object[0]);
        }
    }
}
