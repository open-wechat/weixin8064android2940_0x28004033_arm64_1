package bi1;

import com.tencent.unit_rc.BaseObject;

/* loaded from: classes9.dex */
public final class u0 extends BaseObject implements b94.y {

    /* renamed from: d, reason: collision with root package name */
    public final b94.y f16301d;

    public u0(b94.y delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f16301d = delegate;
    }

    @Override // b94.y
    public void G() {
        this.f16301d.G();
    }

    @Override // b94.y
    public void d0(b94.u uVar) {
        this.f16301d.d0(uVar);
    }

    @Override // com.tencent.unit_rc.BaseObject, com.tencent.unit_rc.BaseObjectDef
    public long getStrongPointer() {
        return this.f16301d.getStrongPointer();
    }

    @Override // com.tencent.unit_rc.BaseObject, com.tencent.unit_rc.BaseObjectDef
    public long getWeakPointer() {
        return this.f16301d.getWeakPointer();
    }

    @Override // com.tencent.unit_rc.BaseObject, com.tencent.unit_rc.BaseObjectDef
    public boolean isProxy() {
        return this.f16301d.isProxy();
    }

    @Override // com.tencent.unit_rc.BaseObject, com.tencent.unit_rc.BaseObjectDef
    public void notifyFieldUpdated(int i16) {
        this.f16301d.notifyFieldUpdated(i16);
    }
}
