package bd2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import java.util.HashSet;
import java.util.LinkedHashMap;
import org.json.JSONObject;
import pp2.k9;
import pp2.qa;
import qb2.nc;
import wk5.i0;
import yc2.h0;
import yc2.q1;
import yc2.r1;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a */
    public final int f14510a;

    /* renamed from: b */
    public long f14511b;

    /* renamed from: c */
    public boolean f14512c;

    /* renamed from: d */
    public int f14513d = -1;

    /* renamed from: e */
    public int f14514e = -1;

    /* renamed from: f */
    public int f14515f = -1;

    /* renamed from: g */
    public int f14516g = 2;

    /* renamed from: h */
    public int f14517h = 2;

    /* renamed from: i */
    public final HashSet f14518i = new HashSet();

    /* renamed from: j */
    public final /* synthetic */ v f14519j;

    public u(v vVar, int i16) {
        this.f14519j = vVar;
        this.f14510a = i16;
    }

    public final String a(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject(i0.r(str, ";", ",", false));
            jSONObject.put(str2, str3);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return i0.r(string, ",", ";", false);
        } catch (Exception e16) {
            m2.j(this.f14519j.f14520d, "report appendChnlExtra error, " + e16.getMessage(), null);
            return str;
        }
    }

    public final oh5.l b() {
        v vVar = this.f14519j;
        Activity context = vVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String str = ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).f126840s;
        boolean z16 = this.f14512c;
        int i16 = this.f14510a;
        String strA = z16 ? a(a(str, "active_id", String.valueOf(i16)), "active_index", String.valueOf(this.f14514e)) : a(a(a(str, "single_stream_type", "active"), "active_id", String.valueOf(i16)), "active_index", String.valueOf(this.f14514e));
        m2.j(vVar.f14520d, vVar.f14525i.hashCode() + "report genJoinLiveChnlExtra " + this.f14512c + ", " + i16 + ", " + this.f14514e + ", " + strA, null);
        return new oh5.l(Boolean.valueOf(this.f14512c), strA);
    }

    public final void c() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("banner_type", "common_recmd");
        int i16 = this.f14510a;
        linkedHashMap.put("active_id", String.valueOf(i16));
        v vVar = this.f14519j;
        linkedHashMap.put("screen_type", vVar.getContext().getResources().getConfiguration().orientation == 2 ? "2" : "1");
        bv4.m mVarC = n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, q1.f434317s1, linkedHashMap, null, null, null, null, false, 124, null);
        m2.j(vVar.f14520d, "report reportBannerClick " + i16, null);
    }

    public final void d(int i16, a aVar, int i17) {
        String string;
        xd2.n nVar;
        xd2.m mVarC;
        LiveConfig liveConfig;
        v vVar = this.f14519j;
        if (aVar == null) {
            m2.j(vVar.f14520d, "report reportSideBarItemExpose feed is null", null);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("banner_type", "common_recmd");
        int i18 = this.f14510a;
        linkedHashMap.put("active_id", String.valueOf(i18));
        linkedHashMap.put("active_index", String.valueOf(i16));
        linkedHashMap.put("card_exp_type", String.valueOf(i17));
        xd2.m mVar = aVar.f14460d;
        linkedHashMap.put("liveId", ah0.v.t(mVar.f422690d.f64540e));
        linkedHashMap.put("feedId", ah0.v.t(mVar.f422690d.f64551s));
        if (vVar.f14523g == null || (nVar = nc.D) == null || (mVarC = nVar.c()) == null || (liveConfig = mVarC.f422690d) == null || (string = Long.valueOf(liveConfig.f64540e).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("liveid_id", string);
        bv4.m mVarC2 = n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        qa.w4((qa) mVarC2, r1.f434453r1, linkedHashMap, null, null, null, null, false, 124, null);
        m2.j(vVar.f14520d, "report reportSideBarItemExpose " + i18 + ", " + i16 + ", " + ah0.v.t(mVar.f422690d.f64540e) + ", " + ah0.v.t(mVar.f422690d.f64551s) + ' ', null);
    }
}
