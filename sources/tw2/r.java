package tw2;

import android.view.Surface;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;

/* loaded from: classes8.dex */
public final class r implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f367515d;

    public r(p0 p0Var) {
        this.f367515d = p0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        GameLiveCommonService$IPCLiveControlData gameLiveCommonService$IPCLiveControlData = (GameLiveCommonService$IPCLiveControlData) obj;
        this.f367515d.a((Surface) (gameLiveCommonService$IPCLiveControlData != null ? gameLiveCommonService$IPCLiveControlData.f63188g : null));
    }
}
