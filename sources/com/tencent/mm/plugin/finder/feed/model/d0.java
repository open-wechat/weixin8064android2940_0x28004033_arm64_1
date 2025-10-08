package com.tencent.mm.plugin.finder.feed.model;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.hd;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f101893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f101894e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f101895f;

    public d0(m0 m0Var, long j16, LinkedList linkedList) {
        this.f101893d = m0Var;
        this.f101894e = j16;
        this.f101895f = linkedList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppCompatActivity activity = this.f101893d.f102289g;
        kotlin.jvm.internal.o.g(activity, "activity");
        hd hdVar = (hd) d05.z.f207384a.a(activity).e(hd.class);
        if (hdVar != null) {
            hdVar.P3(this.f101894e).postValue(this.f101895f);
        }
    }
}
