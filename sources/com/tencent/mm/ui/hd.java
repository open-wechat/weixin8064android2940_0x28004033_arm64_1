package com.tencent.mm.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class hd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LayoutInflater f195704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f195705e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f195706f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f195707g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(LayoutInflater layoutInflater, int i16, ViewGroup viewGroup, boolean z16) {
        super(0);
        this.f195704d = layoutInflater;
        this.f195705e = i16;
        this.f195706f = viewGroup;
        this.f195707g = z16;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f195704d.inflate(this.f195705e, this.f195706f, this.f195707g);
    }
}
