package c81;

import android.app.Activity;

/* loaded from: classes6.dex */
public class r implements ue.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f20757a;

    public r(v vVar) {
        this.f20757a = vVar;
    }

    @Override // ue.o
    public void b(String[] strArr, int[] iArr) {
        v vVar = this.f20757a;
        Activity activityL0 = vVar.f20795e.getPageView() != null ? vVar.f20795e.getPageView().L0() : null;
        if (activityL0 == null) {
            return;
        }
        vVar.f20797g.g(activityL0, 119, strArr, iArr);
    }
}
