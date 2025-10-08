package m31;

import android.view.Surface;
import android.view.SurfaceHolder;
import bv4.n0;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.plugin.gamelive.render.GameLiveAppbrandRenderMgrService$Payload;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import tw2.o0;
import tw2.p0;

/* loaded from: classes13.dex */
public class v implements p0 {

    /* renamed from: a */
    public final /* synthetic */ int f302183a;

    /* renamed from: b */
    public final /* synthetic */ int f302184b;

    /* renamed from: c */
    public final /* synthetic */ SurfaceHolder f302185c;

    /* renamed from: d */
    public final /* synthetic */ o f302186d;

    /* renamed from: e */
    public final /* synthetic */ w f302187e;

    public v(w wVar, int i16, int i17, SurfaceHolder surfaceHolder, o oVar) {
        this.f302187e = wVar;
        this.f302183a = i16;
        this.f302184b = i17;
        this.f302185c = surfaceHolder;
        this.f302186d = oVar;
    }

    @Override // tw2.p0
    public void a(Surface surface) {
        ((tw2.s) ((o0) n0.c(o0.class))).getClass();
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276147o, null, 0, new GameLiveAppbrandRenderMgrService$Payload(this.f302183a, this.f302184b), 6, null), j20.q.class, null);
        m2.j("MicroMsg.GameRecordableSurfaceView.LiveImp", "got surface %s", surface);
        w wVar = this.f302187e;
        wVar.f302189e = surface;
        SurfaceHolder surfaceHolder = this.f302185c;
        p pVar = wVar.f302188d;
        pVar.h(surfaceHolder);
        pVar.b(this.f302186d);
    }
}
