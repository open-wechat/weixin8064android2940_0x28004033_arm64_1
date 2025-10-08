package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.HashSet;

/* loaded from: classes6.dex */
public final class x8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h9 f100216d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f100217e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(h9 h9Var, String str) {
        super(1);
        this.f100216d = h9Var;
        this.f100217e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        HashSet changePath = (HashSet) obj;
        kotlin.jvm.internal.o.g(changePath, "changePath");
        this.f100216d.n1(this.f100217e, h8.f99758d, changePath);
        return oh5.f0.f319900a;
    }
}
