package fg2;

import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import org.json.JSONObject;
import pp2.k4;
import pp2.ma;
import yc2.u1;

/* loaded from: classes9.dex */
public final class t implements ma {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f229165d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f229166e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f229167f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f229168g;

    public t(k4 k4Var, BaseFinderFeed baseFinderFeed, i0 i0Var, int i16) {
        this.f229165d = k4Var;
        this.f229166e = baseFinderFeed;
        this.f229167f = i0Var;
        this.f229168g = i16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
    }

    @Override // pp2.ma
    public void b3(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        k4 k4Var = this.f229165d;
        k4Var.getVideoView().setTag(R.id.f42452k62, Long.valueOf(SystemClock.elapsedRealtime()));
        BaseFinderFeed baseFinderFeed = this.f229166e;
        BaseFinderFeed baseFinderFeed2 = baseFinderFeed instanceof BaseFinderFeed ? baseFinderFeed : null;
        i0 i0Var = this.f229167f;
        int i16 = this.f229168g;
        if (baseFinderFeed2 != null) {
            rg2.h hVar = rg2.h.f345705a;
            long j16 = i16;
            u1 u1Var = u1.f434599v;
            String str3 = i0Var.f229083l;
            JSONObject jSONObject = new JSONObject();
            y00.j0 j0Var = i0Var.E;
            if (j0Var != null) {
                j0Var.a(baseFinderFeed2, jSONObject, i16);
            }
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            hVar.a(baseFinderFeed2, j16, u1Var, str3, string);
        }
        boolean z16 = i0.L;
        m2.j(i0Var.t(), "checkAutoPlayVideo: onFirstFrameRendStartCallback pos=" + i16 + ", feed=" + baseFinderFeed + " view=" + k4Var, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }
}
