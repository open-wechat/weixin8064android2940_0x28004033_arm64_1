package vz2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class d implements h {

    /* renamed from: a */
    public final /* synthetic */ String f387494a;

    /* renamed from: b */
    public final /* synthetic */ long f387495b;

    /* renamed from: c */
    public final /* synthetic */ int f387496c;

    /* renamed from: d */
    public final /* synthetic */ i f387497d;

    public d(i iVar, String str, long j16, int i16) {
        this.f387497d = iVar;
        this.f387494a = str;
        this.f387495b = j16;
        this.f387496c = i16;
    }

    @Override // vz2.h
    public void a() {
        m2.s("LiteApp.LiteAppGetA8Key", "preAuth failed %s", this.f387494a);
    }

    @Override // vz2.h
    public void b(g gVar) {
        m2.j("LiteApp.LiteAppGetA8Key", "preAuth success %s", this.f387494a);
        this.f387497d.c(new c(this, gVar));
    }
}
