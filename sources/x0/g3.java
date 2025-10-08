package x0;

import j1.d5;

/* loaded from: classes3.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f418737d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(d5 d5Var) {
        super(1);
        this.f418737d = d5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return (Float) ((di5.l) this.f418737d.getValue()).invoke(Float.valueOf(((Number) obj).floatValue()));
    }
}
