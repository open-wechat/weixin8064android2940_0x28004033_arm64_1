package com.tencent.mm.plugin.webview.model;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.vc;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import wq4.rl4;
import wq4.sl4;
import wq4.vi5;
import wq4.vl4;

/* loaded from: classes6.dex */
public final class a3 {

    /* renamed from: a */
    public final WeakReference f172728a;

    /* renamed from: b */
    public final String f172729b;

    /* renamed from: c */
    public LinkedList f172730c;

    /* renamed from: d */
    public int f172731d;

    /* renamed from: e */
    public Bundle f172732e;

    /* renamed from: f */
    public u2 f172733f;

    /* renamed from: g */
    public wd1.c0 f172734g;

    /* renamed from: h */
    public final ArrayList f172735h;

    /* renamed from: i */
    public int f172736i;

    /* renamed from: j */
    public final /* synthetic */ b3 f172737j;

    public a3(b3 b3Var, WeakReference context, WeakReference weakReference, String str) {
        Window window;
        Dialog dialog;
        kotlin.jvm.internal.o.g(context, "context");
        this.f172737j = b3Var;
        this.f172728a = context;
        this.f172729b = str;
        this.f172730c = new LinkedList();
        Object obj = context.get();
        kotlin.jvm.internal.o.d(obj);
        this.f172734g = new wd1.c0((Context) obj, null);
        this.f172735h = new ArrayList();
        if (weakReference == null || (dialog = (Dialog) weakReference.get()) == null || (window = dialog.getWindow()) == null) {
            Object obj2 = context.get();
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type android.app.Activity");
            window = ((Activity) obj2).getWindow();
        }
        View decorView = window.getDecorView();
        if (decorView != null) {
            ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
            if (viewGroup != null) {
                viewGroup.addView(this.f172734g);
            }
        }
    }

