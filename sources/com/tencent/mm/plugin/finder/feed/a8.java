package com.tencent.mm.plugin.finder.feed;

import android.widget.TextView;

/* loaded from: classes2.dex */
public final class a8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f100380d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e8 f100381e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f100382f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f100383g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f100384h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f100385i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(boolean z16, e8 e8Var, String str, TextView textView, int i16, int i17) {
        super(0);
        this.f100380d = z16;
        this.f100381e = e8Var;
        this.f100382f = str;
        this.f100383g = textView;
        this.f100384h = i16;
        this.f100385i = i17;
    }

    @Override // di5.a
    public Object invoke() {
        if (!this.f100380d) {
            this.f100381e.d(this.f100382f, this.f100383g, this.f100384h, this.f100385i);
        }
        return oh5.f0.f319900a;
    }
}
