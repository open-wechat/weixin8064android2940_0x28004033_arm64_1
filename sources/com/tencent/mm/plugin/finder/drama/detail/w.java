package com.tencent.mm.plugin.finder.drama.detail;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes2.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f99506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f99507e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(long j16, t tVar) {
        super(1);
        this.f99506d = j16;
        this.f99507e = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m2.j("FinderNativeDramaPreloadCachev", "fetch cache failed " + this.f99506d + ' ' + this.f99507e.f99501a, null);
        return f0.f319900a;
    }
}
