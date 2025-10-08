package i72;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.th1;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd2.p f267864d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(xd2.p pVar) {
        super(1);
        this.f267864d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderContact finderContact;
        String str = ((xd2.p) obj).f422721c;
        th1 th1Var = this.f267864d.f422736r;
        return Boolean.valueOf(kotlin.jvm.internal.o.b(str, (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getUsername()));
    }
}
