package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.sdk.platformtools.b4;
import com.tencent.mm.sdk.platformtools.fa;
import com.tencent.mm.sdk.platformtools.y3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f88928d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f88929e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f88930f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f88931g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f88932h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ lh4.a f88933i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f88934m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f88935n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f88936o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f88937p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f88938q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f88939r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f88940s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f88941t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(long j16, String str, Continuation continuation, String str2, lh4.a aVar, boolean z16, boolean z17, int i16, int i17, int i18, String str3, long j17, String str4) {
        super(2, continuation);
        this.f88930f = j16;
        this.f88931g = str;
        this.f88932h = str2;
        this.f88933i = aVar;
        this.f88934m = z16;
        this.f88935n = z17;
        this.f88936o = i16;
        this.f88937p = i17;
        this.f88938q = i18;
        this.f88939r = str3;
        this.f88940s = j17;
        this.f88941t = str4;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h2 h2Var = new h2(this.f88930f, this.f88931g, continuation, this.f88932h, this.f88933i, this.f88934m, this.f88935n, this.f88936o, this.f88937p, this.f88938q, this.f88939r, this.f88940s, this.f88941t);
        h2Var.f88929e = obj;
        return h2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        ArrayList<z1> arrayList;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f88928d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var2 = (kotlinx.coroutines.x0) this.f88929e;
            long j16 = this.f88930f;
            this.f88929e = x0Var2;
            this.f88928d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
            x0Var = x0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (kotlinx.coroutines.x0) this.f88929e;
            ResultKt.throwOnFailure(obj);
        }
        if (!kotlinx.coroutines.y0.h(x0Var)) {
            return oh5.f0.f319900a;
        }
        fa faVar = fa.f182084a;
        String str = this.f88931g;
        synchronized (faVar) {
            HashMap map = fa.f182086c;
            Object obj2 = map.get(str);
            Queue queue = obj2 instanceof Queue ? (Queue) obj2 : null;
            if (queue != null) {
                map.remove(str);
                arrayList = new ArrayList(queue);
            } else {
                arrayList = null;
            }
        }
        if (arrayList != null) {
            for (z1 z1Var : arrayList) {
                String str2 = z1Var.f89113b;
                String strI = d.i(str2, false);
                lh4.b bVar = lh4.y.N;
                p2 p2Var = p2.f89035a;
                y3 y3Var = p2.f89037c;
                String str3 = this.f88932h;
                lh4.a aVar2 = this.f88933i;
                fl1.o oVar = new fl1.o(str2, strI, bVar, y3Var, null, str3, null, aVar2, this.f88934m, aVar2 != null ? lh4.a0.b(aVar2) : null, null, 1104, null);
                if (!oVar.w()) {
                    sj4.e eVar = sj4.e.f356835g;
                    sj4.f fVar = sj4.f.f356839f;
                    String str4 = z1Var.f89112a;
                    int i17 = this.f88936o;
                    int i18 = this.f88937p;
                    int i19 = this.f88938q;
                    String str5 = this.f88939r;
                    sj4.g.a(eVar, fVar, str4, i17, i18, i19, str5, str5);
                    p2.a(p2Var, z1Var.f89114c, z1Var.f89112a, oVar, 0, z1Var.f89116e, this.f88933i);
                    x2.f89097a.a(this.f88940s, this.f88941t, 13);
                } else if (!z1Var.f89115d) {
                    int iMax = Math.max(oVar.n() - 60, 60);
                    oVar.o();
                    if (oVar.o() || ((oVar.f() > 0 && b4.a(oVar.f(), iMax)) || this.f88935n)) {
                        sj4.e eVar2 = sj4.e.f356834f;
                        sj4.f fVar2 = sj4.f.f356839f;
                        String str6 = z1Var.f89112a;
                        int i26 = this.f88936o;
                        int i27 = this.f88937p;
                        int i28 = this.f88938q;
                        String str7 = this.f88939r;
                        sj4.g.a(eVar2, fVar2, str6, i26, i27, i28, str7, str7);
                        p2.a(p2Var, z1Var.f89114c, z1Var.f89112a, oVar, 0, z1Var.f89116e, this.f88933i);
                        x2.f89097a.a(this.f88940s, this.f88941t, 13);
                    } else {
                        x2.f89097a.a(this.f88940s, this.f88941t, 12);
                        sj4.e eVar3 = sj4.e.f356833e;
                        sj4.f fVar3 = sj4.f.f356839f;
                        String str8 = z1Var.f89112a;
                        int i29 = this.f88936o;
                        int i36 = this.f88937p;
                        int i37 = this.f88938q;
                        String str9 = this.f88939r;
                        sj4.g.a(eVar3, fVar3, str8, i29, i36, i37, str9, str9);
                    }
                }
            }
        }
        fa.f182085b.remove(this.f88931g);
        return oh5.f0.f319900a;
    }
}
