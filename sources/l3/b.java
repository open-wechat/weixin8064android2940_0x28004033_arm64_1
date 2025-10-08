package l3;

import com.tencent.mm.R;
import j1.z1;

/* loaded from: classes12.dex */
public final class b implements z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f295395a;

    public b(b0 b0Var) {
        this.f295395a = b0Var;
    }

    @Override // j1.z1
    public void dispose() {
        b0 b0Var = this.f295395a;
        b0Var.d();
        b0Var.setTag(R.id.p28, null);
        b0Var.f295401s.removeViewImmediate(b0Var);
    }
}
