package com.tencent.mm.feature.performance;

import java.util.Map;

/* loaded from: classes10.dex */
public final class q4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String[] f63698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Throwable f63699e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f63700f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(String[] strArr, Throwable th6, Map map) {
        super(1);
        this.f63698d = strArr;
        this.f63699e = th6;
        this.f63700f = map;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        gl0.u0 reportStage = (gl0.u0) obj;
        kotlin.jvm.internal.o.g(reportStage, "$this$reportStage");
        String[] strArr = this.f63698d;
        reportStage.f254230a = ph5.z.i0(strArr, ji5.p.l(1, strArr.length));
        reportStage.f254231b = this.f63699e;
        Map map = this.f63700f;
        if (map != null) {
            reportStage.f254232c = map;
        }
        return oh5.f0.f319900a;
    }
}
