package com.tencent.mm.ipcinvoker;

import android.os.Parcelable;

/* loaded from: classes6.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f64326d;

    /* renamed from: e */
    public final /* synthetic */ Parcelable f64327e;

    /* renamed from: f */
    public final /* synthetic */ ue0.f f64328f;

    /* renamed from: g */
    public final /* synthetic */ String f64329g;

    public a(b bVar, j jVar, Parcelable parcelable, ue0.f fVar, String str) {
        this.f64326d = jVar;
        this.f64327e = parcelable;
        this.f64328f = fVar;
        this.f64329g = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f64326d.invoke(this.f64327e, new c(this.f64328f));
        } catch (NullPointerException e16) {
            af0.c.a("IPC.BaseIPCService", "invoke task, clazz=%s, npe=%s", this.f64329g, e16);
        }
    }
}
