package com.tencent.mm.plugin.finder.feed;

import android.graphics.Bitmap;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class z7 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ e8 f105366a;

    /* renamed from: b */
    public final /* synthetic */ String f105367b;

    /* renamed from: c */
    public final /* synthetic */ TextView f105368c;

    /* renamed from: d */
    public final /* synthetic */ int f105369d;

    /* renamed from: e */
    public final /* synthetic */ int f105370e;

    /* renamed from: f */
    public final /* synthetic */ String f105371f;

    public z7(e8 e8Var, String str, TextView textView, int i16, int i17, String str2) {
        this.f105366a = e8Var;
        this.f105367b = str;
        this.f105368c = textView;
        this.f105369d = i16;
        this.f105370e = i17;
        this.f105371f = str2;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new y7((Bitmap) obj, this.f105366a, this.f105367b, this.f105368c, this.f105369d, this.f105370e, this.f105371f));
    }
}
