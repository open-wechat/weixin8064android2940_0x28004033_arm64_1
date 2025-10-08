package w95;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;

/* loaded from: classes10.dex */
public abstract class c implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f390007d;

    /* renamed from: e, reason: collision with root package name */
    public int f390008e;

    /* renamed from: f, reason: collision with root package name */
    public d f390009f;

    public abstract void a(d dVar);

    public abstract boolean b(int i16, int i17, d dVar);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        u0 u0Var;
        Object obj;
        if (!(n1Var instanceof d) || b(i16, i17, (d) n1Var) || (u0Var = this.f390007d) == null || (obj = this.f390009f) == null || !(obj instanceof n1)) {
            return;
        }
        u0Var.onSceneEnd(i16, i17, str, (n1) obj);
    }
}
