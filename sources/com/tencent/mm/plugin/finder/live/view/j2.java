package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public abstract class j2 extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final tb2.e f110039d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f110040e;

    /* renamed from: f, reason: collision with root package name */
    public int f110041f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f110042g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(tb2.e liveData, Context context) {
        super(context);
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(context, "context");
        this.f110039d = liveData;
    }

    public abstract void a(int i16);

    public void b() {
    }

    public void c(int i16) {
    }

    public void d(int i16) {
    }

    public abstract void e();

    public abstract void f();

    public abstract void g(boolean z16, int i16);

    public final int getInitIndex() {
        return this.f110041f;
    }

    public final tb2.e getLiveData() {
        return this.f110039d;
    }

    public abstract void h(long j16);

    public void i(tb2.e eVar) {
    }

    public abstract void j();

    public abstract void k(boolean z16, xd2.p pVar);

    public abstract void l(tb2.e eVar);

    public void m() {
    }

    public void n(String str, byte[] bArr) {
    }

    public final void setCurrentSelect(boolean z16) {
        this.f110040e = z16;
    }

    public final void setInitIndex(int i16) {
        this.f110041f = i16;
    }

    public final void setPanelOpen(boolean z16) {
        this.f110042g = z16;
    }
}
