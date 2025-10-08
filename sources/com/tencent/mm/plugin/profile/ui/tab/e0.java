package com.tencent.mm.plugin.profile.ui.tab;

/* loaded from: classes7.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f145208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f145209e;

    public e0(v vVar, String str) {
        this.f145209e = vVar;
        this.f145208d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f145209e.f145371g.setMMTitle(this.f145208d);
    }
}
