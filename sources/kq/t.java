package kq;

import oh5.f0;

/* loaded from: classes10.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f293538d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar) {
        super(1);
        this.f293538d = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        v vVar = this.f293538d;
        if (zBooleanValue) {
            vVar.a(0, null);
        } else {
            vVar.a(-1, null);
        }
        return f0.f319900a;
    }
}
