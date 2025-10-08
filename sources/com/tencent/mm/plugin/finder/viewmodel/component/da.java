package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.app.AppCompatActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class da extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f126082a;

    /* renamed from: b, reason: collision with root package name */
    public long f126083b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f126084c;

    /* renamed from: d, reason: collision with root package name */
    public long f126085d;

    /* renamed from: e, reason: collision with root package name */
    public long f126086e;

    public da() {
        super(Looper.getMainLooper());
        this.f126082a = true;
        this.f126083b = -1L;
        this.f126085d = -1L;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (!this.f126082a) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DescPanelUIC", "skip carousel timer event when disable", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescPanelUIC", "handlerMessage for timer after ", null);
        if (msg.what == 1) {
            Object obj = msg.obj;
            WeakReference weakReference = obj instanceof WeakReference ? (WeakReference) obj : null;
            Object obj2 = weakReference != null ? weakReference.get() : null;
            c75.s0 s0Var = obj2 instanceof c75.s0 ? (c75.s0) obj2 : null;
            if (s0Var == null) {
                return;
            }
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            FinderDescPanelUIC finderDescPanelUIC = (FinderDescPanelUIC) zVar.a((AppCompatActivity) context).e(FinderDescPanelUIC.class);
            if (finderDescPanelUIC != null) {
                finderDescPanelUIC.P3(s0Var);
            }
        }
    }
}
