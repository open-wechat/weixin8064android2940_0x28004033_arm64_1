package com.tencent.mm.wallet_core.model;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.kinda.gen.CppUtil;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.ub;
import org.json.JSONObject;
import tq4.lf;
import wq4.bb5;
import wq4.nt3;

/* loaded from: classes10.dex */
public class p0 {

    /* renamed from: a, reason: collision with root package name */
    public int f200605a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f200606b;

    /* renamed from: c, reason: collision with root package name */
    public String f200607c;

    /* renamed from: d, reason: collision with root package name */
    public String f200608d;

    /* renamed from: e, reason: collision with root package name */
    public String f200609e;

    /* renamed from: f, reason: collision with root package name */
    public o0 f200610f;

    /* renamed from: g, reason: collision with root package name */
    public String f200611g;

    /* renamed from: h, reason: collision with root package name */
    public r f200612h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f200613i = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f200614j = true;

    /* renamed from: k, reason: collision with root package name */
    public final IListener f200615k;

    /* renamed from: l, reason: collision with root package name */
    public final IListener f200616l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f200617m;

    public p0() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f200615k = new JumpRemind$1(this, b0Var);
        this.f200616l = new JumpRemind$2(this, b0Var);
        this.f200617m = false;
    }

    public static p0 c(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                ((mq4.p) bv4.n0.c(mq4.p.class)).ensureLibraryLoaded();
                m2.j("MicroMsg.JumpRemind", "feed %s", CppUtil.getFilterLog(jSONObject.toString()));
            } catch (Exception e16) {
                m2.n("MicroMsg.JumpRemind", e16, "error create", new Object[0]);
                return null;
            }
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bindquerynew_resp");
        if (jSONObjectOptJSONObject != null) {
            jSONObject = jSONObjectOptJSONObject;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bindqueryresp");
        if (jSONObjectOptJSONObject2 != null) {
            jSONObject = jSONObjectOptJSONObject2;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("jumpRemind");
        if (jSONObjectOptJSONObject3 == null) {
            jSONObjectOptJSONObject3 = jSONObject.optJSONObject("jump_remind");
        }
        if (jSONObjectOptJSONObject3 == null) {
            jSONObjectOptJSONObject3 = jSONObject.optJSONObject("jump_remind_info");
        }
        if (jSONObjectOptJSONObject3 == null) {
            return null;
        }
        p0 p0Var = new p0();
        p0Var.f200605a = jSONObjectOptJSONObject3.optInt("jump_type");
        p0Var.f200606b = jSONObjectOptJSONObject3.optBoolean("is_pop_up_windows");
        p0Var.f200607c = jSONObjectOptJSONObject3.optString("wording");
        p0Var.f200608d = jSONObjectOptJSONObject3.optString("left_button_wording");
        p0Var.f200609e = jSONObjectOptJSONObject3.optString("right_button_wording");
        p0Var.f200611g = jSONObjectOptJSONObject3.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("url");
        o0 o0Var = new o0();
        p0Var.f200610f = o0Var;
        if (jSONObjectOptJSONObject4 != null) {
            o0Var.f200598a = jSONObjectOptJSONObject4.optInt("type");
            o0 o0Var2 = p0Var.f200610f;
            jSONObjectOptJSONObject4.optString("appid");
            o0Var2.getClass();
            o0 o0Var3 = p0Var.f200610f;
            jSONObjectOptJSONObject4.optString("app_version");
            o0Var3.getClass();
            p0Var.f200610f.f200599b = jSONObjectOptJSONObject4.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
            p0Var.f200610f.f200600c = jSONObjectOptJSONObject4.optString("button_name");
        }
        return p0Var;
    }

    public static p0 d(nt3 nt3Var) {
        if (nt3Var == null) {
            return null;
        }
        p0 p0Var = new p0();
        p0Var.f200606b = nt3Var.f405987e;
        p0Var.f200605a = nt3Var.f405986d;
        p0Var.f200607c = nt3Var.f405988f;
        p0Var.f200608d = nt3Var.f405989g;
        p0Var.f200609e = nt3Var.f405990h;
        p0Var.f200611g = nt3Var.f405992m;
        o0 o0Var = new o0();
        p0Var.f200610f = o0Var;
        bb5 bb5Var = nt3Var.f405991i;
        if (bb5Var != null) {
            o0Var.f200598a = bb5Var.f395436d;
            String str = bb5Var.f395437e;
            o0 o0Var2 = p0Var.f200610f;
            String str2 = nt3Var.f405991i.f395438f;
            o0Var2.getClass();
            o0 o0Var3 = p0Var.f200610f;
            bb5 bb5Var2 = nt3Var.f405991i;
            o0Var3.f200599b = bb5Var2.f395439g;
            o0Var3.f200600c = bb5Var2.f395440h;
        }
        return p0Var;
    }

    public void a() {
        o0 o0Var = this.f200610f;
        if (o0Var == null || x8.K0(o0Var.f200599b)) {
            return;
        }
        if (this.f200610f.f200599b.contains("clientversion")) {
            m2.s("MicroMsg.JumpRemind", "url.path contain clientversion", null);
            return;
        }
        o0 o0Var2 = this.f200610f;
        o0Var2.f200599b = ub.a(o0Var2.f200599b, "clientversion=" + lf.f366626g);
    }

    public boolean b() {
        return this.f200605a == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Context context) {
        boolean z16 = context instanceof s;
        IListener iListener = this.f200616l;
        IListener iListener2 = this.f200615k;
        if (z16) {
            ((s) context).register(new n0(this));
            iListener2.alive();
            iListener.alive();
            this.f200613i = false;
            Intent intent = new Intent();
            intent.putExtra("rawUrl", this.f200610f.f200599b);
            intent.putExtra("showShare", false);
            this.f200612h.onEnter();
            com.tencent.mm.wallet_core.ui.r1.W(context, intent);
            return;
        }
        if (this.f200617m) {
            iListener2.alive();
            iListener.alive();
            this.f200613i = false;
            Intent intent2 = new Intent();
            intent2.putExtra("rawUrl", this.f200610f.f200599b);
            intent2.putExtra("showShare", false);
            this.f200612h.onEnter();
            com.tencent.mm.wallet_core.ui.r1.W(context, intent2);
        }
    }

    public void f() {
        this.f200615k.dead();
        this.f200616l.dead();
    }

    public boolean g(Activity activity, p pVar) {
        i(activity, new k0(this, pVar, activity));
        return true;
    }

    public boolean h(Activity activity, q qVar) {
        tw4.e1.z(activity, this.f200607c, this.f200611g, this.f200609e, this.f200608d, new l0(this, qVar), new m0(this, qVar));
        return true;
    }

    public boolean i(Activity activity, r rVar) {
        this.f200612h = rVar;
        if (this.f200606b) {
            tw4.e1.J(activity, this.f200614j, this.f200607c, this.f200611g, this.f200609e, this.f200608d, new i0(this, activity), new j0(this, activity));
            return true;
        }
        e(activity);
        return true;
    }
}
