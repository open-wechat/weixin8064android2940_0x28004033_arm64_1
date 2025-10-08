package et2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.i0;
import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SnsTemplateReportStruct;
import com.tencent.mm.mj_template.album_template.single_template.MaasAlbumTemplatePreviewUI;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r1;
import et2.n;
import iw1.c0;
import iw1.d0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.u2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ls0.g5;
import q90.b5;
import r90.t4;
import tw4.e1;
import wq4.ky5;

/* loaded from: classes4.dex */
public final class n implements k0 {

    /* renamed from: d */
    public static final n f223850d = new n();

    /* renamed from: e */
    public static final HashMap f223851e = new HashMap();

    /* renamed from: f */
    public static final ArrayList f223852f = new ArrayList();

    /* renamed from: g */
    public static o f223853g;

    /* renamed from: h */
    public static ky5 f223854h;

    /* renamed from: i */
    public static int f223855i;

    /* renamed from: m */
    public static boolean f223856m;

    /* renamed from: n */
    public static boolean f223857n;

    /* renamed from: o */
    public static boolean f223858o;

    /* renamed from: p */
    public static boolean f223859p;

    /* renamed from: q */
    public static final i0 f223860q;

    /* renamed from: r */
    public static final i0 f223861r;

    /* renamed from: s */
    public static final k0 f223862s;

    /* renamed from: t */
    public static final k0 f223863t;

    /* renamed from: u */
    public static boolean f223864u;

    /* renamed from: v */
    public static int f223865v;

    /* renamed from: w */
    public static long f223866w;

    /* renamed from: x */
    public static WeakReference f223867x;

    /* renamed from: y */
    public static final di5.a f223868y;

    static {
        i0 i0Var = new i0();
        f223860q = i0Var;
        i0 i0Var2 = new i0();
        f223861r = i0Var2;
        f223862s = l.f223848d;
        f223863t = g.f223844d;
        f223865v = -1;
        f223868y = m.f223849d;
        a[] aVarArr = a.f223838d;
        i0Var.setValue(0);
        i0Var2.setValue("");
    }

