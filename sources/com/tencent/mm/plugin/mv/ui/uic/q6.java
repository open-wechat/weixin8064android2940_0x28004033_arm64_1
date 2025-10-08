package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.lh4;

/* loaded from: classes7.dex */
public final class q6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f142571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t6 f142572e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(t6 t6Var, Continuation continuation) {
        super(2, continuation);
        this.f142572e = t6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q6(this.f142572e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList list;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f142571d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t6 t6Var = this.f142572e;
            AppCompatActivity activity = t6Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            LinkedList linkedListC3 = ((h6) d05.z.f207384a.a(activity).a(h6.class)).C3();
            t6Var.getClass();
            kotlin.jvm.internal.o.g(linkedListC3, "<set-?>");
            t6Var.f142647g = linkedListC3;
            StringBuilder sb6 = new StringBuilder("initBgTrackView size:");
            sb6.append(t6Var.f142645e.size());
            sb6.append(", mediaInfoList.size:");
            sb6.append(t6Var.f142647g.size());
            sb6.append(", trackData?.refObjectList.size:");
            lh4 lh4Var = t6Var.f142644d;
            sb6.append((lh4Var == null || (list = lh4Var.getList(1)) == null) ? null : new Integer(list.size()));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvPreviewTrackUIC", sb6.toString(), null);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            p6 p6Var = new p6(t6Var, null);
            this.f142571d = 1;
            if (kotlinx.coroutines.l.g(f3Var, p6Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
