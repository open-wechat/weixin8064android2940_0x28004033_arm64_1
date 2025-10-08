package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f177709d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Continuation continuation) {
        super(1);
        this.f177709d = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IPCInteger it = (IPCInteger) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Result.Companion companion = Result.INSTANCE;
        this.f177709d.resumeWith(Result.m311constructorimpl(Integer.valueOf(it.f64404d)));
        return oh5.f0.f319900a;
    }
}
