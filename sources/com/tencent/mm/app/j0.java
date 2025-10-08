package com.tencent.mm.app;

/* loaded from: classes6.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f50869d;

    public j0(l0 l0Var) {
        this.f50869d = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CrashDoubleUploader", "post CrashDoubleUpload once", null);
        this.f50869d.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
    }
}
