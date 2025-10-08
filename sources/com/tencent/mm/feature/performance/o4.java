package com.tencent.mm.feature.performance;

/* loaded from: classes10.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63678d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(String str) {
        super(1);
        this.f63678d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        gl0.u0 reportStage = (gl0.u0) obj;
        kotlin.jvm.internal.o.g(reportStage, "$this$reportStage");
        String[] strArr = new String[2];
        strArr[0] = this.f63678d;
        strArr[1] = com.tencent.mm.sdk.platformtools.a3.f181967h ? "1" : "0";
        reportStage.f254230a = ph5.c0.i(strArr);
        reportStage.f254231b = new Throwable();
        return oh5.f0.f319900a;
    }
}
