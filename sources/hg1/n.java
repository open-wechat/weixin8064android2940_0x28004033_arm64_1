package hg1;

import tq4.og;

/* loaded from: classes11.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ byte[] f261396d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(byte[] bArr) {
        super(2);
        this.f261396d = bArr;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        com.tencent.mm.modelbase.o rr5 = (com.tencent.mm.modelbase.o) obj;
        kotlin.jvm.internal.o.g(rr5, "rr");
        kotlin.jvm.internal.o.g((com.tencent.mm.modelbase.i) obj2, "<anonymous parameter 1>");
        rr5.f66624e = 1;
        boolean zIsSingleSession = rr5.isSingleSession();
        og reqObj = rr5.getReqObj();
        byte[] bArr = this.f261396d;
        reqObj.setPassKey(bArr);
        rr5.getReqObj().setReqPackControl(new m(reqObj, bArr, zIsSingleSession));
        return oh5.f0.f319900a;
    }
}
