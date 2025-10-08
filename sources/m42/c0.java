package m42;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.y2;
import java.util.List;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.c9;
import pp2.w6;
import pp2.z8;
import wq4.kr2;

/* loaded from: classes9.dex */
public class c0 implements w6 {

    /* renamed from: a */
    public final g1 f302234a;

    /* renamed from: b */
    public final q3 f302235b;

    /* renamed from: c */
    public final z8 f302236c;

    /* renamed from: d */
    public final String f302237d;

    /* renamed from: e */
    public final String f302238e;

    /* renamed from: f */
    public final List f302239f;

    /* renamed from: g */
    public final oh5.g f302240g;

    /* renamed from: h */
    public final String f302241h;

    /* renamed from: i */
    public final x1 f302242i;

    /* renamed from: j */
    public final x1 f302243j;

    /* renamed from: k */
    public final x1 f302244k;

    /* renamed from: l */
    public final oh5.g f302245l;

    /* renamed from: m */
    public final oh5.g f302246m;

    /* renamed from: n */
    public final oh5.g f302247n;

    /* renamed from: o */
    public final y2 f302248o;

    /* renamed from: p */
    public int f302249p;

    /* renamed from: q */
    public int f302250q;

    /* renamed from: r */
    public int f302251r;

    public c0(g1 manager, q3 handler, z8 redDotManager, String leftEntrancePath, String rightEntrancePath, List findTabPreferenceKey) {
        kotlin.jvm.internal.o.g(manager, "manager");
        kotlin.jvm.internal.o.g(handler, "handler");
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        kotlin.jvm.internal.o.g(leftEntrancePath, "leftEntrancePath");
        kotlin.jvm.internal.o.g(rightEntrancePath, "rightEntrancePath");
        kotlin.jvm.internal.o.g(findTabPreferenceKey, "findTabPreferenceKey");
        this.f302234a = manager;
        this.f302235b = handler;
        this.f302236c = redDotManager;
        this.f302237d = leftEntrancePath;
        this.f302238e = rightEntrancePath;
        this.f302239f = findTabPreferenceKey;
        this.f302240g = oh5.h.a(x.f302421d);
        this.f302241h = "FinderKaraInfoManager.Finder";
        this.f302242i = x1.f302429n;
        this.f302243j = x1.f302428m;
        this.f302244k = x1.f302430o;
        this.f302245l = oh5.h.a(new v(this));
        this.f302246m = oh5.h.a(new w(this));
        this.f302247n = oh5.h.a(new b0(this));
        this.f302248o = y2.USERINFO_FINDER_KARA_FINDER_LAST_EXIT_STRING_SYNC;
        handler.post(new u(this));
    }

    public x1 b() {
        return this.f302242i;
    }

    public final a2 c() {
        return (a2) ((oh5.n) this.f302245l).getValue();
    }

    public x1 d() {
        return this.f302243j;
    }

    public final a2 e() {
        return (a2) ((oh5.n) this.f302246m).getValue();
    }

    public final float f(int i16, int i17) {
        Integer numValueOf = Integer.valueOf(i16);
        if (!(numValueOf.intValue() > 0)) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return 0.0f;
        }
        numValueOf.intValue();
        return i17 - i16;
    }

    public y2 g() {
        return this.f302248o;
    }

    public ra h() {
        if (this.f302237d.length() == 0) {
            return null;
        }
        return c9.r(this.f302236c, this.f302237d, null, false, false, 2, null);
    }

    public x1 i() {
        return this.f302244k;
    }

    public final a2 j() {
        return (a2) ((oh5.n) this.f302247n).getValue();
    }

    public JSONObject k() throws JSONException {
        kr2 kr2VarP0;
        JSONObject jSONObject = new JSONObject();
        if (n()) {
            int iE = kc.e();
            jSONObject.put("is_open", 1);
            jSONObject.put("location_index", this.f302234a.f().b(this.f302239f));
            int i16 = this.f302249p;
            if (i16 > 0) {
                jSONObject.put("exit_interval", iE - i16);
            }
            int i17 = this.f302250q;
            if (i17 > 0) {
                jSONObject.put("consume_reddot_interval", iE - i17);
            }
            int i18 = this.f302251r;
            if (i18 > 0) {
                jSONObject.put("exopse_reddot_interval", iE - i18);
            }
            List listB = c().b(iE);
            int i19 = 0;
            jSONObject.put("click_with_reddot_count", l1.f(listB, (char) 0, 1, null));
            jSONObject.put("click_without_reddot_count", e().d());
            List listB2 = j().b(iE);
            jSONObject.put("reddot_expose_count", l1.f(listB2, (char) 0, 1, null));
            jSONObject.put("reddot_ctr_value", l1.f(l1.a(listB, listB2), (char) 0, 1, null));
            JSONObject jSONObject2 = new JSONObject();
            ra raVarA = w6.a(this, false, false, 3, null);
            kr2 kr2VarP02 = raVarA != null ? raVarA.P0(this.f302238e) : null;
            jSONObject2.put("has", raVarA != null ? 1 : 0);
            jSONObject2.put("type", raVarA != null ? raVarA.field_ctrType : 0);
            jSONObject2.put("showtype", kr2VarP02 != null ? Integer.valueOf(kr2VarP02.f403372d) : null);
            jSONObject2.put("receive_time", raVarA != null ? Long.valueOf(raVarA.field_time) : null);
            jSONObject2.put("is_ignore", (kr2VarP02 == null || kr2VarP02.f403384s != 1) ? 0 : 1);
            ra raVarH = h();
            if (raVarH != null && (kr2VarP0 = raVarH.P0(this.f302237d)) != null) {
                i19 = kr2VarP0.f403373e;
            }
            jSONObject2.put("count", i19);
            jSONObject.put("reddot_info", jSONObject2);
        }
        return jSONObject;
    }

    public ra l(boolean z16, boolean z17) {
        ra raVarR = c9.r(this.f302236c, this.f302238e, null, z16, z17, 2, null);
        if (((Boolean) ((oh5.n) this.f302240g).getValue()).booleanValue()) {
            m2.j(m(), "getRightRedDot " + this.f302238e + '=' + raVarR + ", checkFreqCtrl=" + z16 + ", checkExposeLimit=" + z17, null);
        }
        return raVarR;
    }

    public String m() {
        return this.f302241h;
    }

    public boolean n() {
        return ((dz0.w6) bv4.n0.c(dz0.w6.class)).cf();
    }
}
