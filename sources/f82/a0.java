package f82;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.rz3;

/* loaded from: classes3.dex */
public final class a0 extends xh0.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d15.v f227201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f227202e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yh0.c f227203f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ rz3 f227204g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j0 f227205h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f227206i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ xh0.g0 f227207m;

    public a0(d15.v vVar, String str, yh0.c cVar, rz3 rz3Var, j0 j0Var, Context context, xh0.g0 g0Var) {
        this.f227201d = vVar;
        this.f227202e = str;
        this.f227203f = cVar;
        this.f227204g = rz3Var;
        this.f227205h = j0Var;
        this.f227206i = context;
        this.f227207m = g0Var;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
    }

    @Override // xh0.a, com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) {
        super.onPlayEvent(i16, bundle);
        if (i16 == -2304) {
            g82.b.f236753a.b(this.f227202e);
            return;
        }
        if (i16 == 2009) {
            Integer numValueOf = Integer.valueOf(bundle != null ? bundle.getInt("EVT_PARAM1") : 0);
            d15.v vVar = this.f227201d;
            vVar.f("key_video_w", numValueOf);
            vVar.f("key_video_h", Integer.valueOf(bundle != null ? bundle.getInt("EVT_PARAM2") : 0));
            return;
        }
        if (i16 != 2103) {
            return;
        }
        m2.j("FinderLiveSurfaceViewService", "onWarningReconnect:", null);
        g82.b bVar = g82.b.f236753a;
        j0 j0Var = this.f227205h;
        Context context = this.f227206i;
        xh0.g0 g0Var = this.f227207m;
        bVar.c("preloadStartLivePlayer.Surface", this.f227203f, this.f227204g, j0Var.ya(context, g0Var != null ? g0Var.f423643d : 0L, g0Var != null ? g0Var.f423642c : 0L));
    }
}
