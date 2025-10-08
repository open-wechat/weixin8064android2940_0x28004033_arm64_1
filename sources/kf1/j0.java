package kf1;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.u7;

/* loaded from: classes9.dex */
public final class j0 implements i40.f0 {

    /* renamed from: a */
    public final /* synthetic */ u0 f289040a;

    public j0(u0 u0Var) {
        this.f289040a = u0Var;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("FlutterBizAudioInteractPlugin", "OpenLiteApp fail", null);
        u7.makeText(this.f289040a.f289082e, R.string.ggb, 0).show();
    }

    @Override // i40.f0
    public void success() {
        m2.j("FlutterBizAudioInteractPlugin", "OpenLiteApp success", null);
    }
}
