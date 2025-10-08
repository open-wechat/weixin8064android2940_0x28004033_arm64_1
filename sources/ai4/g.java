package ai4;

import android.graphics.Bitmap;
import android.text.TextUtils;
import b45.u5;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.pluginsdk.ui.tools.h0;
import com.tencent.mm.pluginsdk.ui.tools.p0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import d30.m0;
import dv0.t1;
import dv0.u1;
import dv0.v1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Locale;
import kotlin.jvm.internal.q;
import nt0.w1;
import oh5.f0;
import p53.s1;
import p53.z0;
import ph5.d0;
import qo4.o1;
import rn0.d1;
import rn0.e1;
import wq4.ak5;
import wq4.be3;
import wq4.bk5;
import wq4.ck5;
import wq4.cl5;
import wq4.dl5;
import wq4.lk5;
import wq4.mj5;
import wq4.nj5;
import wq4.sm2;
import wq4.u66;
import wq4.um2;
import ww.w0;
import xp4.j1;

/* loaded from: classes7.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f3663d;

    /* renamed from: e */
    public final /* synthetic */ be3 f3664e;

    /* renamed from: f */
    public final /* synthetic */ Bitmap f3665f;

    /* renamed from: g */
    public final /* synthetic */ String f3666g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, be3 be3Var, Bitmap bitmap, String str) {
        super(0);
        this.f3663d = lVar;
        this.f3664e = be3Var;
        this.f3665f = bitmap;
        this.f3666g = str;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f3666g;
        l lVar = this.f3663d;
        lVar.getClass();
        be3 shareContent = this.f3664e;
        kotlin.jvm.internal.o.g(shareContent, "shareContent");
        bk5 bk5Var = shareContent.f395499m;
        int i16 = 0;
        u66 u66Var = lVar.f3679f;
        if (bk5Var != null) {
            rn0.q qVar = new rn0.q();
            pp2.i iVar = new pp2.i();
            bk5 bk5Var2 = shareContent.f395499m;
            um2 um2Var = new um2();
            um2Var.set(0, bk5Var2.f395648e);
            um2Var.set(8, bk5Var2.f395652i);
            um2Var.set(5, Integer.valueOf(bk5Var2.f395649f));
            um2Var.set(3, bk5Var2.f395651h);
            um2Var.set(2, bk5Var2.f395650g);
            um2Var.set(4, bk5Var2.f395647d);
            LinkedList<ck5> linkedList = bk5Var2.f395654n;
            um2Var.set(6, Integer.valueOf(linkedList.size()));
            LinkedList list = um2Var.getList(7);
            ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
            for (ck5 ck5Var : linkedList) {
                sm2 sm2Var = new sm2();
                sm2Var.set(i16, Integer.valueOf(ck5Var.f396503d));
                sm2Var.set(1, String.valueOf(ck5Var.f396504e));
                sm2Var.set(2, ck5Var.f396507h);
                sm2Var.set(3, Float.valueOf(ck5Var.f396505f));
                sm2Var.set(4, Float.valueOf(ck5Var.f396506g));
                sm2Var.set(5, Integer.valueOf(ck5Var.f396508i));
                arrayList.add(sm2Var);
                i16 = 0;
            }
            list.addAll(arrayList);
            iVar.f329481b = um2Var;
            qVar.f(iVar);
            qVar.f347435i = 51;
            qVar.f347423f = a3.f181960a.getString(R.string.giz);
            qVar.f347439j = a3.f181960a.getString(R.string.gj0);
            e1 e1VarA = d1.a();
            String str2 = u66Var.f411380o;
            ((w0) e1VarA).getClass();
            t0.I(qVar, "", "", str2, "", null);
            lVar.x(shareContent, str);
        } else if (shareContent.f395498i != null) {
            rn0.q qVar2 = new rn0.q();
            pp2.h hVar = new pp2.h();
            String str3 = shareContent.f395498i.f394848e;
            if (str3 == null) {
                str3 = "";
            }
            hVar.m(str3);
            String str4 = shareContent.f395498i.f394847d;
            if (str4 == null) {
                str4 = "";
            }
            hVar.l(str4);
            ak5 ak5Var = shareContent.f395498i;
            String str5 = ak5Var.f394852i;
            if (str5 == null) {
                str5 = "";
            }
            hVar.f329468h = str5;
            String str6 = ak5Var.f394851h;
            if (str6 == null) {
                str6 = "";
            }
            hVar.i(str6);
            String str7 = shareContent.f395498i.f394849f;
            hVar.j(str7 != null ? str7 : "");
            qVar2.f(hVar);
            qVar2.f347435i = 50;
            qVar2.f347423f = a3.f181960a.getString(R.string.giz);
            qVar2.f347439j = a3.f181960a.getString(R.string.gj0);
            e1 e1VarA2 = d1.a();
            String str8 = u66Var.f411380o;
            ((w0) e1VarA2).getClass();
            t0.I(qVar2, "", "", str8, "", null);
            lVar.x(shareContent, str);
        } else {
            if (shareContent.f395494e == null) {
                mj5 mj5Var = shareContent.f395495f;
                if (mj5Var == null) {
                    cl5 cl5Var = shareContent.f395496g;
                    if (cl5Var != null) {
                        rn0.q qVar3 = new rn0.q();
                        qVar3.f347423f = cl5Var.f396543e;
                        qVar3.f347430g2 = cl5Var.f396546h;
                        qVar3.f347426f2 = cl5Var.f396547i;
                        qVar3.f347434h2 = cl5Var.f396545g;
                        qVar3.f347494w2 = 0;
                        qVar3.f347498x2 = cl5Var.f396549n;
                        qVar3.f347438i2 = 2;
                        qVar3.f347439j = ((h4) n0.c(h4.class)).Y1(cl5Var.f396545g);
                        qVar3.f347502y2 = cl5Var.f396548m;
                        qVar3.I1 = "wxapp_" + cl5Var.f396545g + cl5Var.f396547i;
                        qVar3.f347487v = cl5Var.f396546h;
                        qVar3.f347491w = cl5Var.f396542d;
                        qVar3.f(new rn0.a());
                        qVar3.f347435i = 33;
                        if (TextUtils.isEmpty(cl5Var.f396544f)) {
                            byte[] bArrA = x.a(this.f3665f);
                            e1 e1VarA3 = d1.a();
                            String str9 = cl5Var.f396545g;
                            String str10 = u66Var.f411380o;
                            ((w0) e1VarA3).getClass();
                            t0.I(qVar3, str9, "", str10, "", bArrA);
                            lVar.x(shareContent, str);
                        } else {
                            ((c30.i) ((m0) n0.c(m0.class))).sa(cl5Var.f396544f, new i(qVar3, cl5Var, lVar, shareContent, str));
                        }
                    } else if (shareContent.f395497h != null) {
                        rn0.q qVar4 = new rn0.q();
                        dl5 dl5Var = shareContent.f395497h;
                        qVar4.f347423f = dl5Var.f397418e;
                        qVar4.f347435i = 33;
                        qVar4.f347430g2 = dl5Var.f397417d;
                        qVar4.f347434h2 = dl5Var.f397420g;
                        qVar4.f347438i2 = 1;
                        qVar4.I1 = "wxapp_" + shareContent.f395497h.f397420g;
                        dl5 dl5Var2 = shareContent.f395497h;
                        qVar4.f347499y = dl5Var2.f397419f;
                        String str11 = String.format(Locale.US, "https://mp.weixin.qq.com/mp/waerrpage?appid=%s&type=upgrade&upgradetype=%d#wechat_redirect", Arrays.copyOf(new Object[]{dl5Var2.f397420g, 3}, 2));
                        kotlin.jvm.internal.o.f(str11, "format(...)");
                        qVar4.f347439j = str11;
                        dl5 dl5Var3 = shareContent.f395497h;
                        qVar4.f347487v = dl5Var3.f397417d;
                        qVar4.f347491w = dl5Var3.f397418e;
                        rn0.a aVar = new rn0.a();
                        aVar.f347176p = 0;
                        qVar4.f(aVar);
                        e1 e1VarA4 = d1.a();
                        dl5 dl5Var4 = shareContent.f395497h;
                        String str12 = dl5Var4.f397420g;
                        String str13 = dl5Var4.f397418e;
                        String str14 = u66Var.f411380o;
                        ((w0) e1VarA4).getClass();
                        t0.I(qVar4, str12, str13, str14, null, null);
                        lVar.x(shareContent, str);
                    } else if (shareContent.f395500n != null) {
                        ((j1) ((o1) n0.c(o1.class))).fa(lVar.getContext(), u66Var.f411380o, shareContent.f395500n.toByteArray(), null, 0, 0L, null, null);
                        lVar.x(shareContent, str);
                    } else if (shareContent.f395501o != null) {
                        rn0.q qVar5 = new rn0.q();
                        qVar5.f347435i = 68;
                        qVar5.H = w1.s();
                        lk5 lk5Var = shareContent.f395501o;
                        qVar5.f347423f = lk5Var.f404183i;
                        qVar5.f347427g = lk5Var.f404184m;
                        qVar5.f347415d = lk5Var.f404186o;
                        String str15 = lk5Var.f404187p;
                        qVar5.f347439j = str15;
                        qVar5.F1 = str15;
                        qVar5.G1 = str15;
                        h0 h0Var = new h0();
                        h0Var.f181205b = lk5Var.f404178d;
                        h0Var.f181206c = lk5Var.f404179e;
                        h0Var.f181207d = lk5Var.f404180f;
                        h0Var.f181208e = lk5Var.f404181g;
                        h0Var.f181209f = lk5Var.f404182h;
                        qVar5.f(h0Var);
                        if (TextUtils.isEmpty(shareContent.f395501o.f404185n)) {
                            e1 e1VarA5 = d1.a();
                            String str16 = u66Var.f411380o;
                            ((w0) e1VarA5).getClass();
                            t0.I(qVar5, "", "", str16, "", null);
                            lVar.x(shareContent, str);
                        } else {
                            ((c30.i) ((m0) n0.c(m0.class))).sa(shareContent.f395501o.f404185n, new j(qVar5, lVar, shareContent, str));
                        }
                    }
                    return f0.f319900a;
                }
                String str17 = String.format("<msg username=\"%s\" nickname=\"%s\" alias=\"%s\" fullpy=\"%s\" shortpy=\"%s\" imagestatus=\"%d\" scene=\"17\" province=\"%s\" city=\"%s\" sign=\"%s\" percard=\"%d\" sex=\"%d\" certflag=\"%d\" certinfo=\"%s\" certinfoext=\"\" brandIconUrl=\"%s\" brandHomeUrl=\"\" brandSubscriptConfigUrl=\"\" brandFlags=\"\" regionCode=\"%s\"/>", Arrays.copyOf(new Object[]{x8.p(mj5Var.f404938d), x8.p(mj5Var.f404939e), x8.p(mj5Var.f404941g), x8.p(mj5Var.f404940f), x8.p(""), 0, x8.p(mj5Var.f404943i), x8.p(mj5Var.f404944m), x8.p(mj5Var.f404945n), 0, Integer.valueOf(mj5Var.f404946o), Integer.valueOf(mj5Var.f404947p), "", mj5Var.f404953v, x8.p(mj5Var.f404942h)}, 15));
                kotlin.jvm.internal.o.f(str17, "format(...)");
                z0 z0VarA = s1.a();
                String str18 = shareContent.f395495f.f404938d;
                final String str19 = u66Var.f411380o;
                boolean zE4 = d3.E4(str19);
                ((u5) z0VarA).getClass();
                ((cs.g) ((ds.n0) n0.c(ds.n0.class))).getClass();
                p0.a();
                if (zE4) {
                    if (str19 == null) {
                        str19 = "";
                    }
                    if (v1.a(str19)) {
                        t1 t1VarA = u1.a(str19);
                        t1VarA.h(str19);
                        t1VarA.e(str17);
                        t1VarA.i(d3.d4(str18) ? 66 : 42);
                        t1VarA.c(new di5.l() { // from class: b45.u5$$d
                            @Override // di5.l
                            public final Object invoke(Object obj) {
                                MsgRetransmitUI.G6(str19, (Long) obj);
                                return null;
                            }
                        });
                    } else {
                        t1 t1VarA2 = u1.a(str19);
                        t1VarA2.h(str19);
                        t1VarA2.e(str17);
                        t1VarA2.i(d3.d4(str18) ? 66 : 42);
                        t1VarA2.f216435f = 0;
                        t1VarA2.f216438i = 4;
                        dv0.o1 o1VarA = t1VarA2.a();
                        MsgRetransmitUI.F6(o1VarA);
                        o1VarA.a();
                    }
                } else {
                    if (str19 == null) {
                        str19 = "";
                    }
                    ArrayList arrayListP1 = x8.P1(str19.split(","));
                    for (int i17 = 0; i17 < arrayListP1.size(); i17++) {
                        final String str20 = (String) arrayListP1.get(i17);
                        if (v1.a(str20)) {
                            t1 t1VarA3 = u1.a(str20);
                            t1VarA3.h(str20);
                            t1VarA3.e(str17);
                            t1VarA3.i(d3.d4(str18) ? 66 : 42);
                            t1VarA3.c(new di5.l() { // from class: b45.u5$$e
                                @Override // di5.l
                                public final Object invoke(Object obj) {
                                    MsgRetransmitUI.G6(str20, (Long) obj);
                                    return null;
                                }
                            });
                        } else {
                            t1 t1VarA4 = u1.a(str20);
                            t1VarA4.h(str20);
                            t1VarA4.e(str17);
                            t1VarA4.i(d3.d4(str18) ? 66 : 42);
                            t1VarA4.f216435f = 0;
                            t1VarA4.f216438i = 4;
                            dv0.o1 o1VarA2 = t1VarA4.a();
                            MsgRetransmitUI.F6(o1VarA2);
                            o1VarA2.a();
                        }
                    }
                }
                lVar.x(shareContent, str);
                return f0.f319900a;
            }
            rn0.q qVar6 = new rn0.q();
            nj5 nj5Var = shareContent.f395494e;
            qVar6.f347423f = nj5Var.f405697d;
            qVar6.f347499y = nj5Var.f405699f;
            qVar6.f347439j = nj5Var.f405700g;
            qVar6.f347427g = nj5Var.f405698e;
            qVar6.f347431h = "view";
            qVar6.f347471r = 3;
            qVar6.f347487v = nj5Var.f405702i;
            qVar6.f347491w = nj5Var.f405703m;
            qVar6.f347435i = 5;
            rn0.f fVar = new rn0.f();
            fVar.f347255b = 0;
            qVar6.f(fVar);
            e1 e1VarA6 = d1.a();
            String str21 = u66Var.f411380o;
            ((w0) e1VarA6).getClass();
            t0.I(qVar6, "", "", str21, "", null);
            lVar.x(shareContent, str);
        }
        return f0.f319900a;
    }
}
