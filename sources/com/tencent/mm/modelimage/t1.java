package com.tencent.mm.modelimage;

import com.tencent.mm.modelscan.ScanCodeInfo;

/* loaded from: classes3.dex */
public final class t1 implements un4.a {

    /* renamed from: a, reason: collision with root package name */
    public final ScanCodeInfo f67082a;

    public t1(ScanCodeInfo scanCodeInfo) {
        this.f67082a = scanCodeInfo;
    }

    @Override // un4.a
    public boolean a() {
        return this.f67082a != null;
    }

    @Override // un4.a
    public un4.b b(un4.b msgSrc) {
        kotlin.jvm.internal.o.g(msgSrc, "msgSrc");
        ScanCodeInfo scanCodeInfo = this.f67082a;
        un4.p pVar = null;
        if (scanCodeInfo != null) {
            String str = scanCodeInfo.f67132d;
            if (!(str.length() == 0)) {
                pVar = new un4.p();
                pVar.o(str);
                pVar.p(scanCodeInfo.f67133e);
            }
        }
        msgSrc.A(pVar);
        return msgSrc;
    }
}
