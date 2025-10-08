package p03;

import com.tencent.mm.sdk.platformtools.m2;
import i40.f0;

/* loaded from: classes.dex */
public final class a implements f0 {
    @Override // i40.f0
    public void fail() {
        m2.j("MicroMsg.LiteAppStatusProvider", "fail", null);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.LiteAppStatusProvider", oa.b.SUCCESS, null);
    }
}
