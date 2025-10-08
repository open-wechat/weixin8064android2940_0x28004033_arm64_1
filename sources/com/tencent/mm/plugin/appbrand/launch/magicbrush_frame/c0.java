package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f79392d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(kotlinx.coroutines.q qVar) {
        super(2);
        this.f79392d = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str;
        int iIntValue = ((Number) obj).intValue();
        String str2 = (String) obj2;
        Result.Companion companion = Result.INSTANCE;
        int i16 = a.f79383d;
        if (str2 == null || str2.length() == 0) {
            str = "error (" + iIntValue + ')';
        } else {
            str = str2 + " (" + iIntValue + ')';
        }
        ((kotlinx.coroutines.r) this.f79392d).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new a(str))));
        return oh5.f0.f319900a;
    }
}
