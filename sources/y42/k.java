package y42;

import android.content.Context;
import android.os.SystemClock;
import android.util.Base64;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.assist.j8;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.TouchableLayout;
import org.json.JSONObject;
import r90.q3;
import t42.g6;
import t42.j7;
import t42.y6;
import t42.z7;
import wq4.mi0;
import wq4.w4;
import wq4.xo5;
import wq4.zv;

/* loaded from: classes2.dex */
public abstract class k implements u2 {

    /* renamed from: a */
    public c75.s0 f429586a;

    /* renamed from: b */
    public l0 f429587b;

    /* renamed from: c */
    public int f429588c = -1;

    /* renamed from: d */
    public final oh5.g f429589d = oh5.h.a(new i(this));

    /* renamed from: e */
    public final oh5.g f429590e = oh5.h.a(j.f429580d);

    /* renamed from: f */
    public final oh5.g f429591f = oh5.h.a(g.f429535d);

    /* renamed from: g */
    public boolean f429592g;

    @Override // y42.u2
    public void a(c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // y42.u2
    public void b(l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        com.tencent.mm.sdk.platformtools.m2.j("BaseJumperEventHandler", "onDataUpdate", null);
        this.f429587b = infoEx;
    }

    @Override // y42.u2
    public void c(c75.s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
    }

    @Override // y42.u2
    public void d(c75.s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        s(holder, jumpView, infoEx);
        r(holder, jumpView, infoEx);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00fa  */
    @Override // y42.u2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(boolean r21, c75.s0 r22, android.view.View r23, y42.l0 r24) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.k.e(boolean, c75.s0, android.view.View, y42.l0):void");
    }

    @Override // y42.u2
    public void f(c75.s0 holder, View jumpView, l0 infoEx, g42.f event) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(event, "event");
    }

    @Override // y42.u2
    public void g(c75.s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        if (infoEx.f429607a.getIs_native_ad_component()) {
            BaseFinderFeed baseFinderFeed = infoEx.f429616f;
            if (baseFinderFeed == null) {
                com.tencent.mm.sdk.platformtools.m2.j("BaseJumperEventHandler", "onJumpViewUnFocus: feedId is null, update native ad extra Info failed", null);
                return;
            }
            long itemId = baseFinderFeed.getItemId();
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
            if (j7Var != null) {
                j7Var.Y3(itemId, 0L);
            }
        }
    }

    @Override // y42.u2
    public void h(String activityName, l0 infoEx, View jumpView) {
        kotlin.jvm.internal.o.g(activityName, "activityName");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
    }

    @Override // y42.u2
    public void i(c75.s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        if (infoEx.f429607a.getIs_native_ad_component()) {
            BaseFinderFeed baseFinderFeed = infoEx.f429616f;
            if (baseFinderFeed == null) {
                com.tencent.mm.sdk.platformtools.m2.j("BaseJumperEventHandler", "onJumpViewFocus: feedId is null, update native ad extra Info failed", null);
                return;
            }
            long itemId = baseFinderFeed.getItemId();
            z7 z7Var = infoEx.f429606J;
            boolean z16 = (z7Var == null || z7Var.f361404a) ? false : true;
            Context context = holder.f20431e;
            if (z16) {
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
                if (j7Var != null) {
                    xo5 xo5VarN = n(jumpView, infoEx);
                    g6 g6Var = (g6) j7Var.f360782s.c(Long.valueOf(itemId), y6.f361388d);
                    if (g6Var != null) {
                        g6Var.f360942b = xo5VarN;
                    }
                }
            }
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j7 j7Var2 = (j7) zVar2.a((AppCompatActivity) context).e(j7.class);
            if (j7Var2 != null) {
                j7Var2.Y3(itemId, SystemClock.uptimeMillis());
            }
        }
    }

    @Override // y42.u2
    public void j(View jumpView, l0 infoEx) {
        Long lValueOf;
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        if (infoEx.f429607a.getIs_native_ad_component()) {
            c75.s0 s0Var = this.f429586a;
            BaseFinderFeed baseFinderFeed = infoEx.f429616f;
            Long lValueOf2 = baseFinderFeed != null ? Long.valueOf(baseFinderFeed.getItemId()) : null;
            if (s0Var == null || lValueOf2 == null) {
                lValueOf = null;
            } else {
                long jLongValue = lValueOf2.longValue();
                Context context = s0Var.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
                if (j7Var != null) {
                    j7Var.Y3(jLongValue, 0L);
                }
                lValueOf = Long.valueOf(jLongValue);
            }
            if (lValueOf == null) {
                com.tencent.mm.sdk.platformtools.m2.j("BaseJumperEventHandler", "onPause: feedId or holder is null, update native ad extra Info failed", null);
            }
        }
    }

    @Override // y42.u2
    public void k(c75.s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
    }

    public void l() {
    }

    public void m() {
    }

