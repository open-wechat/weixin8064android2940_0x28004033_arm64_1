package dt;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class e implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i40.d0 f215854a;

    public e(i40.d0 d0Var) {
        this.f215854a = d0Var;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("MicroMsg.RecordDetailAskShareItemConvert", "openLiteApp fail %s.", this.f215854a.f266620a);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.RecordDetailAskShareItemConvert", "openLiteApp success %s.", this.f215854a.f266620a);
    }
}
