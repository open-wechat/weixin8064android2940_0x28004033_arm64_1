package com.tencent.mm.ui;

import android.animation.ObjectAnimator;
import android.content.Context;

/* loaded from: classes3.dex */
public final class mk {

    /* renamed from: a, reason: collision with root package name */
    public final Context f196004a;

    /* renamed from: b, reason: collision with root package name */
    public ObjectAnimator f196005b;

    /* renamed from: c, reason: collision with root package name */
    public n7 f196006c;

    /* renamed from: d, reason: collision with root package name */
    public ObjectAnimator f196007d;

    /* renamed from: e, reason: collision with root package name */
    public n7 f196008e;

    /* renamed from: f, reason: collision with root package name */
    public ObjectAnimator f196009f;

    /* renamed from: g, reason: collision with root package name */
    public n7 f196010g;

    /* renamed from: h, reason: collision with root package name */
    public ObjectAnimator f196011h;

    /* renamed from: i, reason: collision with root package name */
    public n7 f196012i;

    public mk(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f196004a = context;
    }

    public final void a(String tag, String msg) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        kk.c(tag.concat("(Debug)"), msg, new Object[0]);
    }
}
