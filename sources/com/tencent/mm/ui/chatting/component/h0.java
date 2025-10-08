package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class h0 extends a implements ym.e {

    /* renamed from: e */
    public String f187462e = "";

    /* renamed from: f */
    public String f187463f = "";

    @Override // ym.d
    public void c0(String str, String str2) throws Resources.NotFoundException {
        Collection collectionI0;
        String strR;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AtSomeoneCopyComponent", "force return due to talker is empty", null);
            return;
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (!i0() || com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2) || com.tencent.mm.sdk.platformtools.x8.K0(this.f187463f) || com.tencent.mm.sdk.platformtools.x8.K0(this.f187462e)) {
            return;
        }
        String strA = com.tencent.mm.sdk.platformtools.z2.a(str2.concat(str));
        kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
        if (!kotlin.jvm.internal.o.b(strA, this.f187463f)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AtSomeoneCopyComponent", "force return due to different key", null);
            return;
        }
        List listE = new wk5.t(",").e(this.f187462e, 0);
        if (listE.isEmpty()) {
            collectionI0 = ph5.p0.f327427d;
        } else {
            ListIterator listIterator = listE.listIterator(listE.size());
            while (listIterator.hasPrevious()) {
                if (!(((String) listIterator.previous()).length() == 0)) {
                    collectionI0 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                    break;
                }
            }
            collectionI0 = ph5.p0.f327427d;
        }
        String[] strArr = (String[]) collectionI0.toArray(new String[0]);
        com.tencent.mm.storage.e2 e2VarG0 = ((com.tencent.mm.storage.f2) nt0.n8.b().m()).G0(this.f186947d.v());
        for (String str3 : strArr) {
            if (!kotlin.jvm.internal.o.b(str3, "notify@all")) {
                strR = nt0.b2.r(e2VarG0, str3, false);
                kotlin.jvm.internal.o.f(strR, "getRoomAtSomeShowName(...)");
            } else if (e2VarG0.S0()) {
                strR = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.a6j, "");
                kotlin.jvm.internal.o.f(strR, "getString(...)");
            }
            if (strR.length() > 0) {
                ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e.q(str, str3, strR);
            }
        }
    }

    @Override // ym.d
    public void h0(String str, long j16, CharSequence charSequence) {
        Map mapC;
        String string;
        com.tencent.mm.storage.i8 i8VarN = sn0.g0.U0.n(str, j16);
        if (i8VarN == null) {
            return;
        }
        String str2 = i8VarN.G;
        int i16 = nt0.s9.f314453a;
        String str3 = (com.tencent.mm.sdk.platformtools.x8.K0(str2) || (mapC = com.tencent.mm.sdk.platformtools.da.c(str2, "msgsource", null)) == null) ? null : (String) mapC.get(".msgsource.atuserlist");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            return;
        }
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        kotlin.jvm.internal.o.d(str3);
        String strV = this.f186947d.v();
        if (i0() && !com.tencent.mm.sdk.platformtools.x8.K0(strV)) {
            String strA = com.tencent.mm.sdk.platformtools.z2.a(string.concat(strV));
            kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
            if (com.tencent.mm.sdk.platformtools.x8.K0(strA)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AtSomeoneCopyComponent", "return due to copy key is empty!", null);
                return;
            }
            if (str3.length() == 0) {
                this.f187462e = "";
                this.f187463f = "";
            } else {
                this.f187462e = str3;
                this.f187463f = strA;
            }
        }
    }

    public final boolean i0() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_chatroom_at_info_copy_enable_android, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AtSomeoneCopyComponent", "get expt:" + zNa, null);
        return zNa;
    }
}
