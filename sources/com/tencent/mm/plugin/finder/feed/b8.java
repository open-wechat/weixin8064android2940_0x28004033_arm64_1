package com.tencent.mm.plugin.finder.feed;

import android.widget.TextView;

/* loaded from: classes2.dex */
public final class b8 implements oj0.a {

    /* renamed from: a */
    public final /* synthetic */ String f100508a;

    /* renamed from: b */
    public final /* synthetic */ e8 f100509b;

    /* renamed from: c */
    public final /* synthetic */ String f100510c;

    /* renamed from: d */
    public final /* synthetic */ TextView f100511d;

    /* renamed from: e */
    public final /* synthetic */ int f100512e;

    /* renamed from: f */
    public final /* synthetic */ int f100513f;

    public b8(String str, e8 e8Var, String str2, TextView textView, int i16, int i17) {
        this.f100508a = str;
        this.f100509b = e8Var;
        this.f100510c = str2;
        this.f100511d = textView;
        this.f100512e = i16;
        this.f100513f = i17;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FavListDrawerPresenter", "setImageDownloadListener iconUrl:" + this.f100508a + " success\uff1a" + z16, null);
        ah0.v.V(new a8(z16, this.f100509b, this.f100510c, this.f100511d, this.f100512e, this.f100513f));
    }
}
