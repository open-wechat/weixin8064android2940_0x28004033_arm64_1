package pl3;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c1 f328154d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c1 c1Var) {
        super(1);
        this.f328154d = c1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return (i1) ((ArrayList) this.f328154d.f328172f).get(((Number) obj).intValue());
    }
}
