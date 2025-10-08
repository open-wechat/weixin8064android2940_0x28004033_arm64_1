package tw4;

import com.tencent.mm.ui.base.MMGridPaper;
import com.tencent.mm.ui.base.MMGridPaperGridView;

/* loaded from: classes13.dex */
public class q2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f367761d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s2 f367762e;

    public q2(s2 s2Var, int i16) {
        this.f367762e = s2Var;
        this.f367761d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        s2 s2Var = this.f367762e;
        MMGridPaperGridView mMGridPaperGridView = (MMGridPaperGridView) s2Var.f367788a.f185800d.getChildAt(r1.getChildCount() - 1);
        int childCount = this.f367761d - (s2Var.f367788a.f185800d.getChildCount() >> 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMGridPaper", "move up, old index[%d], new index[%d]", Integer.valueOf(s2Var.f367788a.f185800d.getChildCount() - 1), Integer.valueOf(childCount));
        s2Var.f367788a.f185800d.removeViewAt(r2.getChildCount() - 1);
        MMGridPaper mMGridPaper = s2Var.f367788a;
        mMGridPaperGridView.b(childCount, mMGridPaper.f185814u, mMGridPaper.f185813t, mMGridPaper.f185802f);
        s2Var.f367788a.f185800d.addView(mMGridPaperGridView, 0);
        s2Var.f367788a.f185800d.a(s2Var.f367788a.f185800d.getChildCount() >> 1);
        MMGridPaper.a(s2Var.f367788a, -1);
    }
}
