package cc2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pp2.qa;
import qb2.nc;
import wq4.ec1;
import wq4.kp1;

/* loaded from: classes.dex */
public final class m7 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e8 f22445e;

    public m7(p8 p8Var, e8 e8Var) {
        this.f22444d = p8Var;
        this.f22445e = e8Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Object next5;
        Object next6;
        boolean z16;
        String string;
        sh0.u uVar;
        d7 d7Var;
        y62.b8 b8Var;
        String debugMessage;
        String str;
        d7 d7Var2;
        p8 p8Var = this.f22444d;
        MMActivity activity = p8Var.f22521d;
        e8 e8Var = this.f22445e;
        Iterator it = ((ArrayList) e8Var.f22214o).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((dc2.g) next).u() == menuItem.getItemId()) {
                    break;
                }
            }
        }
        dc2.g gVar = (dc2.g) next;
        if (gVar != null) {
            gVar.w();
        }
        List list = e8Var.f22215p;
        Iterator it5 = ((ArrayList) list).iterator();
        while (true) {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it5.next();
                if (((dc2.g) next2).u() == menuItem.getItemId()) {
                    break;
                }
            }
        }
        dc2.g gVar2 = (dc2.g) next2;
        if (gVar2 != null) {
            gVar2.w();
        }
        List list2 = e8Var.f22216q;
        Iterator it6 = ((ArrayList) list2).iterator();
        while (true) {
            if (!it6.hasNext()) {
                next3 = null;
                break;
            } else {
                next3 = it6.next();
                if (((dc2.g) next3).u() == menuItem.getItemId()) {
                    break;
                }
            }
        }
        dc2.g gVar3 = (dc2.g) next3;
        if (gVar3 != null) {
            gVar3.w();
        }
        Iterator it7 = ((ArrayList) e8Var.f22214o).iterator();
        while (true) {
            if (!it7.hasNext()) {
                next4 = null;
                break;
            } else {
                next4 = it7.next();
                if (((dc2.g) next4).u() == menuItem.getItemId()) {
                    break;
                }
            }
        }
        Iterator it8 = ((ArrayList) list).iterator();
        while (true) {
            if (!it8.hasNext()) {
                next5 = null;
                break;
            } else {
                next5 = it8.next();
                if (((dc2.g) next5).u() == menuItem.getItemId()) {
                    break;
                }
            }
        }
        Iterator it9 = ((ArrayList) list2).iterator();
        while (true) {
            if (!it9.hasNext()) {
                next6 = null;
                break;
            } else {
                next6 = it9.next();
                if (((dc2.g) next6).u() == menuItem.getItemId()) {
                    break;
                }
            }
        }
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        String str2 = p8Var.f22515a;
        e8 e8Var2 = p8Var.f22525f;
        if (numValueOf != null && numValueOf.intValue() == p8Var.f22539m) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "expose isLandscape:" + p8Var.h(), null);
            if (!p8Var.h()) {
                c9.a(p8Var);
            } else if (e8Var2 != null && (d7Var2 = e8Var2.f22200a) != null) {
                ((m8) d7Var2).b(new b9(p8Var));
            }
            if (p8Var.f22519c == 0) {
                yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
                p0Var.getClass();
                yc2.p0.Ma(p0Var, yc2.q3.f434357i, null, 0L, null, null, null, null, null, 252, null);
                p0Var.D++;
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.w4((qa) mVarC, yc2.r1.M1, ph5.c1.k(new oh5.l("liveid", String.valueOf(((zd2.x0) p8Var.c(zd2.x0.class)).f444317q.getLong(0))), new oh5.l("feedid", ah0.v.t(((zd2.x0) p8Var.c(zd2.x0.class)).f444313m)), new oh5.l("panel_sence", "3")), null, null, null, null, false, 124, null);
            }
        } else {
            jl2.j jVar = jl2.j.f280882a;
            String strB = "";
            if (numValueOf != null && numValueOf.intValue() == p8Var.f22530h0) {
                kotlin.jvm.internal.o.g(activity, "activity");
                if (md2.k4.f304092a.A1()) {
                    str = com.tencent.mm.plugin.finder.assist.u8.f97114c;
                } else {
                    str = (String) com.tencent.mm.plugin.finder.assist.d9.f96624c.get("RV_VISITOR_" + ((zd2.x0) p8Var.c(zd2.x0.class)).f444317q.getLong(0));
                    if (str == null) {
                        str = "";
                    }
                }
                jVar.a(activity, str, "");
            } else if (numValueOf == null || numValueOf.intValue() != p8Var.f22532i0) {
                tb2.e liveData = p8Var.f22517b;
                if (numValueOf != null && numValueOf.intValue() == p8Var.f22556u0) {
                    nd2.s0 s0Var = new nd2.s0(activity, liveData, p8Var);
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) s0Var.f310225a, 1, false);
                    i1Var.f198461i = nd2.z.f310262d;
                    i1Var.f198469q = new nd2.b0(s0Var);
                    i1Var.u();
                } else if (numValueOf != null && numValueOf.intValue() == p8Var.f22562x0) {
                    kotlin.jvm.internal.o.g(activity, "activity");
                    kotlin.jvm.internal.o.g(liveData, "liveData");
                    com.tencent.mm.ui.widget.dialog.i1 i1Var2 = new com.tencent.mm.ui.widget.dialog.i1((Context) activity, 1, false);
                    i1Var2.f198461i = nd2.f2.f310152d;
                    i1Var2.f198469q = nd2.g2.f310157d;
                    i1Var2.u();
                } else if (numValueOf != null && numValueOf.intValue() == p8Var.f22536k0) {
                    nd2.x0 x0Var = new nd2.x0(activity, liveData);
                    com.tencent.mm.ui.widget.dialog.i1 i1Var3 = new com.tencent.mm.ui.widget.dialog.i1((Context) x0Var.f310252a, 1, false);
                    i1Var3.f198461i = nd2.v0.f310244d;
                    i1Var3.f198469q = new nd2.w0(x0Var);
                    i1Var3.u();
                } else if (numValueOf != null && numValueOf.intValue() == p8Var.f22538l0) {
                    FinderObject finderObject = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
                    if (finderObject == null || (debugMessage = finderObject.getDebugMessage()) == null || TextUtils.isEmpty(debugMessage)) {
                        debugMessage = "empty msg.";
                    }
                    jl2.j.b(jVar, p8Var.f22521d, debugMessage, null, 4, null);
                } else if (numValueOf != null && numValueOf.intValue() == p8Var.f22534j0) {
                    nd2.s1 s1Var = new nd2.s1(activity, liveData);
                    com.tencent.mm.ui.widget.dialog.i1 i1Var4 = new com.tencent.mm.ui.widget.dialog.i1((Context) s1Var.f310229a, 1, false);
                    i1Var4.f198461i = new nd2.r1(s1Var);
                    i1Var4.u();
                } else if (numValueOf != null && numValueOf.intValue() == p8Var.f22544o0) {
                    nd2.e2 e2Var = new nd2.e2(activity, liveData);
                    com.tencent.mm.ui.widget.dialog.i1 i1Var5 = new com.tencent.mm.ui.widget.dialog.i1((Context) e2Var.f310145a, 1, false);
                    i1Var5.f198461i = new nd2.d2(e2Var);
                    i1Var5.u();
                    e8Var.g();
                } else if (numValueOf != null && numValueOf.intValue() == p8Var.f22548q0) {
                    if (e8Var2 != null && (d7Var = e8Var2.f22200a) != null && (b8Var = (y62.b8) ((m8) d7Var).f22446a.controller(y62.b8.class)) != null) {
                        ec1 ec1Var = new ec1();
                        ec1Var.set(0, "2");
                        b8Var.N3(ec1Var);
                    }
                    e8Var.g();
                } else if (numValueOf != null && numValueOf.intValue() == p8Var.f22550r0) {
                    nd2.h hVar = new nd2.h(activity, liveData);
                    com.tencent.mm.ui.widget.dialog.i1 i1Var6 = new com.tencent.mm.ui.widget.dialog.i1((Context) hVar.f310160a, 1, false);
                    i1Var6.f198461i = new nd2.g(hVar);
                    i1Var6.u();
                    e8Var.g();
                } else if (numValueOf != null && numValueOf.intValue() == p8Var.f22552s0) {
                    nd2.v vVar = new nd2.v(activity, liveData);
                    com.tencent.mm.ui.widget.dialog.i1 i1Var7 = new com.tencent.mm.ui.widget.dialog.i1((Context) vVar.f310242a, 1, false);
                    i1Var7.f198461i = new nd2.u(vVar);
                    i1Var7.u();
                    e8Var.g();
                } else if (numValueOf != null && numValueOf.intValue() == p8Var.f22554t0) {
                    nd2.p pVar = new nd2.p(activity, liveData);
                    com.tencent.mm.ui.widget.dialog.i1 i1Var8 = new com.tencent.mm.ui.widget.dialog.i1((Context) pVar.f310210a, 1, false);
                    i1Var8.f198461i = new nd2.o(pVar);
                    i1Var8.u();
                    e8Var.g();
                } else if (numValueOf != null && numValueOf.intValue() == p8Var.f22558v0) {
                    nd2.g3 g3Var = new nd2.g3(activity, liveData);
                    com.tencent.mm.ui.widget.dialog.i1 i1Var9 = new com.tencent.mm.ui.widget.dialog.i1((Context) g3Var.f310158a, 1, false);
                    i1Var9.f198461i = new nd2.f3(g3Var);
                    i1Var9.u();
                    e8Var.g();
                } else if (numValueOf != null && numValueOf.intValue() == p8Var.f22560w0) {
                    nd2.x2 x2Var = new nd2.x2(activity, liveData);
                    com.tencent.mm.ui.widget.dialog.i1 i1Var10 = new com.tencent.mm.ui.widget.dialog.i1((Context) x2Var.f310256a, 1, false);
                    i1Var10.f198461i = new nd2.w2(x2Var);
                    i1Var10.u();
                    e8Var.g();
                } else {
                    MMActivity mMActivity = p8Var.f22521d;
                    if (numValueOf != null && numValueOf.intValue() == p8Var.f22564z) {
                        if (e8Var2 != null) {
                            bv4.m mVarC2 = bv4.n0.c(yb0.q2.class);
                            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                            AppCompatActivity context = mMActivity.getContext();
                            kotlin.jvm.internal.o.f(context, "getContext(...)");
                            e8Var2.f22213n = yb0.q2.Sc((yb0.q2) mVarC2, context, "https://game.weixin.qq.com/cgi-bin/h5/static/findercenter/tester.html", null, null, 12, null);
                        }
                        if (e8Var2 != null) {
                            ((com.tencent.mm.plugin.webview.ui.tools.widget.m1) e8Var2.f()).show();
                        }
                        if (e8Var2 != null) {
                            ((com.tencent.mm.plugin.webview.ui.tools.widget.m1) e8Var2.f()).H(new y5(p8Var));
                        }
                        if (e8Var2 != null) {
                            ((r05.d) e8Var2.f()).f341338o = new z5(p8Var);
                        }
                    } else if (numValueOf != null && numValueOf.intValue() == p8Var.f22540m0) {
                        kotlin.jvm.internal.o.g(activity, "activity");
                        md2.k4 k4Var = md2.k4.f304092a;
                        if (k4Var.B1()) {
                            if (th0.q.Q1 == null) {
                                th0.q.Q1 = new th0.q(ci0.a.f23895a.a());
                            }
                            th0.q qVar = th0.q.Q1;
                            kotlin.jvm.internal.o.d(qVar);
                            strB = String.valueOf(qVar.hashCode());
                        } else {
                            ni0.s sVarQ0 = nc.f334681a.q0();
                            if (sVarQ0 != null && (uVar = sVarQ0.G1) != null) {
                                strB = uVar.b();
                            }
                        }
                        String str3 = "onLine: " + ((zd2.c2) p8Var.c(zd2.c2.class)).f443636g + "\n " + ((zd2.c2) p8Var.c(zd2.c2.class)).A3(k4Var.B1(), strB);
                        AppCompatActivity context2 = activity.getContext();
                        kotlin.jvm.internal.o.f(context2, "getContext(...)");
                        jVar.a(context2, str3, strB);
                    } else if (numValueOf != null && numValueOf.intValue() == p8Var.f22542n0) {
                        kp1 kp1Var = ((zd2.v0) p8Var.c(zd2.v0.class)).E5;
                        if (kp1Var != null) {
                            z16 = false;
                            string = kp1Var.getString(0);
                        } else {
                            z16 = false;
                            string = null;
                        }
                        if (string == null || string.length() == 0) {
                            z16 = true;
                        }
                        if (z16) {
                            com.tencent.mm.sdk.platformtools.m2.j(str2, "clickInnerData but innerUrl is null", null);
                        } else {
                            Intent intent = new Intent();
                            intent.putExtra("rawUrl", string);
                            intent.putExtra("convertActivityFromTranslucent", true);
                            oq4.l.j(mMActivity, "webview", ".ui.tools.WebViewUI", intent, null);
                        }
                    }
                }
            } else if (md2.j4.f304079a.E()) {
                zd2.c2.f443634h = !zd2.c2.f443634h;
            }
        }
        e8Var.g();
    }
}
