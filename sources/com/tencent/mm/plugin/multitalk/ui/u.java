package com.tencent.mm.plugin.multitalk.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MultiTalkStatusEvent;
import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import com.tencent.mm.plugin.multitalk.ilinkservice.n1;
import com.tencent.mm.plugin.multitalk.ilinkservice.u4;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.model.o2;
import com.tencent.mm.plugin.multitalk.model.u0;
import com.tencent.mm.plugin.multitalk.model.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import k83.e4;
import nd4.p0;
import nh.q0;
import nt0.w1;
import rg0.j1;
import tw4.e1;

/* loaded from: classes13.dex */
public class u implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MultiTalkSelectContactUI f141495d;

    public u(MultiTalkSelectContactUI multiTalkSelectContactUI) {
        this.f141495d = multiTalkSelectContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        if (w4.s(a3.f181960a)) {
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(this.f141495d.G);
            linkedList.add(w1.s());
            String strC1 = x8.c1(linkedList, ",");
            MultiTalkSelectContactUI multiTalkSelectContactUI = this.f141495d;
            if (multiTalkSelectContactUI.I) {
                int size = multiTalkSelectContactUI.G.size();
                MultiTalkSelectContactUI multiTalkSelectContactUI2 = this.f141495d;
                u0.f(size, multiTalkSelectContactUI2.M, 1, "", multiTalkSelectContactUI2.f141441J.f287567p);
                v0 v0VarSa = e3.sa();
                final MultiTalkSelectContactUI multiTalkSelectContactUI3 = this.f141495d;
                String str = multiTalkSelectContactUI3.D;
                Object[] objArr = new Object[5];
                objArr[0] = Boolean.valueOf(v0VarSa.f141352e);
                objArr[1] = Boolean.valueOf(v0VarSa.f141353f);
                objArr[2] = Boolean.valueOf(v0VarSa.f141356i);
                objArr[3] = v0VarSa.f141368s.toString();
                objArr[4] = Boolean.valueOf(v0VarSa.f141370t == null);
                m2.j("MicroMsg.MT.MultiTalkManager", "createMultiTalk All Var Value:\n isMute: %b isHandsFree: %b isCameraFace: %b multiTalkStatus: %s groupIsNull: %b", objArr);
                g0.INSTANCE.idkeyStat(220L, 0L, 1L, false);
                if (p5.fa()) {
                    e1.i(multiTalkSelectContactUI3, R.string.g14, R.string.yv);
                } else if (p0.d()) {
                    e1.i(multiTalkSelectContactUI3, R.string.g19, R.string.yv);
                } else if (p0.f()) {
                    e1.i(multiTalkSelectContactUI3, R.string.g18, R.string.yv);
                } else if (wv0.i.a()) {
                    e1.i(multiTalkSelectContactUI3, R.string.g13, R.string.yv);
                } else if (p0.e()) {
                    e1.i(multiTalkSelectContactUI3, R.string.g17, R.string.yv);
                } else if (v0VarSa.x()) {
                    wv0.i.b(multiTalkSelectContactUI3, R.string.h1r, null);
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis() - v0VarSa.A;
                    if (!v0VarSa.f141381z || jCurrentTimeMillis >= v0VarSa.B) {
                        v0VarSa.f141381z = false;
                        i4 i4Var = i4.INSTANCE;
                        i4Var.Z = new u4() { // from class: com.tencent.mm.plugin.multitalk.model.v0$$a
                            @Override // com.tencent.mm.plugin.multitalk.ilinkservice.u4
                            public final void a(int i16, String str2) {
                                Activity activity = multiTalkSelectContactUI3;
                                if (i16 != 92006 || str2 == null) {
                                    e3.sa().N(activity);
                                    return;
                                }
                                v0 v0VarSa2 = e3.sa();
                                v0VarSa2.getClass();
                                Intent intent = new Intent();
                                intent.putExtra("rawUrl", str2);
                                intent.putExtra("showShare", false);
                                intent.putExtra("show_bottom", false);
                                intent.putExtra("needRedirect", false);
                                intent.putExtra("neverGetA8Key", true);
                                intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
                                intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
                                oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
                                i4.INSTANCE.Z = null;
                                if (activity != null) {
                                    activity.finish();
                                    v0VarSa2.K();
                                }
                                v0VarSa2.f(false, false);
                            }
                        };
                        x8.P1(strC1.split(","));
                        e4 e4Var = v0VarSa.f141368s;
                        if (e4Var != e4.Init) {
                            m2.j("MicroMsg.MT.MultiTalkManager", "already in multitalk! cannot start again, status:%s", e4Var.toString());
                            i4Var.Z = null;
                        } else {
                            v0VarSa.D(e4.Creating);
                            ArrayList arrayListP1 = x8.P1(strC1.split(","));
                            synchronized (v0VarSa.T) {
                                ArrayList arrayList = new ArrayList();
                                Iterator it = arrayListP1.iterator();
                                while (it.hasNext()) {
                                    String str2 = (String) it.next();
                                    com.tencent.mm.plugin.multitalk.ilinkservice.w wVar = new com.tencent.mm.plugin.multitalk.ilinkservice.w();
                                    wVar.f141041c = str2;
                                    wVar.f141043e = 2;
                                    arrayList.add(wVar);
                                }
                                i4 i4Var2 = i4.INSTANCE;
                                i4Var2.L(x8.q1((Integer) j1.u().f345454a.a(1)), w1.s());
                                m2.j("MicroMsg.Multitalk.ILinkService", "steve:  enter newMultiTalkInvite. %s, %s", arrayList, str);
                                i4Var2.f140836p1 = str;
                                i4Var2.H(new n1(i4Var2, arrayList, str));
                                v0VarSa.O(str, 2);
                                g0.INSTANCE.c(12722, 1);
                                r83.i.f343381a.d();
                            }
                        }
                        MultiTalkStatusEvent multiTalkStatusEvent = new MultiTalkStatusEvent();
                        multiTalkStatusEvent.f51851g.f212501a = true;
                        multiTalkStatusEvent.e();
                        q0 q0Var = new q0("MultiTalk");
                        v0VarSa.Y = q0Var;
                        q0Var.b();
                    } else {
                        m2.j("MicroMsg.MT.MultiTalkManager", "createMultiTalk, isOverLoadFail is true! elapsedWaitMs:" + jCurrentTimeMillis + ", overLoadFailTimeLimit:" + v0VarSa.B, null);
                        int iCeil = (int) Math.ceil(((double) (v0VarSa.B - jCurrentTimeMillis)) / 1000.0d);
                        Context context = a3.f181960a;
                        co.a.makeText(context, context.getString(R.string.h2n, Integer.valueOf(iCeil)), 0).show();
                    }
                }
            } else {
                u0.f(multiTalkSelectContactUI.G.size(), this.f141495d.M, 2, o2.e(e3.sa().f141370t), 0);
                MultiTalkSelectContactUI multiTalkSelectContactUI4 = this.f141495d;
                multiTalkSelectContactUI4.setResult(-1, multiTalkSelectContactUI4.getIntent().putExtra("Select_Contact", strC1));
                MultiTalkSelectContactUI multiTalkSelectContactUI5 = this.f141495d;
                multiTalkSelectContactUI5.E = false;
                multiTalkSelectContactUI5.finish();
            }
        } else {
            wv0.i.b(this.f141495d, R.string.wu, null);
        }
        this.f141495d.hideVKB();
        return true;
    }
}
