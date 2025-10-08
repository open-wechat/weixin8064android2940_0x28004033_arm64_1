package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class s3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u3 f94113d;

    public s3(u3 u3Var) {
        this.f94113d = u3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f94113d.notifyDataSetChanged();
    }
}
