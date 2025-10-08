package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.z9;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f88955d;

    /* renamed from: e */
    public final /* synthetic */ String f88956e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f88957f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f88956e = str;
        this.f88957f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f88956e, this.f88957f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String PROCESS_MAIN;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f88955d;
        String str = this.f88956e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (t3.b() && kotlin.jvm.internal.o.b(str, z9.f182651c)) {
                PROCESS_MAIN = z9.f182649a;
                kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
            } else {
                PROCESS_MAIN = str;
            }
            StringBuilder sb6 = new StringBuilder("[TRACE_VIDEO_PRELOAD] doCacheVideo  url:");
            kotlin.jvm.internal.h0 h0Var = this.f88957f;
            Bundle bundle = (Bundle) h0Var.f292782d;
            sb6.append(bundle != null ? bundle.getString("url") : null);
            sb6.append("  length:");
            Bundle bundle2 = (Bundle) h0Var.f292782d;
            sb6.append(bundle2 != null ? new Long(bundle2.getLong("length")) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", sb6.toString(), null);
            com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN, (Parcelable) h0Var.f292782d, i.f88946d, null);
            this.f88955d = 1;
            if (kotlinx.coroutines.j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        q.f89041a.c(str);
        return oh5.f0.f319900a;
    }
}