    public final void a(final o templateView) {
        kotlin.jvm.internal.o.g(templateView, "templateView");
        ArrayList arrayList = f223852f;
        if (arrayList.contains(templateView)) {
            m2.e("MicroMsg.MJTemplateHandleNew", "[" + hashCode() + " already bind ui:" + templateView.hashCode() + ", return]", null);
            return;
        }
        lp1.f fVar = lp1.g.f299044a;
        String strD = kotlin.jvm.internal.i0.a(SnsTemplateReportStruct.class).d();
        kotlin.jvm.internal.o.d(strD);
        fVar.h("SnsTemplate", strD);
        f223858o = false;
        m2.j("MicroMsg.MJTemplateHandleNew", "[" + hashCode() + " bind ui:" + templateView.hashCode() + ']', null);
        arrayList.add(templateView);
        f223853g = templateView;
        x xVar = new x(templateView, f223854h);
        xVar.f223894q = d.f223841d;
        xVar.f223896s = e.f223842d;
        xVar.f223897t = f.f223843d;
        f223851e.put(templateView, xVar);
        i0 i0Var = f223860q;
        i0Var.observeForever(f223862s);
        i0Var.addSource(xVar.f223892o, b.f223839d);
        i0 i0Var2 = f223861r;
        i0Var2.observeForever(f223863t);
        i0Var2.addSource(xVar.f223893p, c.f223840d);
        templateView.getActivity().getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.gallery.mjtemplate.refactor.MJTemplateHandleNew$bind$3
            @l0(m.ON_RESUME)
            public final void onResume() {
                n nVar = n.f223850d;
                n.f223853g = templateView;
            }
        });
        k(templateView.c());
    }

    public final boolean b(GalleryItem$MediaItem galleryItem$MediaItem) {
        if (!f223864u) {
            return true;
        }
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_sns_publish_template_media_total_duration_seconds, 600);
        m2.j("MicroMsg.SnsTemplateExptConfig", "getPublishTemplateMediaTotalDurationLimitSeconds: " + iSa, null);
        GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = galleryItem$MediaItem instanceof GalleryItem$VideoMediaItem ? (GalleryItem$VideoMediaItem) galleryItem$MediaItem : null;
        int i16 = (galleryItem$VideoMediaItem != null ? galleryItem$VideoMediaItem.f130059w : 0) / 1000;
        if ((f223855i / 1000) + i16 <= iSa && i16 <= iSa) {
            return true;
        }
        Context context = a3.f181960a;
        e1.S(context, context.getString(R.string.fi4, Integer.valueOf(fi5.d.b(iSa / 60.0f))));
        return false;
    }

    public final boolean c() {
        ky5 ky5Var = f223854h;
        if (ky5Var == null) {
            return false;
        }
        kotlin.jvm.internal.o.d(ky5Var);
        String aIModelType = ky5Var.f403610m;
        kotlin.jvm.internal.o.f(aIModelType, "aIModelType");
        return aIModelType.length() > 0;
    }

    public final boolean d() {
        Integer num = (Integer) f223860q.getValue();
        a[] aVarArr = a.f223838d;
        return num == null || num.intValue() != 0;
    }

    public final boolean e(ArrayList mediaList, di5.a onRequestResult) {
        Object objM311constructorimpl;
        x xVar;
        o oVar;
        kotlin.jvm.internal.o.g(mediaList, "mediaList");
        kotlin.jvm.internal.o.g(onRequestResult, "onRequestResult");
        m2.j("MicroMsg.MJTemplateHandleNew", "ensureActivityTemplateTipsAllDead: ", null);
        Set setEntrySet = f223851e.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        Iterator it = setEntrySet.iterator();
        while (true) {
            boolean z16 = false;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            x xVar2 = (x) entry.getValue();
            if (xVar2 != null && (oVar = xVar2.f223884d) != null && true == oVar.d()) {
                z16 = true;
            }
            if (z16 && (xVar = (x) entry.getValue()) != null) {
                m2.j("MicroMsg.MJTemplateUI", "makeTipsPopupDead: ", null);
                tt2.b bVar = xVar.f223898u;
                if (bVar != null) {
                    bVar.dismiss();
                }
            }
        }
        if (f223864u && (d() || f223857n)) {
            WeakReference weakReference = f223867x;
            if (weakReference == null) {
                kotlin.jvm.internal.o.o("context");
                throw null;
            }
            if (weakReference.get() != null) {
                ((ps0.i) ((fs0.g) n0.c(fs0.g.class))).getClass();
                gs0.g gVar = gs0.g.f255585a;
                if (!gVar.a("scene_sns_v2")) {
                    m2.j("MicroMsg.MJTemplateHandleNew", "onSendItemClick no permission, permissionRequesting: " + f223859p, null);
                    if (f223859p) {
                        return true;
                    }
                    f223859p = true;
                    lp1.g.f299044a.j("SnsPublishProcess", "permissionSheetCnt", 1, jp1.u.f281697e);
                    ((ps0.i) ((fs0.g) n0.c(fs0.g.class))).getClass();
                    WeakReference weakReference2 = f223867x;
                    if (weakReference2 == null) {
                        kotlin.jvm.internal.o.o("context");
                        throw null;
                    }
                    Context context = (Activity) weakReference2.get();
                    if (context == null) {
                        context = a3.f181960a;
                    }
                    kotlin.jvm.internal.o.d(context);
                    gVar.c("scene_sns_v2", context, new h(onRequestResult), i.f223846d);
                    return true;
                }
                m2.j("MicroMsg.MJTemplateHandleNew", "onSendItemClick has permission", null);
                WeakReference weakReference3 = f223867x;
                if (weakReference3 == null) {
                    kotlin.jvm.internal.o.o("context");
                    throw null;
                }
                Activity activity = (Activity) weakReference3.get();
                ky5 ky5Var = f223854h;
                StringBuilder sb6 = new StringBuilder("jumpToTemplatePage isUserClickTemplateView=");
                sb6.append(f223865v);
                sb6.append(", templateId=");
                sb6.append(ky5Var != null ? ky5Var.f403605e : null);
                m2.j("MicroMsg.MJTemplateHandleNew", sb6.toString(), null);
                if (activity != null) {
                    lp1.g.f299044a.j("SnsPublishProcess", "egsessionCnt", 1, jp1.u.f281697e);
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
                            m2.n("MicroMsg.MJTemplateHandleNew", thM314exceptionOrNullimpl, "to array error", new Object[0]);
                        }
                        intent.putExtra("key_maas_entrance", 101);
                        m2.j("MicroMsg.MJTemplateHandleNew", "cut same", null);
                    } else {
                        intent.putExtra("key_maas_entrance", 100);
                        m2.j("MicroMsg.MJTemplateHandleNew", "post main", null);
                    }
                    intent.putExtra("key_entrance_event_type", f223866w);
                    intent.putExtra("key_is_user_manual_switch_template_view", f223865v);
                    ((ps0.i) gVar2).getClass();
                    MaasAlbumTemplatePreviewUI.f65650h.a(activity, intent, 4384, ds0.b.f215723d, mediaList, null);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean f(Context context, ArrayList selectMediaList, GalleryItem$MediaItem galleryItem$MediaItem) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(selectMediaList, "selectMediaList");
        if (galleryItem$MediaItem instanceof GalleryItem$VideoMediaItem) {
            String string = a3.f181960a.getString(R.string.m5v);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            i(context, string);
            return false;
        }
        int iH = h();
        if (selectMediaList.size() < h()) {
            return true;
        }
        String string2 = a3.f181960a.getString(R.string.m5u, Integer.valueOf(iH));
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        i(context, string2);
        return false;
    }

    public final void g() {
        lp1.f fVar = lp1.g.f299044a;
        x xVar = (x) f223851e.get(f223853g);
        fVar.i("SnsTemplate", oa.b.SOURCE, Integer.valueOf(xVar != null ? xVar.c() ? 3 : xVar.f223891n : 0));
        String strAa = ((b5) ((t4) n0.c(t4.class))).aa();
        kotlin.jvm.internal.o.f(strAa, "checkSnsPostSessionId(...)");
        fVar.i("SnsTemplate", "sessionID", strAa);
        lp1.f.b(fVar, "SnsTemplate", false, false, 4, null);
        f223858o = true;
    }

    public final int h() {
        if (!f223864u) {
            return -1;
        }
        ky5 ky5Var = f223854h;
        if (ky5Var != null) {
            kotlin.jvm.internal.o.d(ky5Var);
            String aIModelType = ky5Var.f403610m;
            kotlin.jvm.internal.o.f(aIModelType, "aIModelType");
            if (aIModelType.length() > 0) {
                int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_publish_ai_template_image_litmit, 9);
                m2.j("MicroMsg.SnsTemplateExptConfig", "getPublishAITemplateImageLimit: " + iSa, null);
                return iSa;
            }
        }
        if (!f223857n && !d()) {
            return f223856m ? 1 : 9;
        }
        int iSa2 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_sns_publish_template_media_num, 20);
        m2.j("MicroMsg.SnsTemplateExptConfig", "getPublishTemplateMediaNum: " + iSa2, null);
        return iSa2;
    }

    public final void i(Context context, String str) {
        if (context != null) {
            r1 r1Var = new r1(context);
            r1Var.t(str);
            r1Var.n(context.getString(R.string.fil));
            r1Var.l(k.f223847a);
            r1Var.o();
        }
    }

    public final void j(o templateView, boolean z16) {
        kotlin.jvm.internal.o.g(templateView, "templateView");
        m2.j("MicroMsg.MJTemplateHandleNew", "[" + hashCode() + " unbind ui:" + templateView.hashCode() + ", unbind release maas: " + z16 + ']', null);
        if (!f223858o && d()) {
            g();
        }
        if (z16) {
            ((ps0.i) ((fs0.g) n0.c(fs0.g.class))).getClass();
            g5.x(g5.f299614a, false, false, 3, null);
        }
        HashMap map = f223851e;
        x xVar = (x) map.get(templateView);
        i0 i0Var = f223861r;
        i0 i0Var2 = f223860q;
        if (xVar != null) {
            m2.j("MicroMsg.MJTemplateUI", "onUnbind: ", null);
            x0 x0Var = xVar.f223895r;
            if (u2.i(((kotlinx.coroutines.internal.h) x0Var).f293145d)) {
                m2.j("MicroMsg.MJTemplateUI", "asyncScope cancel: ", null);
                y0.e(x0Var, null, 1, null);
            }
            i0Var2.removeSource(xVar.f223892o);
            i0Var.removeSource(xVar.f223893p);
        }
        ArrayList arrayList = f223852f;
        arrayList.remove(templateView);
        map.remove(templateView);
        if (arrayList.size() == 0) {
            m2.e("MicroMsg.MJTemplateHandleNew", "viewList.size == 0", "update live data value");
            a[] aVarArr = a.f223838d;
            i0Var2.setValue(0);
            i0Var.setValue("");
            i0Var2.removeObserver(f223862s);
            i0Var.removeObserver(f223863t);
            f223853g = null;
            f223854h = null;
            f223865v = -1;
            f223866w = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x01d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(java.util.ArrayList r13) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: et2.n.k(java.util.ArrayList):void");
    }

    @Override // androidx.lifecycle.k0
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }
}
