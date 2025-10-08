package dj;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public final class v implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f211878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f211879e;

    public v(String str, e0 e0Var) {
        this.f211878d = str;
        this.f211879e = e0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        m2.j("MagicAdCommonFeatureService", "reportAd, success, aid: " + this.f211878d + ", reportType: " + this.f211879e, null);
    }
}
