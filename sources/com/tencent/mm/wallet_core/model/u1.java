package com.tencent.mm.wallet_core.model;

import java.util.HashSet;
import kotlin.Result;

/* loaded from: classes10.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f200640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f200641e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(String str, kotlinx.coroutines.q qVar) {
        super(0);
        this.f200640d = str;
        this.f200641e = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        z1 z1Var = z1.f200684a;
        String str = this.f200640d;
        HashSet hashSet = z1.f200685b;
        synchronized (hashSet) {
            if (hashSet.contains(str)) {
                z16 = false;
            } else {
                hashSet.add(str);
                z16 = true;
            }
        }
        if (z16) {
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) this.f200641e).resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        }
        return Boolean.valueOf(z16);
    }
}
