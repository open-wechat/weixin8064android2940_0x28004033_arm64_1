package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.kr2;

/* loaded from: classes5.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f100200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f100201e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f100202f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(String str, int i16, String str2) {
        super(1);
        this.f100200d = str;
        this.f100201e = i16;
        this.f100202f = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        kr2 it = (kr2) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String str = this.f100200d;
        boolean z16 = (str.length() > 0) && ph5.n0.M(b1.f99598f, it.f403377i) && (i16 = this.f100201e) != 3 && i16 != 6;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f100202f, it.f403377i + " must be remove for account block! " + str, null);
        }
        return Boolean.valueOf(z16);
    }
}
