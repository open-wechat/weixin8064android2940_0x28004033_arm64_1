package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ef extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f126232d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jf f126233e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f126234f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.c2 f126235g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f126236h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef(m82.h hVar, Continuation continuation, jf jfVar, boolean z16, androidx.recyclerview.widget.c2 c2Var, List list) {
        super(2, continuation);
        this.f126232d = hVar;
        this.f126233e = jfVar;
        this.f126234f = z16;
        this.f126235g = c2Var;
        this.f126236h = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ef(this.f126232d, continuation, this.f126233e, this.f126234f, this.f126235g, this.f126236h);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ef efVar = (ef) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        efVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x02cc A[LOOP:5: B:112:0x0292->B:125:0x02cc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03d4 A[EDGE_INSN: B:228:0x03d4->B:173:0x03d4 BREAK  A[LOOP:6: B:161:0x03ad->B:231:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[LOOP:6: B:161:0x03ad->B:231:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0169 A[LOOP:2: B:39:0x0136->B:52:0x0169, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01fb  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instructions count: 1107
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.ef.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
