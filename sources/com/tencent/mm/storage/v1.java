package com.tencent.mm.storage;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public final class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f183827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f183828e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f183829f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f183830g;

    public v1(di5.q qVar, y0 y0Var, kotlin.jvm.internal.h0 h0Var, Bitmap bitmap) {
        this.f183827d = qVar;
        this.f183828e = y0Var;
        this.f183829f = h0Var;
        this.f183830g = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf = Long.valueOf(this.f183828e.field_msgId);
        String str = (String) this.f183829f.f292782d;
        if (str == null) {
            str = "";
        }
        this.f183827d.invoke(lValueOf, str, this.f183830g);
    }
}
