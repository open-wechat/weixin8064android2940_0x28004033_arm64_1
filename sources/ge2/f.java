package ge2;

import android.view.View;
import s65.n0;
import wq4.ry1;
import y62.da;
import y62.ta;
import yc2.r1;

/* loaded from: classes.dex */
public final class f extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f237737a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ry1 f237738b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f237739c;

    public f(l lVar, ry1 ry1Var, e eVar) {
        this.f237737a = lVar;
        this.f237738b = ry1Var;
        this.f237739c = eVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            l lVar = this.f237737a;
            if (lVar.f237753f) {
                return;
            }
            da daVar = ta.f431769x;
            tb2.e liveRoomData = lVar.f237751d.getLiveRoomData();
            ry1 ry1Var = this.f237738b;
            daVar.a(liveRoomData, 1, 3, (24 & 8) != 0 ? null : ry1Var.getString(0), (24 & 16) != 0 ? null : null);
            if (this.f237739c.f237732d.isShown()) {
                return;
            }
            daVar.d(lVar.f237751d.getLiveRoomData(), r1.E2, ry1Var.getString(0));
        }
    }
}