    public final void a(int i16) {
        String string;
        rl4 rl4Var = new rl4();
        Bundle bundle = this.f172732e;
        String str = "";
        if (bundle != null && (string = bundle.getString("oauth_url", "")) != null) {
            str = string;
        }
        rl4Var.f409156d = str;
        rl4Var.f409157e = i16;
        rl4Var.f409158f.addAll(this.f172735h);
        rl4Var.f409159g = this.f172736i;
        rl4Var.f409160h = this.f172729b;
        Objects.toString(rl4Var.f409158f);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = rl4Var;
        lVar.f66575b = new sl4();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/oauth_authorize_confirm";
        lVar.f66577d = vc.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new x2(this.f172737j, this));
    }

    public final void b() {
        h2 h2Var;
        wd1.c0 c0Var;
        u2 u2Var = this.f172733f;
        if (u2Var != null) {
            if ((u2Var != null ? u2Var.f173066c : null) != null && (c0Var = this.f172734g) != null) {
                c0Var.c(u2Var != null ? u2Var.f173066c : null);
            }
        }
        boolean z16 = x8.L0(this.f172730c) || this.f172731d >= this.f172730c.size();
        WeakReference weakReference = this.f172728a;
        b3 b3Var = this.f172737j;
        if (z16) {
            Bundle bundle = this.f172732e;
            String strD = g2.d(bundle != null ? bundle.getString("oauth_url", "") : null);
            if (!x8.L0(this.f172735h)) {
                ((l20.e) ((m20.e) bv4.n0.c(m20.e.class))).aa((Context) weakReference.get(), com.tencent.mm.model.gdpr.a.OPENSDK, strD, new z2(strD, b3Var, this));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthMultiAccountMgr", "[OauthQueue.sendResult] allowScope empty", null);
            vk4.b bVar = vk4.b.INSTANCE;
            bVar.a(strD == null ? "" : strD, g2.f172853a, 0, 1, 0, 1, 0);
            bVar.b(2, (int) (System.currentTimeMillis() - g2.f172854b), 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthMultiAccountMgr", "[OauthQueue.reject] reject", null);
            a(2);
            WeakReference weakReference2 = b3Var.f172756c;
            if (weakReference2 == null || (h2Var = (h2) weakReference2.get()) == null) {
                return;
            }
            ((com.tencent.mm.plugin.webview.core.n2) h2Var).d();
            return;
        }
        Object obj = weakReference.get();
        kotlin.jvm.internal.o.d(obj);
        wd1.c0 c0Var2 = this.f172734g;
        kotlin.jvm.internal.o.d(c0Var2);
        u2 u2Var2 = new u2(b3Var, (Context) obj, c0Var2);
        u2Var2.f173067d = this;
        Bundle bundle2 = this.f172732e;
        kotlin.jvm.internal.o.d(bundle2);
        Object obj2 = this.f172730c.get(this.f172731d);
        kotlin.jvm.internal.o.f(obj2, "get(...)");
        vi5 vi5Var = (vi5) obj2;
        u2Var2.f173068e = vi5Var;
        wd1.o oVar = u2Var2.f173066c;
        oVar.g(2);
        oVar.setAppBrandName(oVar.getContext().getString(R.string.ghg, bundle2.getString("appname", "")));
        oVar.setRequestDesc(vi5Var.f412558e);
        oVar.setApplyWording("");
        if (!x8.K0(vi5Var.f412562i)) {
            oVar.setSimpleDetailDesc(vi5Var.f412562i);
        }
        oVar.setNegativeButtonText(oVar.getContext().getResources().getString(R.string.gii));
        oVar.setPositiveButtonText(oVar.getContext().getResources().getString(R.string.gh3));
        oVar.setIconUrl(bundle2.getString("appicon_url", ""));
        Serializable serializable = bundle2.getSerializable("avatar_list");
        kotlin.jvm.internal.o.e(serializable, "null cannot be cast to non-null type java.util.ArrayList<kotlin.ByteArray>");
        ArrayList<byte[]> arrayList = (ArrayList) serializable;
        u2Var2.f173075l.getClass();
        ArrayList arrayList2 = new ArrayList();
        if (!x8.L0(arrayList)) {
            for (byte[] bArr : arrayList) {
                try {
                    vl4 vl4Var = new vl4();
                    vl4Var.parseFrom(bArr);
                    arrayList2.add(vl4Var);
                } catch (IOException unused) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OauthMultiAccountMgr", "bytesListToAvatarList: exception", null);
                    arrayList2.clear();
                }
            }
        }
        int i16 = bundle2.getInt("default_avatar_id");
        u2Var2.f173070g = bundle2.getBoolean("is_ban_modify_avatar");
        String string = bundle2.getString("create_avatar_title", "");
        kotlin.jvm.internal.o.f(string, "getString(...)");
        u2Var2.f173074k = string;
        u2Var2.f173071h = bundle2.getInt("avatar_limit");
        u2Var2.f173072i = 0;
        String strD2 = g2.d(bundle2.getString("oauth_url", ""));
        kotlin.jvm.internal.o.f(strD2, "parseAppId(...)");
        u2Var2.f173073j = strD2;
        boolean zB = kotlin.jvm.internal.o.b(vi5Var.f412557d, "snsapi_userinfo");
        wd1.c0 c0Var3 = u2Var2.f173065b;
        if (zB) {
            u2Var2.f173072i = i16;
            a3 a3Var = u2Var2.f173067d;
            if (a3Var != null) {
                a3Var.f172736i = i16;
            }
            oVar.setItemCheckedListener(new m2(u2Var2));
            if (x8.L0(arrayList2)) {
                u2Var2.f173072i = i16;
                a3 a3Var2 = u2Var2.f173067d;
                if (a3Var2 != null) {
                    a3Var2.f172736i = i16;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthMultiAccountMgr", "[OauthDialog.showDialog] avatarList null", null);
                com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.a3.f181961b, null, s2.f173041d.getClass(), new t2(u2Var2, vi5Var));
            } else {
                ArrayList arrayList3 = u2Var2.f173069f;
                arrayList3.clear();
                String Scope = vi5Var.f412557d;
                kotlin.jvm.internal.o.f(Scope, "Scope");
                ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    vl4 vl4Var2 = (vl4) it.next();
                    String str = vl4Var2.f412616e;
                    String str2 = vl4Var2.f412618g;
                    boolean z17 = i16 == vl4Var2.f412615d;
                    String avatarurl = vl4Var2.f412617f;
                    kotlin.jvm.internal.o.f(avatarurl, "avatarurl");
                    arrayList4.add(new wd1.h1(0, str, str2, Scope, z17, avatarurl, vl4Var2.f412615d));
                }
                arrayList3.addAll(arrayList4);
                u2Var2.a(vi5Var, oVar, arrayList3, u2Var2.f173070g, u2Var2.f173071h);
                oVar.setOnListItemLongClickListener(new r2(u2Var2, vi5Var));
                c0Var3.b(oVar);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthMultiAccountMgr", "[OauthDialog.showDialog] non snsapi_userinfo", null);
            oVar.setAppBrandName(u2Var2.f173064a.getString(R.string.ghe, bundle2.getString("appname", "")));
            String Scope2 = vi5Var.f412557d;
            kotlin.jvm.internal.o.f(Scope2, "Scope");
            oVar.f390717z = Scope2;
            c0Var3.b(oVar);
        }
        this.f172733f = u2Var2;
        this.f172731d++;
    }
}
