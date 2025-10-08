package f74;

import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class g2 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v2 f226696a;

    public g2(v2 v2Var) {
        this.f226696a = v2Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "OpenLiteApp fail", null);
        tw4.u7.makeText(this.f226696a.f227049e, R.string.ggb, 0).show();
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "OpenLiteApp success", null);
    }
}
