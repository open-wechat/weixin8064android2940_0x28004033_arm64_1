package com.tencent.mm.feature.finder.live;

import android.content.Context;
import android.widget.ImageView;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f62920d;

    /* renamed from: e, reason: collision with root package name */
    public int f62921e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f62922f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v4 f62923g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f62924h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f62925i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f62926m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f62927n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ImageView f62928o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(v4 v4Var, int i16, Context context, long j16, String str, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f62923g = v4Var;
        this.f62924h = i16;
        this.f62925i = context;
        this.f62926m = j16;
        this.f62927n = str;
        this.f62928o = imageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j3 j3Var = new j3(this.f62923g, this.f62924h, this.f62925i, this.f62926m, this.f62927n, this.f62928o, continuation);
        j3Var.f62922f = obj;
        return j3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlinx.coroutines.x0 x0Var;
        Set set;
        kotlinx.coroutines.x0 x0Var2;
        Set set2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f62921e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        int i17 = this.f62924h;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            set2 = (Set) this.f62920d;
            x0Var2 = (kotlinx.coroutines.x0) this.f62922f;
            try {
                ResultKt.throwOnFailure(obj);
                set2.remove(x0Var2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "#executeCirculationFillingActivityIcon source=" + i17 + " remove done. setCount=" + set2.size(), null);
                return f0Var;
            } catch (Throwable th6) {
                th = th6;
                set2.remove(x0Var2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "#executeCirculationFillingActivityIcon source=" + i17 + " remove done. setCount=" + set2.size(), null);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var3 = (kotlinx.coroutines.x0) this.f62922f;
        v4 v4Var = this.f62923g;
        Set linkedHashSet = (Set) ((LinkedHashMap) v4Var.G).get(new Integer(i17));
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            v4Var.G.put(new Integer(i17), linkedHashSet);
        }
        Set set3 = linkedHashSet;
        set3.add(x0Var3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "#executeCirculationFillingActivityIcon source=" + i17 + " add done. setCount=" + set3.size(), null);
        try {
            Context context = this.f62925i;
            long j16 = this.f62926m;
            String str = this.f62927n;
            ImageView imageView = this.f62928o;
            this.f62922f = x0Var3;
            this.f62920d = set3;
            this.f62921e = 1;
            try {
                v4Var.getClass();
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                x0Var = x0Var3;
                try {
                    set = set3;
                } catch (Throwable th7) {
                    th = th7;
                    set = set3;
                    x0Var2 = x0Var;
                    set2 = set;
                    set2.remove(x0Var2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "#executeCirculationFillingActivityIcon source=" + i17 + " remove done. setCount=" + set2.size(), null);
                    throw th;
                }
                try {
                    Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new n2(j16, v4Var, context, str, imageView, null), this);
                    if (objG != aVar) {
                        objG = f0Var;
                    }
                    if (objG == aVar) {
                        return aVar;
                    }
                    x0Var2 = x0Var;
                    set2 = set;
                    set2.remove(x0Var2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "#executeCirculationFillingActivityIcon source=" + i17 + " remove done. setCount=" + set2.size(), null);
                    return f0Var;
                } catch (Throwable th8) {
                    th = th8;
                    x0Var2 = x0Var;
                    set2 = set;
                    set2.remove(x0Var2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "#executeCirculationFillingActivityIcon source=" + i17 + " remove done. setCount=" + set2.size(), null);
                    throw th;
                }
            } catch (Throwable th9) {
                th = th9;
                x0Var = x0Var3;
            }
        } catch (Throwable th10) {
            th = th10;
            x0Var = x0Var3;
        }
    }
}
