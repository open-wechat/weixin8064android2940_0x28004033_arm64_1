package ji4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class l0 implements i40.f0 {
    @Override // i40.f0
    public void fail() {
        m2.e("FTS.GlobalTeachViewAdapter", "startLiteApp, callback failed", null);
    }

    @Override // i40.f0
    public void success() {
        m2.j("FTS.GlobalTeachViewAdapter", "startLiteApp, callback successfully", null);
    }
}
