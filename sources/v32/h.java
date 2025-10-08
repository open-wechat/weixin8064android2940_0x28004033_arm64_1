package v32;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.xe;
import com.tencent.mm.plugin.finder.view.FinderLiveBubbleLayoutCompatSlideEnter;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.libpag.PAGFile;
import rg0.j1;
import s65.x5;
import x52.nl;

/* loaded from: classes2.dex */
public final class h extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i f378008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(1);
        this.f378008d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Boolean boolValueOf;
        Context context;
        Window window;
        q5.a aVar;
        FinderLiveBubbleLayoutCompatSlideEnter finderLiveBubbleLayoutCompatSlideEnter;
        f0 it = (f0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i iVar = this.f378008d;
        u42.g gVar = iVar.f369882d;
        r rVar = gVar.f369891m;
        xe xeVar = rVar instanceof xe ? (xe) rVar : null;
        s0 s0Var = gVar.f369890i;
        if (s0Var == null || (finderLiveBubbleLayoutCompatSlideEnter = (FinderLiveBubbleLayoutCompatSlideEnter) s0Var.n(R.id.szd)) == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(finderLiveBubbleLayoutCompatSlideEnter.L || finderLiveBubbleLayoutCompatSlideEnter.M);
        }
        StringBuilder sb6 = new StringBuilder("tryToStartGuideTimer showAnimGuide tabType=");
        sb6.append(xeVar != null ? Integer.valueOf(xeVar.f98486h) : null);
        sb6.append(" isSliding=");
        sb6.append(boolValueOf);
        m2.j("FinderLiveSlideEnterLiveTipController", sb6.toString(), null);
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.o.b(boolValueOf, bool)) {
            m2.j("FinderLiveSlideEnterLiveTipController", "in sliding", null);
        } else {
            if (xeVar != null && xeVar.f98486h == 4) {
                u42.g gVar2 = iVar.f369882d;
                s0 s0Var2 = gVar2.f369890i;
                if (s0Var2 != null && (context = s0Var2.f20431e) != null) {
                    iVar.M3();
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                    s0 s0Var3 = gVar2.f369890i;
                    View viewH = (s0Var3 == null || (aVar = s0Var3.f20433g) == null) ? null : aVar.h();
                    ViewGroup viewGroup = (ViewGroup) layoutInflaterFrom.inflate(R.layout.e4i, viewH instanceof ViewGroup ? (ViewGroup) viewH : null, false);
                    iVar.f378011g = viewGroup;
                    MMPAGView mMPAGView = viewGroup != null ? (MMPAGView) viewGroup.findViewById(R.id.tw6) : null;
                    if (mMPAGView != null) {
                        mMPAGView.o(nl.f420402a.a(x5.f352676d2));
                    }
                    if (mMPAGView != null) {
                        mMPAGView.setProgress(0.0d);
                    }
                    if (mMPAGView != null) {
                        mMPAGView.setRepeatCount(-1);
                    }
                    if (mMPAGView != null && mMPAGView.getUseRfx()) {
                        if (mMPAGView != null) {
                            mMPAGView.setComposition(RfxPagFile.Load(context.getAssets(), "finder_live_slide_to_enter_anim_tip.pag"));
                        }
                    } else if (mMPAGView != null) {
                        mMPAGView.setComposition(PAGFile.Load(context.getAssets(), "finder_live_slide_to_enter_anim_tip.pag"));
                    }
                    if (mMPAGView != null) {
                        mMPAGView.g();
                    }
                    ViewGroup viewGroup2 = iVar.f378011g;
                    if (viewGroup2 != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewGroup2, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        int iIntValue = ((Integer) arrayList.get(0)).intValue();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(iIntValue));
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewGroup2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/convertcontroller/FinderLiveSlideEnterLiveTipController", "showAnimGuide", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewGroup2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewGroup2, "com/tencent/mm/plugin/finder/convert/convertcontroller/FinderLiveSlideEnterLiveTipController", "showAnimGuide", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        ie0.a.f(viewGroup2, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    ViewGroup viewGroup3 = iVar.f378011g;
                    if (viewGroup3 != null) {
                        viewGroup3.setOnTouchListener(new d(mMPAGView, iVar));
                    }
                    Activity activity = context instanceof Activity ? (Activity) context : null;
                    View decorView = (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView();
                    ViewGroup viewGroup4 = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
                    if (viewGroup4 != null) {
                        iVar.N3(false);
                        viewGroup4.addView(iVar.f378011g);
                    }
                    m2.j("FinderLiveSlideEnterLiveTipController", "showGuide guideTipView=" + iVar.f378011g, null);
                }
                j1.u().d().x(y2.USERINFO_FINDER_LIVE_FEED_SHOW_SLIDE_TO_ENTER_BOOLEAN_SYNC, bool);
                e4 e4Var = iVar.f378010f;
                if (e4Var != null) {
                    e4Var.d();
                }
                m2.j("FinderLiveSlideEnterLiveTipController", "startHideTimer", null);
                e4 e4Var2 = new e4("HideSlideToCloseTip::Timer", (d4) new e(iVar), false);
                iVar.f378010f = e4Var2;
                e4Var2.c(5000L, 5000L);
            }
        }
        return f0.f319900a;
    }
}
