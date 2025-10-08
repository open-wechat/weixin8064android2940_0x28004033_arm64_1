package com.tencent.mm.plugin.finder.live.plugin;

import wq4.rh2;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class cr extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f106269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f106270e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f106271f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f106272g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f106273h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr(nr nrVar, String str, boolean z16, long j16, kotlin.jvm.internal.h0 h0Var) {
        super(4);
        this.f106269d = nrVar;
        this.f106270e = str;
        this.f106271f = z16;
        this.f106272g = j16;
        this.f106273h = h0Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        rh2 resp = (rh2) obj4;
        kotlin.jvm.internal.o.g(resp, "resp");
        nr nrVar = this.f106269d;
        String str = this.f106270e;
        nr.G1(nrVar, iIntValue, iIntValue2, str.toString(), resp.getString(1), null, 16, null);
        nr nrVar2 = this.f106269d;
        if (iIntValue == 0 && iIntValue2 == 0) {
            nr.x1(nrVar2, this.f106271f, this.f106272g, str);
        }
        ks ksVar = nrVar2.U;
        if (ksVar != null) {
            String string = ((xa1) this.f106273h.f292782d).getString(2);
            if (string == null) {
                string = "";
            }
            ksVar.a("sendReplyMsg", string, iIntValue, iIntValue2);
        }
        return oh5.f0.f319900a;
    }
}
