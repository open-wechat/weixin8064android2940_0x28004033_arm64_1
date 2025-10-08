package cl2;

import wq4.fx0;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f24736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f24737e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(di5.l lVar, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f24736d = lVar;
        this.f24737e = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        fx0 item = (fx0) obj;
        kotlin.jvm.internal.o.g(item, "item");
        boolean zBooleanValue = ((Boolean) this.f24736d.invoke(item)).booleanValue();
        if (zBooleanValue) {
            this.f24737e.f292771d = true;
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
