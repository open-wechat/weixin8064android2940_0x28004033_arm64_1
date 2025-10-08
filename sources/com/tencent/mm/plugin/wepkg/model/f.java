package com.tencent.mm.plugin.wepkg.model;

/* loaded from: classes6.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f178201d;

    /* renamed from: e */
    public final /* synthetic */ int f178202e;

    /* renamed from: f */
    public final /* synthetic */ int f178203f;

    /* renamed from: g */
    public final /* synthetic */ i f178204g;

    public f(i iVar, String str, int i16, int i17) {
        this.f178204g = iVar;
        this.f178201d = str;
        this.f178202e = i16;
        this.f178203f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f178204g.g(this.f178201d, this.f178202e, this.f178203f);
    }
}
