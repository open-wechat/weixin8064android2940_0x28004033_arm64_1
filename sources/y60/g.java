package y60;

import bv4.n0;
import com.tencent.mm.pluginsdk.model.d2;
import com.tencent.mm.pluginsdk.ui.otherway.u;
import ej.m;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.l;
import oh5.n;
import ph5.c0;
import ph5.c1;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a */
    public final d2 f430150a;

    /* renamed from: b */
    public final Map f430151b;

    /* renamed from: c */
    public final List f430152c;

    /* renamed from: d */
    public final String f430153d;

    /* renamed from: e */
    public final HashMap f430154e;

    /* renamed from: f */
    public final List f430155f;

    /* renamed from: g */
    public final oh5.g f430156g;

    /* renamed from: h */
    public final oh5.g f430157h;

    /* renamed from: i */
    public final Set f430158i;

    /* renamed from: j */
    public final HashMap f430159j;

    /* renamed from: k */
    public WeakReference f430160k;

    public g(d2 params, Map map, List appList) {
        Boolean boolValueOf;
        Object next;
        m mVar;
        o.g(params, "params");
        o.g(appList, "appList");
        this.f430150a = params;
        this.f430151b = map;
        this.f430152c = appList;
        this.f430153d = "MicroMsg.OpenWayListReporter";
        this.f430154e = j.f430161a.b(params);
        int i16 = 2;
        this.f430155f = c0.i(2, 3, 4, 5);
        this.f430156g = oh5.h.a(new c(this));
        this.f430157h = oh5.h.a(e.f430148d);
        this.f430158i = new LinkedHashSet();
        this.f430159j = new HashMap();
        Iterator it = appList.iterator();
        while (true) {
            boolValueOf = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((u) next).f180583i) {
                    break;
                }
            }
        }
        u uVar = (u) next;
        if (uVar != null && (mVar = uVar.f180586o) != null) {
            boolValueOf = Boolean.valueOf(mVar.f221733i);
        }
        if (!o.b(boolValueOf, Boolean.TRUE)) {
            if (o.b(boolValueOf, Boolean.FALSE)) {
                i16 = 1;
            } else {
                if (boolValueOf != null) {
                    throw new oh5.j();
                }
                i16 = 0;
            }
        }
        this.f430154e.put("yuanbao_user_state", Integer.valueOf(i16));
    }

    public final String a(u uVar, int i16) {
        if (!this.f430155f.contains(Integer.valueOf(uVar.h())) || o.b(uVar.b(), "common_local_app")) {
            return null;
        }
        return uVar.a() + ':' + d(uVar) + ':' + i16;
    }

    public final void b(u uVar) {
        if (uVar != null) {
            boolean z16 = uVar.f180583i;
            HashMap map = this.f430154e;
            if (z16) {
                ((kq1.a) ((v) n0.c(v.class))).yc("yuanbo_ad_component", "view_clk", map, 35480);
                return;
            }
            if (!this.f430155f.contains(Integer.valueOf(uVar.h()))) {
                if (o.b(uVar.b(), "common_local_app")) {
                    ((kq1.a) ((v) n0.c(v.class))).yc("share_sheet_mobile_app_item", "view_clk", map, 35480);
                    return;
                }
                return;
            }
            HashMap map2 = new HashMap();
            map2.putAll(map);
            map2.put("app_name", uVar.a());
            int i16 = (Integer) this.f430159j.get(uVar.b());
            if (i16 == null) {
                i16 = -1;
            }
            o.d(i16);
            map2.put("app_index", i16);
            map2.put("app_type", Integer.valueOf(d(uVar)));
            ((kq1.a) ((v) n0.c(v.class))).yc("share_sheet_other_app_item", "view_clk", map2, 35480);
        }
    }

    public final void c(boolean z16) {
        HashMap mapH = c1.h(new l("has_install_yuanbao", Integer.valueOf(((Number) ((n) this.f430157h).getValue()).intValue())), new l("popup_action_type", Integer.valueOf(z16 ? 1 : 0)));
        mapH.putAll(this.f430154e);
        Map map = this.f430151b;
        if (map != null) {
            mapH.putAll(map);
        }
        ((kq1.a) ((v) n0.c(v.class))).yc("app_jump_yuanbao_popup", "view_clk", mapH, 35480);
    }

    public final int d(u uVar) {
        int iH = uVar.h();
        if (iH == 2) {
            return 1;
        }
        if (iH == 3) {
            return 2;
        }
        if (iH != 4) {
            return iH != 5 ? 0 : 1;
        }
        return 3;
    }
}
