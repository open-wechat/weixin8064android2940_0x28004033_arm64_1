package hz4;

import java.util.List;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class k implements fz4.n {

    /* renamed from: a, reason: collision with root package name */
    public final List f265909a;

    public k(ky4.b model, List msgInfos) {
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(msgInfos, "msgInfos");
        this.f265909a = msgInfos;
    }

    @Override // fz4.n
    public int a() {
        return this.f265909a.size();
    }

    @Override // fz4.n
    public void b(hy4.n nVar) {
        Objects.toString(nVar);
        if (nVar != null) {
            nVar.next();
        }
    }

    @Override // fz4.n
    public void c(List list, fz4.m mVar) {
        if (list != null) {
            list.addAll(this.f265909a);
        }
        if (list != null) {
            list.size();
        }
        if (mVar != null) {
            ((hy4.e) mVar).a();
        }
    }

    @Override // fz4.n
    public void close() {
    }

    @Override // fz4.n
    public long d() {
        return 0L;
    }
}
