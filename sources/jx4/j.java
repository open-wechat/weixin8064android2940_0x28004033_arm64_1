package jx4;

import android.content.Context;
import as.w;
import bs.c0;
import bv4.n0;
import com.tencent.mm.pluginsdk.model.u3;
import com.tencent.mm.sdk.platformtools.a3;
import ej.m;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.l;
import oh5.n;
import ph5.c1;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a */
    public final String f284610a;

    /* renamed from: b */
    public final m f284611b;

    /* renamed from: c */
    public final String f284612c;

    /* renamed from: d */
    public final List f284613d;

    /* renamed from: e */
    public final boolean f284614e;

    /* renamed from: f */
    public final oh5.g f284615f;

    /* renamed from: g */
    public final oh5.g f284616g;

    public j(String str, m mVar, String str2, List msgList) {
        o.g(msgList, "msgList");
        this.f284610a = str;
        this.f284611b = mVar;
        this.f284612c = str2;
        this.f284613d = msgList;
        c0 c0Var = (c0) n0.c(c0.class);
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        ((w) c0Var).getClass();
        this.f284614e = u3.f179165a.a(context);
        this.f284615f = oh5.h.a(new h(this));
        this.f284616g = oh5.h.a(new i(this));
    }

    public final Map a() {
        return (Map) ((n) this.f284615f).getValue();
    }

    public final void b(int i16) {
        HashMap mapH = c1.h(new l("click_button_type", Integer.valueOf(i16)), new l("selected_how_many_msgs_to_forward", Integer.valueOf(this.f284613d.size())), new l("selected_msg_list", (String) ((n) this.f284616g).getValue()));
        mapH.putAll(a());
        ((kq1.a) ((v) n0.c(v.class))).yc("multi_select_actionsheet", "view_clk", mapH, 35480);
    }

    public final void c(boolean z16) {
        HashMap mapH = c1.h(new l("popup_action_type", Integer.valueOf(z16 ? 1 : 0)), new l("selected_how_many_msgs_to_forward", Integer.valueOf(this.f284613d.size())), new l("selected_msg_list", (String) ((n) this.f284616g).getValue()));
        mapH.putAll(a());
        ((kq1.a) ((v) n0.c(v.class))).yc("app_jump_yuanbao_popup", "view_clk", mapH, 35480);
    }
}
