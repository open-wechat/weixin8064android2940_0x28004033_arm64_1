package l32;

import com.tencent.mm.sdk.platformtools.m2;
import sf2.q6;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class z implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f295615a;

    public z(i0 i0Var) {
        this.f295615a = i0Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        i0 i0Var = this.f295615a;
        i0Var.getClass();
        m2.j("Finder.FinderPaidCollectionPresenter", "requestLoadMore CgiFinderGetTopicFeed", null);
        q6 q6Var = new q6(null, 0, 0L, 0L, 0, null, 63, null);
        ss0 ss0Var = i0Var.f295559f;
        int integer = ss0Var != null ? ss0Var.getInteger(21) : 0;
        q6Var.f355544b = integer;
        if (integer <= 0) {
            q6Var.f355544b = 16;
        }
        ss0 ss0Var2 = i0Var.f295559f;
        q6Var.f355546d = ss0Var2 != null ? ss0Var2.getLong(0) : 0L;
        q6Var.f355543a = i0Var.f295560g;
        kotlinx.coroutines.l.d(i0Var.f295558e, null, null, new g0(i0Var, q6Var, null), 3, null);
        return true;
    }
}
