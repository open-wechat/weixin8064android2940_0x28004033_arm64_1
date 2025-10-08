package com.tencent.mm.plugin.finder.convert;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderFeedUiActionEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class ej extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f97709d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f97710e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f97709d = oh5.h.a(new bj(this));
        this.f97710e = oh5.h.a(aj.f97377d);
    }

    public static void E3(ej ejVar, int i16, long j16, int i17, c75.s0 s0Var, int i18, int i19, int i26, Object obj) {
        ejVar.getClass();
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
        int i27 = i16 != 1 ? i16 != 2 ? i16 != 3 ? 0 : 30000 : 30001 : 30002;
        FinderFeedUiActionEvent finderFeedUiActionEvent = new FinderFeedUiActionEvent();
        dl.hb hbVar = finderFeedUiActionEvent.f51623g;
        hbVar.f213016a = j16;
        hbVar.f213017b = i27;
        hbVar.f213018c = finderVideoLayout != null ? finderVideoLayout.getVideoDurationSec() : 0;
        hbVar.f213019d = (int) ((finderVideoLayout != null ? finderVideoLayout.getCurrentPosMs() : 0L) / 1000);
        finderFeedUiActionEvent.e();
    }

    public final boolean B3(c75.s0 s0Var) {
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
        xm2.o9 videoView = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
        FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
        return finderThumbPlayerProxy != null && finderThumbPlayerProxy.getCurrentPlayMs() > ((long) ((Number) this.f97710e.getValue()).intValue());
    }

    public final boolean C3() {
        return ((Boolean) this.f97709d.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a6  */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r0v69 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [com.tencent.mm.plugin.finder.ui.zk] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v59 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D3(c75.s0 r35, int r36, com.tencent.mm.plugin.finder.model.BaseFinderFeed r37, int r38, com.tencent.mm.plugin.finder.feed.j8 r39, di5.a r40) {
        /*
            Method dump skipped, instructions count: 1160
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.ej.D3(c75.s0, int, com.tencent.mm.plugin.finder.model.BaseFinderFeed, int, com.tencent.mm.plugin.finder.feed.j8, di5.a):void");
    }

    public final void F3(BaseFinderFeed baseFinderFeed, int i16, int i17) {
        if (i17 == 10) {
            FinderFeedUiActionEvent finderFeedUiActionEvent = new FinderFeedUiActionEvent();
            long id6 = baseFinderFeed.getFeedObject().getId();
            dl.hb hbVar = finderFeedUiActionEvent.f51623g;
            hbVar.f213016a = id6;
            hbVar.getClass();
            hbVar.f213017b = 40001;
            finderFeedUiActionEvent.e();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f97709d = oh5.h.a(new bj(this));
        this.f97710e = oh5.h.a(aj.f97377d);
    }
}
