package po3;

import com.tencent.mm.sdk.platformtools.m2;
import i40.d0;
import i40.f0;

/* loaded from: classes7.dex */
public class i implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f329272a;

    public i(d0 d0Var) {
        this.f329272a = d0Var;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("FTSFeatureDataItemClickHandler", "openLiteApp fail %s.", this.f329272a.f266620a);
    }

    @Override // i40.f0
    public void success() {
        m2.j("FTSFeatureDataItemClickHandler", "openLiteApp success %s.", this.f329272a.f266620a);
    }
}
