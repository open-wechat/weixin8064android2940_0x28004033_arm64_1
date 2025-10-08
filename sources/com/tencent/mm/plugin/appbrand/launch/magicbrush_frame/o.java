package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import kotlin.Result;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.q f79439d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(kotlinx.coroutines.q qVar) {
        super(1);
        this.f79439d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IPCVoid it = (IPCVoid) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Result.Companion companion = Result.INSTANCE;
        oh5.f0 f0Var = oh5.f0.f319900a;
        ((kotlinx.coroutines.r) this.f79439d).resumeWith(Result.m311constructorimpl(f0Var));
        return f0Var;
    }
}
