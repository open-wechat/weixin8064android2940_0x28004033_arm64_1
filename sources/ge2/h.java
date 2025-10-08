package ge2;

import android.view.View;
import s65.n0;
import wq4.ry1;
import y62.da;
import y62.ta;
import yc2.r1;

/* loaded from: classes.dex */
public final class h extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f237742a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ry1 f237743b;

    public h(l lVar, ry1 ry1Var) {
        this.f237742a = lVar;
        this.f237743b = ry1Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            l lVar = this.f237742a;
            if (lVar.f237753f) {
                return;
            }
            da daVar = ta.f431769x;
            tb2.e liveRoomData = lVar.f237751d.getLiveRoomData();
            r1 r1Var = r1.F2;
            ry1 ry1Var = this.f237743b;
            daVar.d(liveRoomData, r1Var, ry1Var.getString(0));
            daVar.a(lVar.f237751d.getLiveRoomData(), 1, 8, (24 & 8) != 0 ? null : ry1Var.getString(0), (24 & 16) != 0 ? null : null);
        }
    }
}
