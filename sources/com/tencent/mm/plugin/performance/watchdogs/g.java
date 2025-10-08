package com.tencent.mm.plugin.performance.watchdogs;

import com.tencent.matrix.util.PssInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f144245d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar) {
        super(0);
        this.f144245d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        Long lValueOf = Long.valueOf(PssInfo.f34526s.b().f34527d);
        long jLongValue = lValueOf.longValue();
        m2.j(this.f144245d.f144250c, "pss = " + jLongValue, null);
        return lValueOf;
    }
}
