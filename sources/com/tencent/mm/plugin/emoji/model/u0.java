package com.tencent.mm.plugin.emoji.model;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.j4;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import nt0.w1;
import rg0.j1;
import tw4.e1;
import vr.v1;
import wq4.gg0;

/* loaded from: classes10.dex */
public class u0 {

    /* renamed from: a */
    public pt1.b f92211a;

    /* renamed from: d */
    public Context f92214d;

    /* renamed from: e */
    public Fragment f92215e;

    /* renamed from: f */
    public int f92216f;

    /* renamed from: g */
    public t0 f92217g;

    /* renamed from: h */
    public String f92218h;

    /* renamed from: i */
    public gg0 f92219i;

    /* renamed from: k */
    public EmoticonStoreActionStruct f92221k;

    /* renamed from: b */
    public boolean f92212b = false;

    /* renamed from: l */
    public boolean f92222l = false;

    /* renamed from: c */
    public final Context f92213c = a3.f181960a;

    /* renamed from: j */
    public final ru1.p f92220j = new ru1.p(2003);

    public final String a(int i16) {
        return this.f92213c.getString(i16);
    }

    public void b(int i16, int i17, Intent intent) {
        String stringExtra;
        int intExtra;
        pt1.f fVar;
        if (intent != null) {
            intExtra = intent.getIntExtra("key_err_code", 0);
            m2.s("MicroMsg.emoji.PayOrDownloadComponent", "errCode:" + intExtra, null);
            stringExtra = intent.getStringExtra("key_err_msg");
            m2.s("MicroMsg.emoji.PayOrDownloadComponent", "errMsg:" + stringExtra, null);
        } else {
            stringExtra = "";
            intExtra = 0;
        }
        this.f92212b = false;
        if (i17 != -1) {
            if (i16 == 2001) {
                if (w1.z()) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 6L, 1L, false);
                    return;
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 2L, 1L, false);
                    return;
                }
            }
            return;
        }
        if (i16 != 2001) {
            if (i16 != 2003) {
                m2.e("MicroMsg.emoji.PayOrDownloadComponent", "onActivityResult unknow request", null);
                return;
            }
            String str = this.f92220j.f349674a;
            if (x8.K0(str)) {
                return;
            }
            Activity activity = (Activity) this.f92214d;
            if (intent != null) {
                String stringExtra2 = intent.getStringExtra("Select_Conv_User");
                if (!x8.K0(stringExtra2)) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("Chat_User", stringExtra2);
                    intent2.putExtra("smiley_product_id", str);
                    ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.h(intent2, activity);
                }
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12069, 3, str);
            return;
        }
        pt1.b bVar = this.f92211a;
        if (bVar == null || (fVar = bVar.f330588e) == null) {
            return;
        }
        if (intent != null && intExtra == 0) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_response_product_ids");
            ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("key_response_series_ids");
            int size = stringArrayListExtra.size();
            int i18 = 0;
            boolean z16 = false;
            while (i18 < size) {
                String str2 = stringArrayListExtra.get(i18);
                String str3 = stringArrayListExtra2.get(i18);
                j4 j4VarE = this.f92211a.f330588e.e(str2);
                if (this.f92218h.equals(str2)) {
                    gg0 gg0Var = this.f92219i;
                    String str4 = gg0Var != null ? gg0Var.f399883s : null;
                    String str5 = j4VarE.f183523a;
                    t0 t0Var = this.f92217g;
                    if (t0Var != null) {
                        t0Var.r(str2, str3, str5, null, str4);
                    }
                    this.f92211a.r(this.f92218h, 0);
                    e1.S(this.f92214d, stringExtra);
                    m2.j("MicroMsg.emoji.PayOrDownloadComponent", "doScene ExchangeEmotionPackNetScene productId:%s", str2);
                    if (stringArrayListExtra.size() > 1) {
                        m2.j("MicroMsg.emoji.PayOrDownloadComponent", "some other product verify.", null);
                        t0 t0Var2 = this.f92217g;
                        if (t0Var2 != null) {
                            t0Var2.J0(false);
                        }
                    }
                    z16 = true;
                } else {
                    this.f92211a.s(this.f92218h, 5);
                }
                i18++;
                z16 = z16;
            }
            if (!z16) {
                d(stringExtra);
            }
            if (w1.z()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 4L, 1L, false);
                return;
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 0L, 1L, false);
                return;
            }
        }
        if (intent != null && intExtra == 100000002) {
            j4 j4VarE2 = fVar.e(this.f92218h);
            gg0 gg0Var2 = this.f92219i;
            String str6 = gg0Var2 != null ? gg0Var2.f399883s : null;
            String str7 = this.f92218h;
            String str8 = j4VarE2.f183523a;
            t0 t0Var3 = this.f92217g;
            if (t0Var3 != null) {
                t0Var3.r(str7, null, str8, null, str6);
            }
            this.f92211a.r(this.f92218h, 0);
            m2.j("MicroMsg.emoji.PayOrDownloadComponent", "emoji has paied. now doScene ExchangeEmotionPackNetScene productId:%s", this.f92218h);
            d(stringExtra);
            if (w1.z()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 7L, 1L, false);
                return;
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 3L, 1L, false);
                return;
            }
        }
        if (intent != null && intExtra == 1) {
            if (w1.z()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 6L, 1L, false);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 2L, 1L, false);
            }
            m2.j("MicroMsg.emoji.PayOrDownloadComponent", "user cancel pay emoji.", null);
            return;
        }
        String str9 = this.f92218h;
        if (str9 != null) {
            pt1.i iVarG = fVar.g(str9);
            if (iVarG != null) {
                iVarG.c(-1);
                j4 j4Var = (j4) fVar.f330595e.get(str9);
                HashMap map = fVar.f330596f;
                iVarG.b(fVar.f330597g, j4Var, map != null ? map.containsKey(str9) : false);
            }
            pt1.b bVar2 = this.f92211a;
            String str10 = this.f92218h;
            HashMap map2 = bVar2.f330591h;
            ot1.c cVar = map2 != null ? (ot1.c) map2.get(str10) : null;
            if (cVar != null) {
                cVar.h();
            }
        }
        d(stringExtra);
        if (w1.z()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 5L, 1L, false);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 1L, 1L, false);
        }
        m2.j("MicroMsg.emoji.PayOrDownloadComponent", "failed pay emoji. errormsg:%s", stringExtra);
    }

    public void c(ot1.c cVar) {
        pt1.i iVar;
        pt1.b bVar;
        boolean z16;
        String strA;
        if (cVar == null || (iVar = cVar.f322227c) == null || (bVar = this.f92211a) == null || bVar.f330588e == null) {
            return;
        }
        gg0 gg0Var = iVar.f330603b;
        this.f92219i = gg0Var;
        if (gg0Var == null) {
            return;
        }
        String str = gg0Var.f399871d;
        String str2 = gg0Var.f399873f;
        String str3 = gg0Var.f399884t;
        String str4 = gg0Var.f399885u;
        int i16 = gg0Var.f399878n;
        int i17 = gg0Var.B;
        int iF = cVar.f();
        pt1.i iVar2 = cVar.f322227c;
        (iVar2 == null ? null : Integer.valueOf(iVar2.f330608g)).intValue();
        pt1.f fVar = this.f92211a.f330588e;
        boolean z17 = fVar.f330597g;
        boolean z18 = cVar.f322227c.f330609h;
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = TextUtils.isEmpty(str3) ? "" : str3;
        objArr[2] = Integer.valueOf(iF);
        m2.j("MicroMsg.emoji.PayOrDownloadComponent", "[onProductClick] productId:%s, productPrice:%s, productStatus:%d", objArr);
        this.f92218h = str;
        if (iF == -1) {
            if (pt1.g.a(gg0Var) || pt1.g.c(gg0Var) || (!z17 && TextUtils.isEmpty(gg0Var.f399876i))) {
                i = 3;
            } else if (z17) {
                j4 j4VarE = fVar.e(str);
                if (TextUtils.isEmpty(j4VarE.f183527e)) {
                    i = j4VarE.f183525c;
                }
            }
            this.f92211a.s(str, i);
            return;
        }
        if (iF == 0) {
            pt1.b bVar2 = this.f92211a;
            if (bVar2 != null) {
                bVar2.s(str, 3);
                return;
            }
            return;
        }
        if (iF != 3) {
            if (iF != 4) {
                if (iF != 5) {
                    if (iF != 7) {
                        switch (iF) {
                            case 9:
                                j1.n().f345592b.g(new du1.w(str, 2));
                                break;
                            case 10:
                                switch (fVar.e(str).f183526d) {
                                    case 10233:
                                        strA = a(R.string.bwv);
                                        break;
                                    case 10234:
                                        strA = a(R.string.bwe);
                                        break;
                                    case 10235:
                                        strA = a(R.string.c0a);
                                        break;
                                    default:
                                        strA = a(R.string.c0f);
                                        break;
                                }
                                e1.r(this.f92214d, strA, null);
                                break;
                            case 11:
                                m2.s("MicroMsg.emoji.PayOrDownloadComponent", "[onProductClick] cannot action when loading.", null);
                                break;
                            case 12:
                                break;
                            default:
                                m2.s("MicroMsg.emoji.PayOrDownloadComponent", "[onProductClick] unkonw product status", null);
                                break;
                        }
                        return;
                    }
                    if (!z18) {
                        pt1.i iVar3 = cVar.f322227c;
                        if (iVar3.f330611j) {
                            String str5 = iVar3.f330603b.f399871d;
                            if (this.f92214d == null) {
                                m2.j("MicroMsg.emoji.PayOrDownloadComponent", "start reward ui faild. context is null", null);
                                return;
                            }
                            i = this.f92216f == 9 ? 3 : 4;
                            hu1.y yVar = new hu1.y(str5);
                            yVar.f383183f = i;
                            yVar.f383170a = this.f92216f;
                            hu1.r.f265228a.a(this.f92214d, yVar);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12738, str5, Integer.valueOf(i), Integer.valueOf(this.f92216f), 0);
                            return;
                        }
                        return;
                    }
                    Fragment fragment = this.f92215e;
                    boolean z19 = fragment != null;
                    ru1.p pVar = this.f92220j;
                    if (z19) {
                        pVar.getClass();
                        Intent intent = new Intent();
                        intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.bc);
                        intent.putExtra("MMActivity.OverrideExitAnimation", R.anim.dd);
                        List list = oq4.l.f321457a;
                        String strConcat = "com.tencent.mm".concat(".ui.transmit.SelectConversationUI");
                        intent.setClassName(a3.f181961b, strConcat);
                        Context context = fragment.getContext();
                        List list2 = oq4.l.f321457a;
                        kotlin.jvm.internal.o.f(list2, "getInterceptors(...)");
                        Iterator it = ((CopyOnWriteArrayList) list2).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z16 = false;
                                break;
                            } else if (((oq4.i) it.next()).b(context, strConcat, intent, 2003, null)) {
                                z16 = true;
                                break;
                            }
                        }
                        if (!z16) {
                            fragment.startActivityForResult(intent, 2003);
                            oq4.l.a(fragment.getActivity(), ".ui.transmit.SelectConversationUI", intent);
                        }
                        fragment.getActivity().overridePendingTransition(R.anim.df, R.anim.bd);
                    } else {
                        Activity activity = (Activity) this.f92214d;
                        pVar.getClass();
                        Intent intent2 = new Intent();
                        intent2.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.bc);
                        intent2.putExtra("MMActivity.OverrideExitAnimation", R.anim.dd);
                        oq4.l.v(activity, ".ui.transmit.SelectConversationUI", intent2, 2003);
                        activity.overridePendingTransition(R.anim.df, R.anim.bd);
                    }
                    pVar.f349674a = str;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12069, 1, str);
                    return;
                }
            }
            if (this.f92212b) {
                return;
            }
            if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
                Context context2 = this.f92214d;
                String content = a(R.string.c0j);
                kotlin.jvm.internal.o.g(context2, "context");
                kotlin.jvm.internal.o.g(content, "content");
                r1 r1Var = new r1(context2);
                r1Var.g(content);
                r1Var.n(context2.getString(R.string.c0i));
                r1Var.b(new ru1.g(null));
                r1Var.o();
                r1Var.f198589c.k(-2, false);
                m2.j("MicroMsg.emoji.PayOrDownloadComponent", "Pay Intercept, TeenModeEnable, ProductId:%s, WeCoinNum:%s", str, Integer.valueOf(i17));
                return;
            }
            if ((i16 & 512) == 512) {
                ru1.h hVar = ru1.i.f349661a;
                if (hVar.a()) {
                    hVar.e(true);
                    hVar.b(this.f92214d).A();
                    return;
                }
                m2.j("MicroMsg.emoji.PayOrDownloadComponent", "onProductClick:productId %s, wecoinNum %s, currency %s", str, Integer.valueOf(i17), str4);
                ru1.i.a(this.f92214d, str, str4, i17, str3, str2);
                hVar.e(true);
                this.f92212b = true;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12066, 2, Integer.valueOf(this.f92216f), "", str, 0L, "", Integer.valueOf(EmojiLogic.l(gg0Var.D)), Integer.valueOf(EmojiLogic.n(gg0Var.D)), EmojiLogic.m(gg0Var.D));
                return;
            }
            Intent intent3 = new Intent();
            intent3.putExtra("key_product_id", str);
            m2.j("MicroMsg.emoji.PayOrDownloadComponent", "onProductClick: price %s, currency %s", str3, str4);
            if (z17) {
                intent3.putExtra("key_currency_type", str4);
                intent3.putExtra("key_price", str4 + str3);
            } else {
                intent3.putExtra("key_currency_type", str4);
                intent3.putExtra("key_price", str3);
            }
            oq4.l.n(this.f92214d, "wallet_index", ".ui.WalletIapUI", intent3, 2001);
            this.f92212b = true;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12066, 2, Integer.valueOf(this.f92216f), "", str, 0L, "", Integer.valueOf(EmojiLogic.l(gg0Var.D)), Integer.valueOf(EmojiLogic.n(gg0Var.D)), EmojiLogic.m(gg0Var.D));
            return;
        }
        if (ru1.k.c(gg0Var)) {
            du1.e.f().h();
            return;
        }
        String str6 = gg0Var.f399872e;
        String str7 = gg0Var.f399883s;
        t0 t0Var = this.f92217g;
        if (t0Var != null) {
            t0Var.r(str, null, str2, str6, str7);
        }
        pt1.b bVar3 = this.f92211a;
        if (bVar3 != null) {
            bVar3.r(str, 0);
        }
        m2.j("MicroMsg.emoji.PayOrDownloadComponent", "doScene ExchangeEmotionPackNetScene productId:%s", str);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12066, 0, Integer.valueOf(this.f92216f), "", str, 0L, "", Integer.valueOf(EmojiLogic.l(gg0Var.D)), Integer.valueOf(EmojiLogic.n(gg0Var.D)), EmojiLogic.m(gg0Var.D));
        EmoticonStoreActionStruct emoticonStoreActionStruct = this.f92221k;
        if (emoticonStoreActionStruct != null) {
            emoticonStoreActionStruct.f53306f = 2;
            emoticonStoreActionStruct.u(gg0Var.f399871d);
            this.f92221k.q(this.f92222l ? gg0Var.f399890z : gg0Var.f399888x);
            this.f92221k.p(String.valueOf(cVar.f322228d + 1));
            this.f92221k.r(String.valueOf(EmojiLogic.l(gg0Var.D)));
            this.f92221k.t(String.valueOf(EmojiLogic.n(gg0Var.D)));
            this.f92221k.s(EmojiLogic.m(gg0Var.D));
            this.f92221k.v(iVar.f330612k);
            this.f92221k.k();
        }
    }

    public final void d(String str) {
        if (TextUtils.isEmpty(str)) {
            str = a(R.string.bx8);
        }
        e1.s(this.f92214d, str, "", new r0(this));
    }
}
