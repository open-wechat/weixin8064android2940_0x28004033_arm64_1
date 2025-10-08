package dt2;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.g0;
import bv4.n0;
import com.tencent.mm.mj_template.album_template.single_template.MaasAlbumTemplatePreviewUI;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import jp1.u;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import q90.b5;
import r90.t4;
import wq4.ky5;

/* loaded from: classes4.dex */
public final class j {

    /* renamed from: a */
    public static final j f215977a = new j();

    /* renamed from: b */
    public static c f215978b;

    /* renamed from: c */
    public static n f215979c;

    /* renamed from: d */
    public static WeakReference f215980d;

    /* renamed from: e */
    public static WeakReference f215981e;

    /* renamed from: f */
    public static ky5 f215982f;

    /* renamed from: g */
    public static int f215983g;

    /* renamed from: h */
    public static boolean f215984h;

    /* renamed from: i */
    public static boolean f215985i;

    /* renamed from: j */
    public static boolean f215986j;

    /* renamed from: k */
    public static boolean f215987k;

    public final void a(AlbumPreviewUI albumPreviewUI) {
        ky5 ky5Var;
        byte[] byteArrayExtra;
        StringBuilder sb6 = new StringBuilder("[");
        sb6.append(hashCode());
        sb6.append(" bind ui:");
        sb6.append(albumPreviewUI != null ? Integer.valueOf(albumPreviewUI.hashCode()) : null);
        sb6.append(']');
        m2.j("MicroMsg.MJTemplateHandle", sb6.toString(), null);
        if (albumPreviewUI == null) {
            return;
        }
        f215980d = new WeakReference(albumPreviewUI);
        c cVar = f215978b;
        if (cVar != null) {
            cVar.f215960d = null;
        }
        Integer num = cVar != null ? (Integer) cVar.f215964h.getValue() : null;
        f215978b = null;
        Intent intent = albumPreviewUI.getIntent();
        if (intent == null || (byteArrayExtra = intent.getByteArrayExtra("album_template_info")) == null) {
            ky5Var = null;
        } else {
            ky5Var = new ky5();
            try {
                ky5Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        f215982f = ky5Var;
        c cVar2 = new c(new WeakReference(albumPreviewUI), f215982f);
        cVar2.f215971r = e.f215972d;
        if (num != null) {
            int iIntValue = num.intValue();
            m2.j("MicroMsg.GalleryTemplateUI", "setSelectStateValue: " + iIntValue, null);
            cVar2.f215963g.setValue(Integer.valueOf(iIntValue));
        }
        f215978b = cVar2;
        g0 g0Var = cVar2.f215964h;
        if (g0Var != null) {
            g0Var.observe(albumPreviewUI, f.f215973d);
        }
        qt2.a aVar = albumPreviewUI.f130129m;
        ArrayList arrayList = aVar != null ? aVar.f339701g : null;
        if (arrayList != null) {
            d(arrayList);
        }
    }

    public final boolean b(ArrayList mediaList, di5.a onRequestResult) {
        Context context;
        AlbumPreviewUI albumPreviewUI;
        Object objM311constructorimpl;
        o.g(mediaList, "mediaList");
        o.g(onRequestResult, "onRequestResult");
        WeakReference weakReference = f215980d;
        AlbumPreviewUI albumPreviewUI2 = weakReference != null ? (AlbumPreviewUI) weakReference.get() : null;
        c cVar = f215978b;
        if (cVar != null && cVar.f215962f) {
            if (((cVar != null && cVar.a()) || f215985i) && albumPreviewUI2 != null) {
                ((ps0.i) ((fs0.g) n0.c(fs0.g.class))).getClass();
                gs0.g gVar = gs0.g.f255585a;
                if (!gVar.a("scene_sns_v2")) {
                    m2.j("MicroMsg.MJTemplateHandle", "onSendItemClick no permission, permissionRequesting: " + f215987k, null);
                    if (f215987k) {
                        return true;
                    }
                    f215987k = true;
                    lp1.g.f299044a.j("SnsPublishProcess", "permissionSheetCnt", 1, u.f281697e);
                    ((ps0.i) ((fs0.g) n0.c(fs0.g.class))).getClass();
                    WeakReference weakReference2 = f215980d;
                    if (weakReference2 == null || (albumPreviewUI = (AlbumPreviewUI) weakReference2.get()) == null || (context = albumPreviewUI.getContext()) == null) {
                        context = a3.f181960a;
                    }
                    o.d(context);
                    gVar.c("scene_sns_v2", context, new g(onRequestResult), h.f215975d);
                    return true;
                }
                m2.j("MicroMsg.MJTemplateHandle", "onSendItemClick has permission", null);
                ky5 ky5Var = f215982f;
                m2.j("MicroMsg.MJTemplateHandle", "jumpToTemplatePage", null);
                lp1.g.f299044a.j("SnsPublishProcess", "egsessionCnt", 1, u.f281697e);
                fs0.g gVar2 = (fs0.g) n0.c(fs0.g.class);
                Intent intent = new Intent();
                if (ky5Var != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM311constructorimpl = Result.m311constructorimpl(intent.putExtra("key_video_template_info", ky5Var.toByteArray()));
                    } catch (Throwable th6) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                    }
                    Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
                    if (thM314exceptionOrNullimpl != null) {
                        m2.n("MicroMsg.MJTemplateHandle", thM314exceptionOrNullimpl, "to array error", new Object[0]);
                    }
                    intent.putExtra("key_maas_entrance", 101);
                    m2.j("MicroMsg.MJTemplateHandle", "cut same", null);
                } else {
                    intent.putExtra("key_maas_entrance", 100);
                    m2.j("MicroMsg.MJTemplateHandle", "post main", null);
                }
                ((ps0.i) gVar2).getClass();
                MaasAlbumTemplatePreviewUI.f65650h.a(albumPreviewUI2, intent, 4384, ds0.b.f215723d, mediaList, null);
                return true;
            }
        }
        return false;
    }

    public final void c() {
        f215986j = true;
        lp1.f fVar = lp1.g.f299044a;
        c cVar = f215978b;
        int i16 = 0;
        if (cVar != null) {
            ky5 ky5Var = cVar.f215961e;
            i16 = (ky5Var != null ? ky5Var.f403605e : null) != null ? 3 : cVar.f215970q;
        }
        fVar.i("SnsTemplate", oa.b.SOURCE, Integer.valueOf(i16));
        String strAa = ((b5) ((t4) n0.c(t4.class))).aa();
        o.f(strAa, "checkSnsPostSessionId(...)");
        fVar.i("SnsTemplate", "sessionID", strAa);
        lp1.f.b(fVar, "SnsTemplate", false, false, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:274:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.util.ArrayList r9) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dt2.j.d(java.util.ArrayList):void");
    }
}
