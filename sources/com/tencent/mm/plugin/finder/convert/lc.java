package com.tencent.mm.plugin.finder.convert;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class lc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f98261d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f98262e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f98263f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f98264g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc(boolean z16, boolean z17, boolean z18, LinkedList linkedList) {
        super(0);
        this.f98261d = z16;
        this.f98262e = z17;
        this.f98263f = z18;
        this.f98264g = linkedList;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f98261d && this.f98262e && !this.f98263f && this.f98264g.size() > 0);
    }
}
