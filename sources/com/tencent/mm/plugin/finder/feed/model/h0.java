package com.tencent.mm.plugin.finder.feed.model;

import androidx.appcompat.app.AppCompatActivity;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f102039d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f102040e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f102041f;

    public h0(LinkedList linkedList, m0 m0Var, long j16) {
        this.f102039d = linkedList;
        this.f102040e = m0Var;
        this.f102041f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList linkedList = this.f102039d;
        if (!linkedList.isEmpty()) {
            AppCompatActivity activity = this.f102040e.f102289g;
            kotlin.jvm.internal.o.g(activity, "activity");
            com.tencent.mm.plugin.finder.viewmodel.component.ca caVar = (com.tencent.mm.plugin.finder.viewmodel.component.ca) d05.z.f207384a.a(activity).e(com.tencent.mm.plugin.finder.viewmodel.component.ca.class);
            if (caVar != null) {
                caVar.U3("Finder.DrawerPresenter", this.f102041f, linkedList);
            }
        }
    }
}
