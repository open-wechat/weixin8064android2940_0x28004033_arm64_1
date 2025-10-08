package n04;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.sns.model.d7;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rd5.t0;
import rg0.j1;

/* loaded from: classes4.dex */
public class e0 {

    /* renamed from: f */
    public static e0 f307996f;

    /* renamed from: a */
    public final List f307997a = new LinkedList();

    /* renamed from: b */
    public final List f307998b = new ArrayList();

    /* renamed from: c */
    public int f307999c = 0;

    /* renamed from: d */
    public String f308000d;

    /* renamed from: e */
    public SnsTimelineVideoView f308001e;

    public static synchronized e0 d() {
        e0 e0Var;
        SnsMethodCalculate.markStartTimeMs("getInstance", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        if (f307996f == null) {
            f307996f = new e0();
        }
        e0Var = f307996f;
        SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        return e0Var;
    }

    public boolean a() {
        SnsMethodCalculate.markStartTimeMs("enableNewSmallViewType", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        boolean zNa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_timeline_enable_new_small_video_type, true);
        m2.j("MicroMsg.Sns.SnsVideoViewMgr", "enableNewSmallViewType %b", Boolean.valueOf(zNa));
        SnsMethodCalculate.markEndTimeMs("enableNewSmallViewType", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        return zNa;
    }

    public SnsTimelineVideoView b(String str) {
        SnsMethodCalculate.markStartTimeMs("findVideoView", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("findVideoView", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
            return null;
        }
        SnsTimelineVideoView snsTimelineVideoView = this.f308001e;
        if (snsTimelineVideoView != null && str.equals(snsTimelineVideoView.f160774d2)) {
            SnsTimelineVideoView snsTimelineVideoView2 = this.f308001e;
            SnsMethodCalculate.markEndTimeMs("findVideoView", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
            return snsTimelineVideoView2;
        }
        Iterator it = ((ArrayList) this.f307998b).iterator();
        while (it.hasNext()) {
            SnsTimelineVideoView snsTimelineVideoView3 = (SnsTimelineVideoView) it.next();
            if (str.equals(snsTimelineVideoView3.f160774d2)) {
                SnsMethodCalculate.markEndTimeMs("findVideoView", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
                return snsTimelineVideoView3;
            }
        }
        SnsMethodCalculate.markEndTimeMs("findVideoView", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        return null;
    }

    public SnsTimelineVideoView c(Context context) {
        SnsMethodCalculate.markStartTimeMs("getAvailableVideoView", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        Iterator it = ((ArrayList) this.f307998b).iterator();
        SnsTimelineVideoView snsTimelineVideoView = null;
        while (it.hasNext()) {
            SnsTimelineVideoView snsTimelineVideoView2 = (SnsTimelineVideoView) it.next();
            if (snsTimelineVideoView2.f160772b2 == v.AVAILABLE) {
                snsTimelineVideoView = snsTimelineVideoView2;
            }
        }
        if (snsTimelineVideoView == null) {
            if (((ArrayList) this.f307998b).size() < 3) {
                snsTimelineVideoView = new SnsTimelineVideoView(context);
                ((ArrayList) this.f307998b).add(snsTimelineVideoView);
                ((LinkedList) this.f307997a).add(new WeakReference(snsTimelineVideoView));
            } else {
                ArrayList arrayList = new ArrayList();
                int i16 = -1;
                for (int i17 = 0; i17 < ((ArrayList) this.f307998b).size(); i17++) {
                    SnsTimelineVideoView snsTimelineVideoView3 = (SnsTimelineVideoView) ((ArrayList) this.f307998b).get(i17);
                    if (snsTimelineVideoView3.f160772b2 != v.PLAYING && snsTimelineVideoView3.f160775e2 < Database.DictDefaultMatchValue && !snsTimelineVideoView3.f160777g2) {
                        i16 = i17;
                    }
                    if (snsTimelineVideoView3.f160777g2) {
                        arrayList.add(snsTimelineVideoView3);
                    }
                }
                if (i16 >= 0 || arrayList.size() <= 0) {
                    snsTimelineVideoView = (SnsTimelineVideoView) ((ArrayList) this.f307998b).get(i16 < 0 ? 0 : i16);
                    m2.j("MicroMsg.Sns.SnsVideoViewMgr", "use minIndex: %s", Integer.valueOf(i16));
                } else {
                    SnsTimelineVideoView snsTimelineVideoView4 = (SnsTimelineVideoView) arrayList.get(0);
                    ((ArrayList) this.f307998b).remove(snsTimelineVideoView4);
                    if (snsTimelineVideoView4 != null && snsTimelineVideoView4.getParent() != null) {
                        snsTimelineVideoView4.f160778h2 = false;
                        ((ViewGroup) snsTimelineVideoView4.getParent()).removeView(snsTimelineVideoView4);
                    } else if (snsTimelineVideoView4 != null) {
                        snsTimelineVideoView4.d0();
                    }
                    SnsTimelineVideoView snsTimelineVideoView5 = new SnsTimelineVideoView(context);
                    ((ArrayList) this.f307998b).add(snsTimelineVideoView5);
                    ((LinkedList) this.f307997a).add(new WeakReference(snsTimelineVideoView5));
                    m2.j("MicroMsg.Sns.SnsVideoViewMgr", "use new one, removes size:%s, first:%s", Integer.valueOf(arrayList.size()), Integer.valueOf(((SnsTimelineVideoView) arrayList.get(0)).hashCode()));
                    snsTimelineVideoView = snsTimelineVideoView5;
                }
            }
        }
        snsTimelineVideoView.f160772b2 = v.ATTACHING;
        snsTimelineVideoView.u(false);
        m2.j("MicroMsg.Sns.SnsVideoViewMgr", "%s getAvailableVideoView, setState ATTACHING", Integer.valueOf(snsTimelineVideoView.hashCode()));
        SnsMethodCalculate.markEndTimeMs("getAvailableVideoView", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        return snsTimelineVideoView;
    }

    public boolean e(String str) {
        SnsMethodCalculate.markStartTimeMs("isAttaching", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("isAttaching", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
            return false;
        }
        Iterator it = ((ArrayList) this.f307998b).iterator();
        while (it.hasNext()) {
            SnsTimelineVideoView snsTimelineVideoView = (SnsTimelineVideoView) it.next();
            if (str.equals(snsTimelineVideoView.f160774d2) && snsTimelineVideoView.f160772b2 != v.AVAILABLE) {
                SnsMethodCalculate.markEndTimeMs("isAttaching", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("isAttaching", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        return false;
    }

    public boolean f(String str) {
        SnsMethodCalculate.markStartTimeMs("isCurrentPlay", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        if (x8.K0(this.f308000d) || x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("isCurrentPlay", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
            return false;
        }
        boolean zEquals = this.f308000d.equals(str);
        SnsMethodCalculate.markEndTimeMs("isCurrentPlay", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        return zEquals;
    }

    public final boolean g(OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("needRpt", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        boolean z16 = false;
        if (onlineVideoView != null) {
            try {
                if (onlineVideoView.t()) {
                    z16 = true;
                }
            } catch (Exception unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("needRpt", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        return z16;
    }

    public void h() {
        SnsMethodCalculate.markStartTimeMs("onUICreate", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        this.f307999c++;
        SnsMethodCalculate.markEndTimeMs("onUICreate", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
    }

    public void i(Activity activity) {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        int i16 = this.f307999c - 1;
        this.f307999c = i16;
        m2.j("MicroMsg.Sns.SnsVideoViewMgr", "onUIDestroy %d", Integer.valueOf(i16));
        int i17 = this.f307999c;
        if (i17 <= 0 || (activity instanceof SnsTimeLineUI) || (activity instanceof ImproveSnsTimelineUI)) {
            if (i17 > 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(31L, 4L, 1L);
            }
            SnsMethodCalculate.markStartTimeMs("stopAll", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
            m2.j("MicroMsg.Sns.SnsVideoViewMgr", "stopAll", null);
            SnsTimelineVideoView snsTimelineVideoView = this.f308001e;
            if (snsTimelineVideoView != null) {
                ((ArrayList) this.f307998b).add(snsTimelineVideoView);
            }
            int i18 = 0;
            if (!((ArrayList) this.f307998b).isEmpty()) {
                Iterator it = ((ArrayList) this.f307998b).iterator();
                while (it.hasNext()) {
                    SnsTimelineVideoView snsTimelineVideoView2 = (SnsTimelineVideoView) it.next();
                    if (snsTimelineVideoView2 != null && snsTimelineVideoView2.getParent() != null) {
                        ViewGroup viewGroup = (ViewGroup) snsTimelineVideoView2.getParent();
                        snsTimelineVideoView2.f160778h2 = false;
                        viewGroup.removeView(snsTimelineVideoView2);
                    }
                    if (snsTimelineVideoView2 != null) {
                        snsTimelineVideoView2.d0();
                    }
                }
                ((ArrayList) this.f307998b).clear();
            }
            this.f308001e = null;
            this.f308000d = "";
            SnsMethodCalculate.markStartTimeMs("fallbackRelease", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
            Iterator it5 = this.f307997a.iterator();
            while (it5.hasNext()) {
                SnsTimelineVideoView snsTimelineVideoView3 = (SnsTimelineVideoView) ((WeakReference) it5.next()).get();
                if (snsTimelineVideoView3 != null) {
                    if (!snsTimelineVideoView3.f160779i2) {
                        i18++;
                    }
                    snsTimelineVideoView3.q();
                    ((t0) t0.f344539d).g(new c0(this, snsTimelineVideoView3));
                }
            }
            m2.s("MicroMsg.Sns.SnsVideoViewMgr", "[fallbackRelease] releaseCount=%s allCount=%s", Integer.valueOf(i18), Integer.valueOf(((LinkedList) this.f307997a).size()));
            ((LinkedList) this.f307997a).clear();
            SnsMethodCalculate.markEndTimeMs("fallbackRelease", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
            SnsMethodCalculate.markEndTimeMs("stopAll", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        }
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
    }

    public void j() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        m2.j("MicroMsg.Sns.SnsVideoViewMgr", "pausePlay onUIPause", null);
        SnsTimelineVideoView snsTimelineVideoView = this.f308001e;
        if (snsTimelineVideoView != null) {
            boolean zG = g(snsTimelineVideoView);
            this.f308001e.g0();
            if (zG) {
                this.f308001e.E();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
    }

    public void k() {
        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        m2.j("MicroMsg.Sns.SnsVideoViewMgr", "pausePlay", null);
        SnsTimelineVideoView snsTimelineVideoView = this.f308001e;
        if (snsTimelineVideoView != null) {
            boolean zG = g(snsTimelineVideoView);
            this.f308001e.f0(true);
            if (zG) {
                this.f308001e.E();
            }
        }
        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
    }

    public void l(OnlineVideoView onlineVideoView, b0 b0Var, String str, int i16, boolean z16, String str2) {
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        if (b0Var == null) {
            m2.e("MicroMsg.Sns.SnsVideoViewMgr", "startPlay without videoInfo", null);
            SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
            return;
        }
        SnsTimelineVideoView snsTimelineVideoView = (SnsTimelineVideoView) onlineVideoView;
        this.f308001e = snsTimelineVideoView;
        if (snsTimelineVideoView != null) {
            snsTimelineVideoView.setVisibility(0);
        }
        Integer numValueOf = Integer.valueOf(i16);
        String str3 = b0Var.f307991a.f408099d;
        List list = this.f307998b;
        m2.j("MicroMsg.Sns.SnsVideoViewMgr", "lxl startPlay, pos:%s, vid:%s, tlObjId:%s videoViewsSize: %s info %s", numValueOf, str3, str2, Integer.valueOf(((ArrayList) list).size()), onlineVideoView.N());
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            SnsTimelineVideoView snsTimelineVideoView2 = (SnsTimelineVideoView) it.next();
            if (snsTimelineVideoView2 != onlineVideoView) {
                if (snsTimelineVideoView2.t() || snsTimelineVideoView2.c0()) {
                    boolean zG = g(snsTimelineVideoView2);
                    snsTimelineVideoView2.f0(true);
                    if (zG) {
                        snsTimelineVideoView2.E();
                    }
                    m2.j("MicroMsg.Sns.SnsVideoViewMgr", "%s pause ", Integer.valueOf(snsTimelineVideoView2.hashCode()));
                } else {
                    m2.j("MicroMsg.Sns.SnsVideoViewMgr", "%s remove isPlaying:%s, isPause:%s", Integer.valueOf(snsTimelineVideoView2.hashCode()), Boolean.valueOf(snsTimelineVideoView2.t()), Boolean.valueOf(snsTimelineVideoView2.c0()));
                    arrayList.add(snsTimelineVideoView2);
                }
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            SnsTimelineVideoView snsTimelineVideoView3 = (SnsTimelineVideoView) it5.next();
            if (snsTimelineVideoView3.getParent() != null) {
                ((ViewGroup) snsTimelineVideoView3.getParent()).removeView(snsTimelineVideoView3);
            }
            ((ArrayList) list).remove(snsTimelineVideoView3);
            snsTimelineVideoView3.d0();
        }
        SnsTimelineVideoView snsTimelineVideoView4 = this.f308001e;
        if (snsTimelineVideoView4.f160773c2 != null) {
            if (x8.D0(str2, snsTimelineVideoView4.f160774d2) && this.f308001e.f160773c2.f307991a.f408099d.equals(b0Var.f307991a.f408099d)) {
                m2.j("MicroMsg.Sns.SnsVideoViewMgr", "%s has been played or playing, just resume", Integer.valueOf(this.f308001e.hashCode()));
                if (!this.f308001e.t()) {
                    this.f308001e.setScene(1);
                    this.f308001e.setSessionId(new rj.v(j1.b().h()).toString() + "_" + System.currentTimeMillis());
                    this.f308001e.setSessionTimestamp(System.currentTimeMillis());
                    SnsTimelineVideoView snsTimelineVideoView5 = this.f308001e;
                    snsTimelineVideoView5.setSnsId(snsTimelineVideoView5.f160773c2.f307994d);
                    SnsTimelineVideoView snsTimelineVideoView6 = this.f308001e;
                    snsTimelineVideoView6.setFilePath(d7.p(snsTimelineVideoView6.f160773c2.f307991a));
                }
                this.f308001e.H();
                this.f308001e.setMute(true);
                this.f308001e.a();
                SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
                return;
            }
            m2.j("MicroMsg.Sns.SnsVideoViewMgr", "%s played another video, destroy it", Integer.valueOf(this.f308001e.hashCode()));
            this.f308001e.e0();
        }
        SnsTimelineVideoView snsTimelineVideoView7 = this.f308001e;
        snsTimelineVideoView7.f160773c2 = b0Var;
        snsTimelineVideoView7.f160774d2 = str2;
        snsTimelineVideoView7.f160772b2 = v.PLAYING;
        snsTimelineVideoView7.f160775e2 = System.currentTimeMillis();
        m2.j("MicroMsg.Sns.SnsVideoViewMgr", "%s startPlay, setState PLAYING %s", Integer.valueOf(this.f308001e.hashCode()), onlineVideoView.N());
        this.f308000d = str2;
        this.f308001e.setMute(true);
        this.f308001e.M(b0Var.f307991a, b0Var.f307992b, b0Var.f307993c);
        this.f308001e.a();
        this.f308001e.z();
        this.f308001e.setScene(1);
        SnsTimelineVideoView snsTimelineVideoView8 = this.f308001e;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(new rj.v(j1.b().h()).toString());
        sb6.append("_");
        boolean z17 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        snsTimelineVideoView8.setSessionId(sb6.toString());
        this.f308001e.setSessionTimestamp(System.currentTimeMillis());
        SnsTimelineVideoView snsTimelineVideoView9 = this.f308001e;
        snsTimelineVideoView9.setSnsId(snsTimelineVideoView9.f160773c2.f307994d);
        SnsTimelineVideoView snsTimelineVideoView10 = this.f308001e;
        snsTimelineVideoView10.setFilePath(d7.p(snsTimelineVideoView10.f160773c2.f307991a));
        m2.j("MicroMsg.Sns.SnsVideoViewMgr", "lxl normal start", null);
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
    }
}
