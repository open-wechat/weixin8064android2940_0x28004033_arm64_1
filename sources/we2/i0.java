package we2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class i0 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f391345a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f391346b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f391347c;

    public i0(String str, String str2, Object obj) {
        this.f391345a = str;
        this.f391346b = str2;
        this.f391347c = obj;
    }

    @Override // i40.f0
    public void fail() {
        m2.e("MegaVideoManager", "dispatchStore createStore fail!", null);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MegaVideoManager", "dispatchStore createStore success, dispatchStore result:" + ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).lb(this.f391345a, this.f391346b, this.f391347c) + '!', null);
    }
}
