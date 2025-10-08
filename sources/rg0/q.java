package rg0;

import com.tencent.mm.autogen.events.NetworkDiagnoseResultEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.yk;

/* loaded from: classes10.dex */
public class q extends com.tencent.mm.network.d0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f345570d;

    public q(y yVar) {
        this.f345570d = yVar;
    }

    @Override // com.tencent.mm.network.e0
    public void networkAnalysisCallBack(int i16, int i17, boolean z16, String str) {
        m2.j("MMKernel.CoreNetwork", "callback, kv:%s", str);
        this.f345570d.getClass();
        NetworkDiagnoseResultEvent networkDiagnoseResultEvent = new NetworkDiagnoseResultEvent();
        yk ykVar = networkDiagnoseResultEvent.f51873g;
        ykVar.f214653a = i16;
        ykVar.f214654b = i17;
        ykVar.f214655c = z16;
        ykVar.f214656d = str;
        networkDiagnoseResultEvent.e();
    }
}
