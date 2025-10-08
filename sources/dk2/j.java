package dk2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import h62.y;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import org.json.JSONObject;
import wq4.jp1;
import wq4.u52;
import yc2.p0;
import yc2.q3;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class j extends zd2.e {
    public int A;
    public float B;
    public boolean C;
    public boolean D;
    public q2 E;
    public final oh5.g F;
    public long G;

    /* renamed from: f */
    public boolean f212120f;

    /* renamed from: g */
    public long f212121g;

    /* renamed from: h */
    public final LiveMutableData f212122h;

    /* renamed from: i */
    public int f212123i;

    /* renamed from: m */
    public int f212124m;

    /* renamed from: n */
    public vh0.m f212125n;

    /* renamed from: o */
    public vh0.k f212126o;

    /* renamed from: p */
    public boolean f212127p;

    /* renamed from: q */
    public int f212128q;

    /* renamed from: r */
    public int f212129r;

    /* renamed from: s */
    public boolean f212130s;

    /* renamed from: t */
    public int f212131t;

    /* renamed from: u */
    public int f212132u;

    /* renamed from: v */
    public boolean f212133v;

    /* renamed from: w */
    public boolean f212134w;

    /* renamed from: x */
    public boolean f212135x;

    /* renamed from: y */
    public String f212136y;

    /* renamed from: z */
    public String f212137z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f212122h = new LiveMutableData();
        this.f212125n = vh0.m.f381719d;
        new jp1();
        this.f212126o = vh0.k.f381712d;
        this.f212132u = -1;
        this.f212136y = "";
        this.f212137z = "";
        this.B = 1.0f;
        this.F = oh5.h.a(i.f212119d);
    }

    public static int I3(j jVar, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i16 = 1;
        }
        jVar.getClass();
        l62.c cVar = l62.c.f296145a;
        u52 u52Var = (u52) jVar.C3().getCustom(27);
        if (((Boolean) ((oh5.n) l62.c.f296146b).getValue()).booleanValue()) {
            return 180;
        }
        return qd2.a.f335566a.j(u52Var, i16);
    }

    public final String A3() {
        FinderObject finderObject = ((v0) business(v0.class)).f444180m;
        String username = finderObject != null ? finderObject.getUsername() : null;
        return username == null ? "" : username;
    }

    public final long B3() {
        return C3().getLong(0);
    }

    public final jp1 C3() {
        return ((x0) business(x0.class)).f444317q;
    }

    public final long D3() {
        FinderObject finderObject = ((v0) business(v0.class)).f444180m;
        if (finderObject != null) {
            return finderObject.getId();
        }
        return 0L;
    }

    public final g E3() {
        return (g) ((oh5.n) this.F).getValue();
    }

    public final int F3() {
        int i16 = this.f212129r;
        return i16 > 0 ? i16 : this.f212131t;
    }

    public final boolean G3() {
        if (A3().length() > 0) {
            String strA3 = A3();
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (kotlin.jvm.internal.o.b(strA3, np2.c.e(context))) {
                return true;
            }
        }
        return false;
    }

    public final void J3(int i16) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (i16 == 1) {
            this.G = System.currentTimeMillis();
            bv4.m mVarC = n0.c(p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            p0.Ma((p0) mVarC, q3.D1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
            return;
        }
        if (i16 != 2 || this.G == 0) {
            return;
        }
        jSONObject.put("pad_duration", System.currentTimeMillis() - this.G);
        this.G = 0L;
        bv4.m mVarC2 = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        p0.Ma((p0) mVarC2, q3.D1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void K3(int i16) {
        if (i16 != this.f212132u) {
            m2.j("MMFinder.LiveReplaySlice", "cacheReplayStatus from " + this.f212132u + " to " + i16, null);
        }
        this.f212132u = i16;
    }

    public final void L3(boolean z16) {
        m2.j("MMFinder.LiveReplaySlice", "manualClose:" + z16, null);
        this.f212133v = z16;
    }

    public final void M3(boolean z16) {
        m2.j("MMFinder.LiveReplaySlice", "manualMinimum:" + z16, null);
        this.f212134w = z16;
    }

    public final void N3(int i16) {
        m2.j("MMFinder.LiveReplaySlice", "play offset:" + i16, null);
        y yVar = (y) business(y.class);
        String strValueOf = String.valueOf(i16);
        kotlin.jvm.internal.o.g(strValueOf, "<set-?>");
        yVar.f259321g = strValueOf;
        this.f212128q = i16;
    }

    public final void O3(int i16, Boolean bool) {
        if (bool != null) {
            this.f212130s = bool.booleanValue();
        }
        if (i16 != this.f212131t) {
            m2.j("MMFinder.LiveReplaySlice", "setOrigDura from:" + this.f212131t + " to " + i16 + ",fromServer:" + bool, null);
        }
        if (i16 != this.f212131t) {
            m2.j("MMFinder.LiveReplaySlice", "orgi_duration:" + i16, null);
        }
        this.f212131t = i16;
    }

    public final void P3(boolean z16) {
        m2.j("MMFinder.LiveReplaySlice", "playTransition:" + this.f212120f + " -> " + z16 + '!', null);
        this.f212120f = z16;
    }

    public final void Q3(int i16) {
        if (i16 != this.f212123i) {
            m2.j("MMFinder.LiveReplaySlice", "replayStartOffset from:" + this.f212123i + " to " + i16, null);
            this.f212123i = i16;
        }
    }

    public final void R3(int i16) {
        if (i16 != this.f212124m) {
            m2.j("MMFinder.LiveReplaySlice", "replayStatus from:" + this.f212124m + " to " + i16, null);
            this.f212124m = i16;
        }
    }

    public final void S3(vh0.m value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (value != this.f212125n) {
            m2.j("MMFinder.LiveReplaySlice", "uiStatus from:" + this.f212125n + " to " + value, null);
            this.f212125n = value;
        }
    }

    public final void T3(vh0.k value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (this.f212126o == value) {
            m2.j("MMFinder.LiveReplaySlice", "set liveMode:" + this.f212126o + '!', null);
        }
        this.f212126o = value;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        m2.j("MMFinder.LiveReplaySlice", "onCleared", null);
        N3(0);
        if (this.f212129r != 0) {
            m2.j("MMFinder.LiveReplaySlice", "play total:0", null);
        }
        this.f212129r = 0;
        this.f212130s = false;
        if (this.f212131t != 0) {
            m2.j("MMFinder.LiveReplaySlice", "orgi_duration:0", null);
        }
        this.f212131t = 0;
        this.f212121g = 0L;
        Q3(0);
        L3(false);
        M3(false);
        T3(vh0.k.f381712d);
        q2 q2Var = this.E;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.C = false;
        this.D = false;
        P3(false);
        this.f212135x = false;
        this.B = 1.0f;
    }
}
