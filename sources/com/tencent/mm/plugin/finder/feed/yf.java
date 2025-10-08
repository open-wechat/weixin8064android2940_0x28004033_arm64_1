package com.tencent.mm.plugin.finder.feed;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ad2;
import wq4.of1;
import wq4.vq0;

/* loaded from: classes.dex */
public final class yf extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f105284d;

    /* renamed from: e */
    public final /* synthetic */ bg f105285e;

    /* renamed from: f */
    public final /* synthetic */ long f105286f;

    /* renamed from: g */
    public final /* synthetic */ String f105287g;

    /* renamed from: h */
    public final /* synthetic */ kotlin.jvm.internal.h0 f105288h;

    /* renamed from: i */
    public final /* synthetic */ kotlin.jvm.internal.c0 f105289i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf(m82.h hVar, Continuation continuation, bg bgVar, long j16, String str, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.c0 c0Var) {
        super(2, continuation);
        this.f105284d = hVar;
        this.f105285e = bgVar;
        this.f105286f = j16;
        this.f105287g = str;
        this.f105288h = h0Var;
        this.f105289i = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new yf(this.f105284d, continuation, this.f105285e, this.f105286f, this.f105287g, this.f105288h, this.f105289i);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        yf yfVar = (yf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        yfVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        vq0 vq0Var = (vq0) ((m82.i) this.f105284d).f303345b;
        bg bgVar = this.f105285e;
        String str = bgVar.f100522d;
        StringBuilder sb6 = new StringBuilder("tryFetchAutoSwipeInfo feedId:");
        sb6.append(ah0.v.t(this.f105286f));
        sb6.append(" nonceId:");
        sb6.append(this.f105287g);
        sb6.append(" result:");
        LinkedList list = vq0Var.getList(1);
        sb6.append(list != null ? new Integer(list.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        LinkedList<ad2> list2 = vq0Var.getList(1);
        if (list2 != null) {
            for (ad2 ad2Var : list2) {
                boolean z16 = false;
                long j16 = ad2Var != null ? ad2Var.getLong(0) : 0L;
                kotlin.jvm.internal.o.d(ad2Var);
                bg.B3(bgVar, j16, ad2Var);
                String str2 = bgVar.f100522d;
                StringBuilder sb7 = new StringBuilder("tryFetchPreloadInfo, needSwipe: ");
                of1 of1Var = (of1) ad2Var.getCustom(15);
                sb7.append(of1Var != null ? Boolean.valueOf(of1Var.getBoolean(0)) : null);
                sb7.append(", wording: ");
                of1 of1Var2 = (of1) ad2Var.getCustom(15);
                sb7.append(of1Var2 != null ? of1Var2.getString(1) : null);
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
                of1 of1Var3 = (of1) ad2Var.getCustom(15);
                if (of1Var3 != null && of1Var3.getBoolean(0)) {
                    z16 = true;
                }
                if (z16) {
                    of1 of1Var4 = (of1) ad2Var.getCustom(15);
                    if (of1Var4 == null || (string = of1Var4.getString(1)) == null) {
                        string = "";
                    }
                    this.f105288h.f292782d = string;
                    this.f105289i.f292771d = true;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
