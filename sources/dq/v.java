package dq;

/* loaded from: classes10.dex */
public final class v extends r {

    /* renamed from: b, reason: collision with root package name */
    public final t f215403b;

    /* renamed from: c, reason: collision with root package name */
    public final u f215404c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(t groupInfo, u setInfo) {
        super(0);
        kotlin.jvm.internal.o.g(groupInfo, "groupInfo");
        kotlin.jvm.internal.o.g(setInfo, "setInfo");
        this.f215403b = groupInfo;
        this.f215404c = setInfo;
    }

    @Override // dq.r
    public boolean b(Object obj) {
        if (super.b(obj) && (obj instanceof v)) {
            v vVar = (v) obj;
            if (this.f215403b.b(vVar.f215403b) && this.f215404c.b(vVar.f215404c)) {
                return true;
            }
        }
        return false;
    }

    @Override // dq.r
    public String c() {
        return this.f215403b.c();
    }

    @Override // dq.r
    public String d() {
        return this.f215403b.d();
    }

    @Override // dq.r
    public String e() {
        return this.f215403b.e();
    }
}
