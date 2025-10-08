package com.tencent.mm.sandbox.updater;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.util.Base64;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CheckTinkerUpdateEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import e73.e;
import java.util.HashMap;
import java.util.LinkedList;
import lv0.b0;
import lv0.v;
import nt0.z9;
import qs4.a;
import r53.i3;
import rs4.i0;
import rs4.o0;
import rs4.s0;
import rs4.t0;
import tq4.lf;
import tq4.wg;
import wq4.fg3;
import wq4.oh5;
import wq4.uf4;
import x90.x;
import yj.l;
import yj.m;
import yy0.j1;
import yy0.o1;

/* loaded from: classes9.dex */
public class Updater extends LinearLayout implements u0, e {

    /* renamed from: o */
    public static final /* synthetic */ int f181840o = 0;

    /* renamed from: d */
    public int f181841d;

    /* renamed from: e */
    public r3 f181842e;

    /* renamed from: f */
    public boolean f181843f;

    /* renamed from: g */
    public boolean f181844g;

    /* renamed from: h */
    public boolean f181845h;

    /* renamed from: i */
    public boolean f181846i;

    /* renamed from: m */
    public u0 f181847m;

    /* renamed from: n */
    public u0 f181848n;

    public Updater(Context context) {
        super(context);
        this.f181842e = null;
        this.f181844g = false;
        this.f181845h = false;
        this.f181846i = false;
    }

    public static void a(Updater updater, Intent intent, s sVar, a aVar) {
        intent.putExtra("intent_short_ips", updater.getShortIps());
        intent.putExtra("intent_client_version", lf.f366626g);
        intent.putExtra("intent_extra_session", sVar.B().p(1));
        intent.putExtra("intent_extra_cookie", sVar.B().n());
        intent.putExtra("intent_extra_ecdhkey", sVar.B().q());
        intent.putExtra("intent_extra_uin", sVar.B().getUin());
        intent.putExtra("intent_update_type", updater.f181841d);
        intent.putExtra("intent_extra_desc", ((fg3) aVar.f339599d.f66621b.f66604a).f399051g);
        o oVar = aVar.f339599d;
        intent.putExtra("intent_extra_md5", ((fg3) oVar.f66621b.f66604a).f399049e);
        intent.putExtra("intent_extra_size", ((fg3) oVar.f66621b.f66604a).f399050f);
        fg3 fg3Var = (fg3) oVar.f66621b.f66604a;
        int size = fg3Var.f399053i.size();
        String[] strArr = new String[size];
        for (int i16 = 0; i16 < size; i16++) {
            strArr[i16] = ((oh5) fg3Var.f399053i.get(i16)).f406577d;
        }
        intent.putExtra("intent_extra_download_url", strArr);
        String str = ((fg3) oVar.f66621b.f66604a).f399054m;
        boolean z16 = x8.f182599a;
        intent.putExtra("intent_extra_patchInfo", str);
        intent.putExtra("intent_extra_updateMode", a0.f181946a);
        intent.putExtra("intent_extra_marketUrl", a0.f181952g);
        String strF = j1.f(((fg3) oVar.f66621b.f66604a).f399058q);
        if (strF == null) {
            strF = "";
        }
        intent.putExtra("intent_extra_extinfo", strF);
    }

