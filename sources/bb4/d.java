package bb4;

import com.tencent.tav.core.AssetParallelExportSession;
import di5.l;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f14081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f14082e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h0 h0Var, f0 f0Var) {
        super(1);
        this.f14081d = h0Var;
        this.f14082e = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).floatValue();
        AssetParallelExportSession assetParallelExportSession = (AssetParallelExportSession) this.f14081d.f292782d;
        if (assetParallelExportSession != null) {
            f0 f0Var = this.f14082e;
            int i16 = f0Var.f292775d;
            int iParallelSize = assetParallelExportSession.parallelSize();
            if (i16 < iParallelSize) {
                i16 = iParallelSize;
            }
            f0Var.f292775d = i16;
        }
        return oh5.f0.f319900a;
    }
}
