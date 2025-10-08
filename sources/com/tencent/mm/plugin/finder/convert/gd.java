package com.tencent.mm.plugin.finder.convert;

import android.graphics.Bitmap;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class gd implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97855a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f97856b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f97857c;

    public gd(c75.s0 s0Var, TextView textView, int i16) {
        this.f97855a = s0Var;
        this.f97856b = textView;
        this.f97857c = i16;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ((rd5.t0) rd5.t0.f344539d).B(new fd((Bitmap) obj, this.f97855a, this.f97856b, this.f97857c));
    }
}
