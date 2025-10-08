package tw4;

import com.tencent.mm.ui.base.MMGridPaper;
import com.tencent.mm.ui.base.MMGridPaperGridView;

/* loaded from: classes13.dex */
public class r2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f367776d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s2 f367777e;

    public r2(s2 s2Var, int i16) {
        this.f367777e = s2Var;
        this.f367776d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        s2 s2Var = this.f367777e;
        MMGridPaperGridView mMGridPaperGridView = (MMGridPaperGridView) s2Var.f367788a.f185800d.getChildAt(0);
        int childCount = this.f367776d + (s2Var.f367788a.f185800d.getChildCount() >> 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMGridPaper", "move down, old index[0], new index[%d]", Integer.valueOf(childCount));
        s2Var.f367788a.f185800d.removeViewAt(0);
        MMGridPaper mMGridPaper = s2Var.f367788a;
        mMGridPaperGridView.b(childCount, mMGridPaper.f185814u, mMGridPaper.f185813t, mMGridPaper.f185802f);
        s2Var.f367788a.f185800d.addView(mMGridPaperGridView);
        s2Var.f367788a.f185800d.a(s2Var.f367788a.f185800d.getChildCount() >> 1);
        MMGridPaper.a(s2Var.f367788a, 1);
    }
}
