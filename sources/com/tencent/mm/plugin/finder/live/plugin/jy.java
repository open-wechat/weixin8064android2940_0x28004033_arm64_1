package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.l35;
import wq4.sz1;
import wq4.t81;
import wq4.th1;
import wq4.w02;

/* loaded from: classes3.dex */
public final class jy extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cz f107114d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy(cz czVar) {
        super(1);
        this.f107114d = czVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        Object next;
        Object next2;
        oh5.f0 f0Var;
        Object next3;
        Object next4;
        l35 l35Var;
        l35 l35Var2;
        qb2.dd ddVarV0;
        int iIndexOf;
        ge2.s sVar;
        ge2.r it = (ge2.r) obj;
        kotlin.jvm.internal.o.g(it, "it");
        cz czVar = this.f107114d;
        czVar.getClass();
        if (!it.f237774g) {
            int i16 = it.f237771d;
            int i17 = 2;
            if (i16 == czVar.f106289s) {
                qb2.dd ddVarV02 = czVar.V0();
                if (ddVarV02 != null) {
                    ((qb2.e4) ddVarV02).v(czVar.H, false, 2, new my(czVar));
                }
                czVar.t1();
                if (czVar.f106286p.getLiveRole() == 1) {
                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ad(yc2.i3.f433991m);
                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                    yc2.h4 h4Var = yc2.h0.f433913i;
                    h4Var.T.f434266s++;
                    JSONObject jSONObject = new JSONObject();
                    yc2.u2[] u2VarArr = yc2.u2.f434605d;
                    String strValueOf = String.valueOf(2);
                    String str = czVar.H;
                    if (str == null) {
                        str = "";
                    }
                    jSONObject.put(strValueOf, str);
                    yc2.i4 i4Var = yc2.i4.f434006i;
                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                    if (h4Var.W) {
                        i4Var = yc2.i4.f434009n;
                    }
                    bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    pp2.qa.L6((pp2.qa) mVarC, i4Var, jSONObject.toString(), null, 4, null);
                }
                it.f237773f = com.tencent.mm.ui.oj.C() ? R.raw.icons_outlined_no_comment_on_dark : R.raw.icons_outlined_no_comment_on_light;
                it.f237771d = czVar.f106290t;
                String string = czVar.f3734d.getContext().getResources().getString(R.string.e7j);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                it.f237772e = string;
            } else {
                if (i16 == czVar.f106290t) {
                    qb2.dd ddVarV03 = czVar.V0();
                    if (ddVarV03 != null) {
                        ((qb2.e4) ddVarV03).v(czVar.H, true, 2, new my(czVar));
                    }
                    czVar.t1();
                    if (czVar.f106286p.getLiveRole() == 1) {
                        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                        yc2.h4 h4Var2 = yc2.h0.f433913i;
                        h4Var2.T.f434267t++;
                        JSONObject jSONObject2 = new JSONObject();
                        yc2.u2[] u2VarArr2 = yc2.u2.f434605d;
                        String strValueOf2 = String.valueOf(3);
                        String str2 = czVar.H;
                        if (str2 == null) {
                            str2 = "";
                        }
                        jSONObject2.put(strValueOf2, str2);
                        yc2.i4 i4Var2 = yc2.i4.f434006i;
                        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                        if (h4Var2.W) {
                            i4Var2 = yc2.i4.f434009n;
                        }
                        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                        pp2.qa.L6((pp2.qa) mVarC2, i4Var2, jSONObject2.toString(), null, 4, null);
                    }
                    it.f237773f = R.raw.icons_filled_chats_off_profile;
                    it.f237771d = czVar.f106289s;
                    String string2 = czVar.f3734d.getContext().getResources().getString(R.string.e7i);
                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                    it.f237772e = string2;
                } else {
                    oh5.f0 f0Var2 = null;
                    if (i16 == czVar.f106291u) {
                        if (kotlin.jvm.internal.o.b(((zd2.v0) czVar.P0(zd2.v0.class)).G5.get(czVar.H), Boolean.TRUE)) {
                            String str3 = czVar.H;
                            if (str3 == null) {
                                str3 = "";
                            }
                            qb2.i4 i4Var3 = czVar.S;
                            i4Var3.getClass();
                            i4Var3.f334472f = str3;
                            i4Var3.f334473g = false;
                            qb2.dd ddVarV04 = czVar.V0();
                            if (ddVarV04 != null) {
                                ((qb2.e4) ddVarV04).e0(czVar.H, false, i4Var3);
                            }
                        } else {
                            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ad(yc2.i3.f433992n);
                            ny nyVar = new ny(czVar);
                            if (czVar.G == null) {
                                ViewGroup viewGroup = czVar.f3734d;
                                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(viewGroup.getContext(), 1, true);
                                czVar.G = i1Var;
                                i1Var.L1 = true;
                                View viewInflate = View.inflate(viewGroup.getContext(), R.layout.bqn, null);
                                TextView textView = (TextView) viewInflate.findViewById(R.id.i77);
                                textView.setText(viewGroup.getContext().getString(R.string.e7m));
                                textView.setTextSize(1, 12.0f);
                                textView.setTextColor(viewGroup.getContext().getResources().getColor(R.color.FG_2));
                                com.tencent.mm.ui.widget.dialog.i1 i1Var2 = czVar.G;
                                if (i1Var2 != null) {
                                    i1Var2.r(viewInflate, false);
                                }
                                com.tencent.mm.ui.widget.dialog.i1 i1Var3 = czVar.G;
                                if (i1Var3 != null) {
                                    i1Var3.p(new oy(czVar));
                                }
                            }
                            com.tencent.mm.ui.widget.dialog.i1 i1Var4 = czVar.G;
                            if (i1Var4 != null) {
                                i1Var4.o(null);
                            }
                            com.tencent.mm.ui.widget.dialog.i1 i1Var5 = czVar.G;
                            if (i1Var5 != null) {
                                i1Var5.f198461i = new py(R.color.f36152wd, czVar, R.string.e7k);
                            }
                            if (i1Var5 != null) {
                                i1Var5.f198469q = new qy(czVar, nyVar);
                            }
                            if (i1Var5 != null) {
                                i1Var5.p(new ry(czVar));
                            }
                            com.tencent.mm.ui.widget.dialog.i1 i1Var6 = czVar.G;
                            if (i1Var6 != null) {
                                i1Var6.u();
                            }
                        }
                    } else if (i16 == czVar.f106292v) {
                        String str4 = czVar.H;
                        if (str4 != null && (ddVarV0 = czVar.V0()) != null) {
                            Context context = czVar.f3734d.getContext();
                            kotlin.jvm.internal.o.f(context, "getContext(...)");
                            ((qb2.e4) ddVarV0).G(context, ((zd2.x0) czVar.P0(zd2.x0.class)).f444317q.getLong(0), str4, null, 62);
                        }
                        if (czVar.f106286p.getLiveRole() == 1) {
                            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ad(yc2.i3.f433990i);
                            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                            yc2.h4 h4Var3 = yc2.h0.f433913i;
                            h4Var3.T.f434263p++;
                            JSONObject jSONObject3 = new JSONObject();
                            yc2.u2[] u2VarArr3 = yc2.u2.f434605d;
                            String strValueOf3 = String.valueOf(4);
                            String str5 = czVar.H;
                            if (str5 == null) {
                                str5 = "";
                            }
                            jSONObject3.put(strValueOf3, str5);
                            yc2.i4 i4Var4 = yc2.i4.f434006i;
                            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                            if (h4Var3.W) {
                                i4Var4 = yc2.i4.f434009n;
                            }
                            bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                            pp2.qa.L6((pp2.qa) mVarC3, i4Var4, jSONObject3.toString(), null, 4, null);
                        }
                    } else if (i16 == czVar.f106294x) {
                        qb2.dd ddVarV05 = czVar.V0();
                        if (ddVarV05 != null) {
                            String str6 = czVar.H;
                            boolean z16 = czVar.N;
                            Context context2 = czVar.f3734d.getContext();
                            kotlin.jvm.internal.o.f(context2, "getContext(...)");
                            sy syVar = sy.f108322d;
                            qb2.e4 e4Var = (qb2.e4) ddVarV05;
                            if (z16) {
                                String strE = np2.c.e(context2);
                                long j16 = ((zd2.x0) e4Var.l(zd2.x0.class)).f444313m;
                                long j17 = ((zd2.x0) e4Var.l(zd2.x0.class)).f444317q.getLong(0);
                                sz1 sz1Var = new sz1();
                                LinkedList list = sz1Var.getList(0);
                                w02 w02Var = new w02();
                                w02Var.set(0, str6);
                                w02Var.set(1, 2);
                                list.add(w02Var);
                                ma5.g gVarJ = new rb2.g1(strE, j16, j17, 2, null, sz1Var, 16, null).j();
                                gVarJ.K(new qb2.z2(e4Var, context2, syVar, str6));
                                if (context2 instanceof MMActivity) {
                                    gVarJ.m((MMActivity) context2);
                                }
                            } else {
                                String strE2 = np2.c.e(context2);
                                long j18 = ((zd2.x0) e4Var.l(zd2.x0.class)).f444313m;
                                long j19 = ((zd2.x0) e4Var.l(zd2.x0.class)).f444317q.getLong(0);
                                t81 t81Var = new t81();
                                LinkedList list2 = t81Var.getList(0);
                                w02 w02Var2 = new w02();
                                w02Var2.set(0, str6);
                                w02Var2.set(1, 2);
                                list2.add(w02Var2);
                                ma5.g gVarJ2 = new rb2.g1(strE2, j18, j19, 1, t81Var, null, 32, null).j();
                                gVarJ2.K(new qb2.a3(e4Var, context2, syVar, str6));
                                if (context2 instanceof MMActivity) {
                                    gVarJ2.m((c65.b) context2);
                                }
                            }
                        }
                        czVar.t1();
                        if (czVar.N) {
                            it.f237773f = R.raw.icons_outlined_person_tie;
                            String string3 = czVar.f3734d.getContext().getResources().getString(R.string.e7u);
                            kotlin.jvm.internal.o.f(string3, "getString(...)");
                            it.f237772e = string3;
                        } else {
                            it.f237773f = R.raw.icons_outlined_remove_manager;
                            String string4 = czVar.f3734d.getContext().getResources().getString(R.string.e7q);
                            kotlin.jvm.internal.o.f(string4, "getString(...)");
                            it.f237772e = string4;
                        }
                    } else if (i16 == czVar.C) {
                        if (czVar.v1()) {
                            l92.c cVar = (l92.c) ((zd2.d4) czVar.P0(zd2.d4.class)).B.getValue();
                            if (cVar != null) {
                                if (czVar.u1(cVar.f296819c)) {
                                    int i18 = cVar.f296819c;
                                    if (i18 != 0 && i18 != 1 && (i18 == 2 || i18 == 3)) {
                                        i17 = 4;
                                    }
                                    if (ah0.v.y(((zd2.v0) czVar.P0(zd2.v0.class)).f444195p, TPMediaCodecProfileLevel.HEVCMainTierLevel62) && (l35Var2 = ((zd2.d4) czVar.P0(zd2.d4.class)).T.f405538g) != null) {
                                        l35Var2.f403724m = true;
                                    }
                                    i72.h hVar = (i72.h) czVar.T0(i72.h.class);
                                    if (hVar != null) {
                                        hVar.O3(czVar.I);
                                    }
                                    ei0.v0 v0VarY0 = czVar.Y0();
                                    if (v0VarY0 != null) {
                                        v0VarY0.f0(i17, czVar.I);
                                    }
                                }
                            }
                        }
                    } else if (i16 == czVar.D) {
                        if (czVar.v1()) {
                            l92.c cVar2 = (l92.c) ((zd2.d4) czVar.P0(zd2.d4.class)).B.getValue();
                            if (cVar2 != null) {
                                if (czVar.u1(cVar2.f296819c)) {
                                    int i19 = cVar2.f296819c;
                                    int i26 = (i19 == 1 || i19 != 3) ? 1 : 3;
                                    if (ah0.v.y(((zd2.v0) czVar.P0(zd2.v0.class)).f444195p, TPMediaCodecProfileLevel.HEVCMainTierLevel62) && (l35Var = ((zd2.d4) czVar.P0(zd2.d4.class)).T.f405538g) != null) {
                                        l35Var.f403724m = false;
                                    }
                                    String str7 = ((zd2.x0) czVar.P0(zd2.x0.class)).f444316p.f411178n;
                                    if (str7 == null) {
                                        str7 = "";
                                    }
                                    i72.h hVar2 = (i72.h) czVar.T0(i72.h.class);
                                    if (hVar2 != null) {
                                        hVar2.O3(str7);
                                    }
                                    ei0.v0 v0VarY02 = czVar.Y0();
                                    if (v0VarY02 != null) {
                                        v0VarY02.f0(i26, str7);
                                    }
                                }
                            }
                        }
                    } else if (i16 == czVar.f106296z) {
                        czVar.E.f0();
                    } else if (i16 == czVar.B) {
                        czVar.E.e0();
                    } else if (i16 == czVar.A) {
                        List list3 = ((zd2.d4) czVar.P0(zd2.d4.class)).f443706s;
                        kotlin.jvm.internal.o.f(list3, "<get-anchorPkMicUserList>(...)");
                        synchronized (list3) {
                            Iterator it5 = list3.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = it5.next();
                                if (kotlin.jvm.internal.o.b(((xd2.p) next3).f422719a, czVar.I)) {
                                    break;
                                }
                            }
                        }
                        xd2.p pVar = (xd2.p) next3;
                        if (pVar != null) {
                            if (ah0.v.y(pVar.f422740v, 16)) {
                                it.f237773f = R.raw.icons_outlined_mic_off;
                                String string5 = czVar.f3734d.getContext().getResources().getString(R.string.f47576dx0);
                                kotlin.jvm.internal.o.f(string5, "getString(...)");
                                it.f237772e = string5;
                            } else {
                                it.f237773f = com.tencent.mm.ui.oj.C() ? R.raw.icons_outlined_microphone_mute_on_dark : R.raw.icons_outlined_microphone_mute_on_light;
                                String string6 = czVar.f3734d.getContext().getResources().getString(R.string.f47577dx1);
                                kotlin.jvm.internal.o.f(string6, "getString(...)");
                                it.f237772e = string6;
                            }
                            List list4 = ((zd2.d4) czVar.P0(zd2.d4.class)).f443706s;
                            kotlin.jvm.internal.o.f(list4, "<get-anchorPkMicUserList>(...)");
                            synchronized (list4) {
                                Iterator it6 = list4.iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        next4 = null;
                                        break;
                                    }
                                    next4 = it6.next();
                                    if (kotlin.jvm.internal.o.b(((xd2.p) next4).f422719a, czVar.I)) {
                                        break;
                                    }
                                }
                            }
                            xd2.p pVar2 = (xd2.p) next4;
                            if (pVar2 != null) {
                                boolean zY = ah0.v.y(pVar2.f422740v, 16);
                                if (zY) {
                                    pVar2.f422740v &= -17;
                                    tw4.u7.h(czVar.f3734d.getContext(), czVar.f3734d.getContext().getResources().getString(R.string.d4e));
                                    th1 th1Var = czVar.Q;
                                    if (th1Var != null) {
                                        yc2.e2[] e2VarArr = yc2.e2.f433844d;
                                        int i27 = czVar.P;
                                        int integer = th1Var.getInteger(7);
                                        String str8 = czVar.H;
                                        if (str8 == null) {
                                            str8 = "";
                                        }
                                        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "reportProfile21054 result: 7 scene: " + i27 + " type: " + integer + " audienceFinderUsername: " + str8, null);
                                        ((yc2.h0) bv4.n0.c(yc2.h0.class)).ld(7, i27, integer, str8);
                                    }
                                } else {
                                    pVar2.f422740v |= 16;
                                    tw4.u7.h(czVar.f3734d.getContext(), czVar.f3734d.getContext().getResources().getString(R.string.f47363d52));
                                }
                                aj0.c cVar3 = czVar.f106286p;
                                aj0.b bVar = aj0.b.N4;
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("PARAM_FINDER_LIVE_PK_ANCHOR_IS_MUTE", !zY);
                                String str9 = pVar2.f422721c;
                                if (str9 == null) {
                                    str9 = "";
                                }
                                bundle.putString("PARAM_FINDER_LIVE_MIC_USER_NAME", str9);
                                cVar3.statusChange(bVar, bundle);
                                f0Var2 = oh5.f0.f319900a;
                            }
                            if (f0Var2 == null) {
                                tw4.u7.h(czVar.f3734d.getContext(), czVar.f3734d.getContext().getResources().getString(R.string.f47362d51));
                            }
                        }
                    } else if (i16 == czVar.f106295y) {
                        List list5 = ((zd2.d4) czVar.P0(zd2.d4.class)).f443714w;
                        kotlin.jvm.internal.o.f(list5, "<get-audienceLinkMicUserList>(...)");
                        synchronized (list5) {
                            Iterator it7 = list5.iterator();
                            while (true) {
                                if (!it7.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it7.next();
                                if (kotlin.jvm.internal.o.b(((xd2.p) next).f422719a, czVar.I)) {
                                    break;
                                }
                            }
                        }
                        xd2.p pVar3 = (xd2.p) next;
                        if (pVar3 != null) {
                            if (ah0.v.y(pVar3.f422740v, 16)) {
                                it.f237773f = R.raw.icons_outlined_mic_off;
                                String string7 = czVar.f3734d.getContext().getResources().getString(R.string.f47576dx0);
                                kotlin.jvm.internal.o.f(string7, "getString(...)");
                                it.f237772e = string7;
                            } else {
                                it.f237773f = com.tencent.mm.ui.oj.C() ? R.raw.icons_outlined_microphone_mute_on_dark : R.raw.icons_outlined_microphone_mute_on_light;
                                String string8 = czVar.f3734d.getContext().getResources().getString(R.string.f47577dx1);
                                kotlin.jvm.internal.o.f(string8, "getString(...)");
                                it.f237772e = string8;
                            }
                        }
                        List list6 = ((zd2.d4) czVar.P0(zd2.d4.class)).f443714w;
                        kotlin.jvm.internal.o.f(list6, "<get-audienceLinkMicUserList>(...)");
                        synchronized (list6) {
                            Iterator it8 = list6.iterator();
                            while (true) {
                                if (!it8.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it8.next();
                                if (kotlin.jvm.internal.o.b(((xd2.p) next2).f422719a, czVar.I)) {
                                    break;
                                }
                            }
                        }
                        xd2.p pVar4 = (xd2.p) next2;
                        if (pVar4 != null) {
                            if (ah0.v.y(pVar4.f422740v, 16)) {
                                pVar4.f422740v &= -17;
                                tw4.u7.h(czVar.f3734d.getContext(), czVar.f3734d.getContext().getResources().getString(R.string.d4e));
                                th1 th1Var2 = czVar.Q;
                                if (th1Var2 != null) {
                                    yc2.e2[] e2VarArr2 = yc2.e2.f433844d;
                                    int i28 = czVar.P;
                                    int integer2 = th1Var2.getInteger(7);
                                    String str10 = czVar.H;
                                    if (str10 == null) {
                                        str10 = "";
                                    }
                                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "reportProfile21054 result: 7 scene: " + i28 + " type: " + integer2 + " audienceFinderUsername: " + str10, null);
                                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).ld(7, i28, integer2, str10);
                                    f0Var = oh5.f0.f319900a;
                                    f0Var2 = f0Var;
                                }
                            } else {
                                pVar4.f422740v |= 16;
                                tw4.u7.h(czVar.f3734d.getContext(), czVar.f3734d.getContext().getResources().getString(R.string.f47363d52));
                                th1 th1Var3 = czVar.Q;
                                if (th1Var3 != null) {
                                    yc2.e2[] e2VarArr3 = yc2.e2.f433844d;
                                    int i29 = czVar.P;
                                    int integer3 = th1Var3.getInteger(7);
                                    String str11 = czVar.H;
                                    if (str11 == null) {
                                        str11 = "";
                                    }
                                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "reportProfile21054 result: 6 scene: " + i29 + " type: " + integer3 + " audienceFinderUsername: " + str11, null);
                                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).ld(6, i29, integer3, str11);
                                    f0Var = oh5.f0.f319900a;
                                    f0Var2 = f0Var;
                                }
                            }
                        }
                        if (f0Var2 == null) {
                            tw4.u7.h(czVar.f3734d.getContext(), czVar.f3734d.getContext().getResources().getString(R.string.f47362d51));
                        }
                        czVar.t1();
                    } else if (i16 == czVar.f106293w) {
                        qb2.dd ddVarV06 = czVar.V0();
                        if (ddVarV06 != null) {
                            ((qb2.e4) ddVarV06).v(czVar.H, czVar.L, 3, new uy(czVar));
                        }
                        czVar.t1();
                        if (czVar.L) {
                            it.f237773f = R.raw.icons_filled_eyes_off_profile;
                            String string9 = czVar.f3734d.getContext().getResources().getString(R.string.e7r);
                            kotlin.jvm.internal.o.f(string9, "getString(...)");
                            it.f237772e = string9;
                        } else {
                            it.f237773f = com.tencent.mm.ui.oj.C() ? R.raw.icons_outlined_not_show_comments_on_dark : R.raw.icons_outlined_not_show_comments_on_light;
                            String string10 = czVar.f3734d.getContext().getResources().getString(R.string.e7t);
                            kotlin.jvm.internal.o.f(string10, "getString(...)");
                            it.f237772e = string10;
                        }
                        if (czVar.f106286p.getLiveRole() == 1) {
                            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ad(yc2.i3.f433991m);
                            JSONObject jSONObject4 = new JSONObject();
                            if (czVar.L) {
                                jSONObject4.put("type", "2");
                            } else {
                                jSONObject4.put("type", "1");
                            }
                            yc2.i4 i4Var5 = czVar.P == 2 ? yc2.i4.f434029x0 : yc2.i4.f434032y0;
                            bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
                            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                            pp2.qa.L6((pp2.qa) mVarC4, i4Var5, jSONObject4.toString(), null, 4, null);
                        }
                    } else {
                        czVar.t1();
                    }
                }
            }
            com.tencent.mm.plugin.finder.live.widget.im imVar = czVar.F;
            if (imVar != null && (iIndexOf = imVar.f112106j.indexOf(it)) >= 0 && (sVar = imVar.f112105i) != null) {
                sVar.notifyItemChanged(iIndexOf);
            }
            czVar.E.Z();
        }
        return oh5.f0.f319900a;
    }
}