    public final xo5 n(View view, l0 l0Var) {
        xo5 xo5Var = new xo5();
        xo5Var.set(0, Integer.valueOf(view.getMeasuredWidth()));
        int i16 = 1;
        xo5Var.set(1, Integer.valueOf(view.getMeasuredHeight()));
        w4 w4Var = new w4();
        int i17 = TouchableLayout.f200170d;
        w4Var.set(0, Integer.valueOf(TouchableLayout.f200170d));
        w4Var.set(1, Integer.valueOf(TouchableLayout.f200171e));
        w4Var.set(2, Integer.valueOf(w4Var.getInteger(0)));
        w4Var.set(3, Integer.valueOf(w4Var.getInteger(1)));
        w4Var.set(4, 1);
        w4Var.set(5, 1);
        w4Var.set(6, 0);
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
        w4Var.set(7, Long.valueOf(j7Var != null ? j7Var.f361025y : 0L));
        j8 j8Var = j8.f96799a;
        w4Var.set(8, Integer.valueOf(j8Var.c()));
        w4Var.set(9, Integer.valueOf(j8Var.a()));
        xo5Var.set(2, w4Var);
        mi0 mi0Var = new mi0();
        mi0Var.set(0, ((q90.g) ((q3) bv4.n0.c(q3.class))).q8());
        ((q90.g) ((q3) bv4.n0.c(q3.class))).fa();
        mi0Var.set(1, "");
        mi0Var.set(3, ((q90.g) ((q3) bv4.n0.c(q3.class))).aa());
        xo5Var.set(3, mi0Var);
        zv zvVar = new zv();
        String str = l0Var.f429619i;
        if (kotlin.jvm.internal.o.b(FFmpegMetadataRetriever.METADATA_KEY_COMMENT, str)) {
            i16 = 2;
        } else if (kotlin.jvm.internal.o.b("TWO_FLOW", str)) {
            i16 = 4;
        } else if (kotlin.jvm.internal.o.b("single_comment", str)) {
            i16 = 5;
        }
        zvVar.set(0, Integer.valueOf(i16));
        xo5Var.set(4, zvVar);
        return xo5Var;
    }

    public JSONObject o(l0 infoEx) {
        String report_info;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        FinderJumpInfo info = infoEx.f429607a;
        kotlin.jvm.internal.o.g(info, "info");
        int i16 = 1;
        if (!(info.getBusiness_type() == 8 || info.getRed_packet_type() > 0) || (report_info = info.getReport_info()) == null || x8.K0(report_info)) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(report_info, 0);
        kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
        try {
            JSONObject jSONObject = new JSONObject(new String(bArrDecode, wk5.c.f393260a));
            int iOptInt = jSONObject.optInt("bubble_statu");
            int iOptInt2 = jSONObject.optInt("bubble_connection_type");
            String strOptString = jSONObject.optString("coverid");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("bubble_statu", iOptInt);
            jSONObject2.put("bubble_connection_type", iOptInt2);
            jSONObject2.put("coverid", strOptString);
            if (this.f429588c != 5) {
                i16 = 2;
            }
            jSONObject2.put("bubble_type", i16);
            return jSONObject2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String p() {
        return "feed_jumpicon";
    }

    public int q() {
        return 0;
    }

    public void r(c75.s0 holder, View jumpView, l0 infoEx) {
        xo5 xo5VarJ3;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        boolean is_native_ad_component = infoEx.f429607a.getIs_native_ad_component();
        n nVar = n.f429654a;
        Context context = holder.f20431e;
        if (!is_native_ad_component) {
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            n.b(nVar, context, jumpView, infoEx, q(), p(), null, o(infoEx), null, 160, null);
            return;
        }
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        if (baseFinderFeed != null) {
            long itemId = baseFinderFeed.getItemId();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
            xo5VarJ3 = j7Var != null ? j7Var.J3(itemId) : null;
        } else {
            xo5VarJ3 = null;
        }
        if (xo5VarJ3 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("BaseJumperEventHandler", "get AdExtraInfoByFeedId null onClick", null);
        }
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        n.b(nVar, context, jumpView, infoEx, q(), p(), null, o(infoEx), xo5VarJ3, 32, null);
    }

    public void s(c75.s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        FinderJumpInfo info = infoEx.f429607a;
        kotlin.jvm.internal.o.g(info, "info");
        boolean z16 = info.getBusiness_type() == 8 || info.getRed_packet_type() > 0;
        Context context = holder.f20431e;
        if (z16) {
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            Integer numValueOf = jzVar != null ? Integer.valueOf(jzVar.f126830m) : null;
            infoEx.f429625o = "commentScene=" + numValueOf + "&isFromComment=" + (kotlin.jvm.internal.o.b(infoEx.f429619i, FFmpegMetadataRetriever.METADATA_KEY_COMMENT) ? 1 : 0) + "&finderJumpId=" + info.getJump_id();
            String jump_id = info.getJump_id();
            BaseFinderFeed baseFinderFeed = infoEx.f429616f;
            if (jump_id != null && baseFinderFeed != null) {
                s52.a.f351935a.put(jump_id, baseFinderFeed);
            }
        }
        Object obj = holder.f20435i;
        if (obj instanceof sf2.y0) {
            sf2.y0 y0Var = (sf2.y0) obj;
            if (y0Var.f355659d.f1()) {
                int i16 = infoEx.f429629s == 32 ? 154 : 138;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(fk2.r.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                ((fk2.r) c1VarA).D3(holder, y0Var, false, i16);
                return;
            }
            if (y0Var.f355659d.p1()) {
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                androidx.lifecycle.c1 c1VarA2 = zVar2.a((AppCompatActivity) context).a(fk2.u.class);
                kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
                ((fk2.u) c1VarA2).C3(ah0.v.t(y0Var.f355659d.field_feedId), 3);
            }
        }
    }

    public boolean t() {
        return true;
    }

    public boolean u() {
        FinderJumpInfo finderJumpInfo;
        l0 l0Var = this.f429587b;
        if (l0Var == null || (finderJumpInfo = l0Var.f429607a) == null) {
            return false;
        }
        return finderJumpInfo.getNeed_preload();
    }
}
