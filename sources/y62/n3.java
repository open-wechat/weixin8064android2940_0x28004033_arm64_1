package y62;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import org.libpag.PAGFile;

/* loaded from: classes3.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f431307d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(o3 o3Var) {
        super(1);
        this.f431307d = o3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        oh5.f0 it = (oh5.f0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "tryToStartGuideTimer showAnimGuide", null);
        o3 o3Var = this.f431307d;
        View viewG3 = o3Var.G3(R.id.t2p, R.id.t2n);
        MMPAGView mMPAGView = viewG3 != null ? (MMPAGView) viewG3.findViewById(R.id.tw7) : null;
        if (mMPAGView != null) {
            mMPAGView.o(true);
        }
        if (mMPAGView != null) {
            mMPAGView.setProgress(0.0d);
        }
        if (mMPAGView != null) {
            mMPAGView.setRepeatCount(-1);
        }
        if (mMPAGView != null && mMPAGView.getUseRfx()) {
            if (mMPAGView != null) {
                mMPAGView.setComposition(RfxPagFile.Load(o3Var.B3().getAssets(), "finder_live_slide_to_close_anim_tip.pag"));
            }
        } else if (mMPAGView != null) {
            mMPAGView.setComposition(PAGFile.Load(o3Var.B3().getAssets(), "finder_live_slide_to_close_anim_tip.pag"));
        }
        if (mMPAGView != null) {
            mMPAGView.g();
        }
        if (viewG3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewG3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/FinderLiveSlideToCloseGuideController", "showAnimGuide", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewG3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewG3, "com/tencent/mm/plugin/finder/live/controller/FinderLiveSlideToCloseGuideController", "showAnimGuide", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewG3 != null) {
            viewG3.setOnTouchListener(new j3(mMPAGView, viewG3));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "showGuide guideTipView=" + viewG3, null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SLIDE_TO_CLOSE_TIP_LAST_SHOWN_MS_LONG_SYNC, Long.valueOf(System.currentTimeMillis()));
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SLIDE_TO_CLOSE_TIP_SHOWN_TIMES_INT_SYNC;
        rg0.j1.u().d().x(y2Var, Integer.valueOf(r2VarD.r(y2Var, 0) + 1));
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        p0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 1);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "reportSwipeToCloseGuideExposed json:" + jSONObject, null);
        yc2.p0.Ma(p0Var, yc2.q3.G2, string, 0L, null, null, null, null, null, 252, null);
        com.tencent.mm.sdk.platformtools.e4 e4Var = o3Var.f431390q;
        if (e4Var != null) {
            e4Var.d();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSlideToCloseGuideController", "startHideTimer", null);
        com.tencent.mm.sdk.platformtools.e4 e4Var2 = new com.tencent.mm.sdk.platformtools.e4("HideSlideToCloseTip::Timer", (com.tencent.mm.sdk.platformtools.d4) new k3(o3Var), false);
        o3Var.f431390q = e4Var2;
        e4Var2.c(5000L, 5000L);
        return oh5.f0.f319900a;
    }
}