    public static void e(int i16) {
        if (rg0.j1.a()) {
            ((b0) ((u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new v(i16));
        }
    }

    private String[] getShortIps() {
        String str = o1.f440457g;
        if (str != null && str.length() > 0) {
            return new String[]{o1.f440457g};
        }
        String string = a3.f181960a.getSharedPreferences("system_config_prefs", 0).getString("builtin_short_ips", "");
        if (string == null || string.length() <= 0) {
            string = "0,112.64.200.240,80|0,180.153.82.27,80|0,117.135.130.177,80";
        }
        LinkedList linkedList = (LinkedList) wg.d(string);
        String[] strArr = new String[linkedList.size()];
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            strArr[i16] = ((wg) linkedList.get(i16)).f366692c;
        }
        return strArr;
    }

    public void b(Intent intent, i0 i0Var) {
        LinkedList linkedList;
        if (i0Var == null) {
            m2.s("MicroMsg.Updater", "tinker sync response is empty.", null);
            return;
        }
        intent.putExtra("intent_short_ips", getShortIps());
        intent.putExtra("intent_client_version", lf.f366626g);
        intent.putExtra("intent_update_type", 3);
        HashMap map = i0Var.f349281b;
        String str = "";
        if (((map == null || map.isEmpty() || !map.containsKey(4)) ? false : true) && map != null && !map.isEmpty() && (linkedList = (LinkedList) map.get(4)) != null && !linkedList.isEmpty()) {
            int size = linkedList.size();
            int i16 = 0;
            while (true) {
                if (i16 >= size) {
                    break;
                }
                uf4 uf4Var = (uf4) linkedList.get(i16);
                if (uf4Var.f411578d.equalsIgnoreCase("default")) {
                    str = new String(Base64.decode(uf4Var.f411579e, 0));
                } else if (uf4Var.f411578d.equalsIgnoreCase(k2.d())) {
                    str = new String(Base64.decode(uf4Var.f411579e, 0));
                    break;
                }
                i16++;
            }
        }
        intent.putExtra("intent_extra_desc", str);
        intent.putExtra("intent_extra_md5", i0Var.f349285f);
        intent.putExtra("intent_extra_size", i0Var.f349287h);
        String str2 = i0Var.f349284e;
        intent.putExtra("intent_extra_download_url", new String[]{str2});
        String strSubstring = str2.substring(0, str2.lastIndexOf(47) + 1);
        String strSubstring2 = str2.substring(str2.lastIndexOf(47) + 1);
        m mVar = new m(strSubstring, Integer.valueOf(i0Var.f349290k).intValue());
        String str3 = i0Var.f349289j;
        ((HashMap) mVar.f437150b).put(str3, new l(str3, i0Var.f349288i, i0Var.f349285f, strSubstring2, i0Var.f349287h));
        intent.putExtra("intent_extra_patchInfo", mVar.b());
        intent.putExtra("intent_extra_updateMode", a0.f181946a);
        intent.putExtra("intent_extra_marketUrl", a0.f181952g);
        intent.putExtra("intent_extra_extinfo", "<extinfo></extinfo>");
        intent.putExtra("intent_extra_tinker_patch", true);
        intent.putExtra("intent_extra_download_mode", 1);
    }

    public void c() {
        rg0.j1.n().f345592b.a(11, this);
        g0.INSTANCE.idkeyStat(405L, 42L, 1L, true);
    }

    public void d() {
        g0.INSTANCE.idkeyStat(405L, 43L, 1L, true);
        rg0.j1.n().f345592b.s(11, this);
    }

    public void f(int i16) {
        m2.j("MicroMsg.Updater", "summerupdate begin update routine, type=" + i16, null);
        this.f181841d = i16;
        this.f181846i = false;
        g0.INSTANCE.idkeyStat(405L, 44L, 1L, true);
        rg0.j1.n().f345592b.g(new a(i16));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        r3 r3Var;
        if (i16 == 0 && i17 == 0) {
            g0.INSTANCE.idkeyStat(405L, 51L, 1L, true);
            m2.j("MicroMsg.Updater", "isShow " + this.f181843f, null);
            if (!this.f181843f && (r3Var = this.f181842e) != null) {
                r3Var.show();
            }
            this.f181844g = true;
            r3 r3Var2 = this.f181842e;
            if (r3Var2 != null) {
                r3Var2.cancel();
            }
            rg0.j1.n().f345592b.g(new z9(new s0(this, (a) n1Var), null));
            d();
            return;
        }
        g0 g0Var = g0.INSTANCE;
        g0Var.idkeyStat(405L, 62L, 1L, true);
        r3 r3Var3 = this.f181842e;
        if (r3Var3 != null) {
            ProgressBar progressBar = r3Var3.f198596e;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            TextView textView = (TextView) this.f181842e.findViewById(R.id.jma);
            if (i16 == 4 && i17 == -18) {
                new CheckTinkerUpdateEvent().e();
                s1 s1Var = rg0.j1.n().f345592b;
                t0 t0Var = new t0(this, textView);
                this.f181848n = t0Var;
                s1Var.a(3899, t0Var);
            } else if (textView != null) {
                g0Var.idkeyStat(405L, 64L, 1L, true);
                textView.setText(R.string.k34);
                ((w90.e) ((x) n0.c(x.class))).Ta(textView, 1);
            }
        }
        o0.g();
        rg0.j1.n().f345592b.s(11, this);
    }

    public Updater(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f181842e = null;
        this.f181844g = false;
        this.f181845h = false;
        this.f181846i = false;
    }
}
