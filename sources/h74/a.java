package h74;

import com.tencent.mm.sdk.platformtools.m2;
import ho4.c0;

/* loaded from: classes12.dex */
public final class a implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f259676d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f259677e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f259678f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f259679g;

    public a(c0 c0Var, b bVar, int i16, byte[] bArr) {
        this.f259676d = c0Var;
        this.f259677e = bVar;
        this.f259678f = i16;
        this.f259679g = bArr;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        m2.j("MicroMsg.AudioModuleImpl", "scene: " + this.f259676d + ", onResume, lose audio focus", null);
        b.g0(this.f259677e, this.f259678f, this.f259679g);
    }

    @Override // ho4.f
    public void onResume() {
    }

    @Override // ho4.f
    public void onStop() {
        m2.j("MicroMsg.AudioModuleImpl", "scene: " + this.f259676d + ", onStop, lose audio focus", null);
        b.g0(this.f259677e, this.f259678f, this.f259679g);
    }
}
