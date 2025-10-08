package j20;

import android.view.Surface;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import tw2.p0;

/* loaded from: classes8.dex */
public final class m implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f276159a;

    public m(com.tencent.mm.ipcinvoker.r rVar) {
        this.f276159a = rVar;
    }

    @Override // tw2.p0
    public final void a(Surface surface) {
        com.tencent.mm.ipcinvoker.r rVar = this.f276159a;
        if (rVar != null) {
            rVar.a(new GameLiveCommonService$IPCLiveControlData(l.f276139d, null, 0, surface, 6, null));
        }
    }
}
