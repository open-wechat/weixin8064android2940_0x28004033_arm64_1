package com.tencent.mm.plugin.profile;

import com.tencent.mm.R;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.q6;
import com.tencent.mm.storage.t6;
import kotlinx.coroutines.p1;
import nt0.g9;
import nt0.kc;
import nt0.n8;
import yy0.t1;

/* loaded from: classes7.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f145502d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f145503e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f145504f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f145505g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f145506h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f145507i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f145508m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f145509n;

    public v0(String str, int i16, String str2, String str3, String str4, String str5, int i17, boolean z16) {
        this.f145502d = str;
        this.f145503e = i16;
        this.f145504f = str2;
        this.f145505g = str3;
        this.f145506h = str4;
        this.f145507i = str5;
        this.f145508m = i17;
        this.f145509n = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        t6 t6VarD1;
        String strH1;
        String strQ0;
        d3 d3Var;
        String strH12;
        q6 q6VarG0;
        boolean z16 = this.f145509n;
        String str2 = this.f145507i;
        String str3 = this.f145506h;
        String str4 = this.f145505g;
        String str5 = this.f145502d;
        try {
            d3 d3VarN = ((o3) n8.b().r()).n(str5, true);
            if (d3VarN.u2()) {
                m2.j("MicroMsg.ProfileUtils", "createSendMessage, iscontact, contactTmp.getUsername() = %s, contactTmp.getEncryptUsername() = %s.", d3VarN.h1(), d3VarN.Q0());
                w0.e(d3VarN.h1(), d3VarN.Q0());
            }
            d3 d3VarN2 = ((o3) n8.b().r()).n(str5, true);
            String strQ02 = d3VarN2.Q0();
            String str6 = d3VarN2.f248426y1;
            int i16 = this.f145503e;
            if ((i16 == 2 || i16 == 3) && (t6VarD1 = yv0.w.da().d1(str5)) != null) {
                strH1 = t6VarD1.field_talker;
                strQ0 = t6VarD1.field_encryptTalker;
            } else {
                strQ0 = strQ02;
                strH1 = str5;
            }
            if (i16 == 1) {
                if (!t1.b(d3VarN2.Q0()) && d3VarN2.Q0().equals(str5) && (q6VarG0 = yv0.w.aa().G0(d3VarN2.Q0())) != null && !t1.b(q6VarG0.field_talker) && !q6VarG0.field_talker.equals(str5)) {
                    strH1 = q6VarG0.field_talker;
                }
                strQ0 = d3VarN2.Q0();
            }
            if (t1.b(str6)) {
                t6 t6VarD12 = yv0.w.da().d1(strH1);
                if (t6VarD12 != null) {
                    d3Var = d3VarN2;
                    if (!t1.b(t6VarD12.field_msgContent)) {
                        h8 h8VarIa = ((k8) n8.b().v()).Ia(t6VarD12.field_msgContent);
                        if (!t1.b(h8VarIa.f183454t)) {
                            str6 = h8VarIa.f183454t;
                            m2.j("MicroMsg.ProfileUtils", "lastRecvFMsg, antiSpamTicket = %s.", str6);
                        }
                    }
                } else {
                    d3Var = d3VarN2;
                }
            } else {
                d3Var = d3VarN2;
                m2.j("MicroMsg.ProfileUtils", "contact, antiSpamTicket = %s.", str6);
            }
            String str7 = this.f145504f;
            if (1 == i16 && x8.K0(str7)) {
                String string = a3.f181960a.getString(R.string.hbd);
                m2.j("MicroMsg.ProfileUtils", "reset verifyContentTmp", null);
                str7 = string;
            }
            str = "exception in createSendMessage : ";
            try {
                m2.j("MicroMsg.ProfileUtils", "createSendMessage, before change username talker = %s, talkerAddBySayHi = %s, targetTalker = %s. url:%s aeskey:%s fileId:%s", str5, str5, strH1, str4, str3, str2);
                d3 d3VarN3 = ((o3) n8.b().r()).n(str5, true);
                if (d3VarN3.u2()) {
                    strH12 = d3VarN3.h1();
                    strH1 = d3VarN3.h1();
                    m2.j("MicroMsg.ProfileUtils", "createSendMessage, iscontact.", null);
                    d3Var = d3VarN3;
                } else {
                    strH12 = str5;
                }
                m2.j("MicroMsg.ProfileUtils", "createSendMessage, after change username talker = %s, talkerAddBySayHi = %s, targetTalker = %s.", strH12, str5, strH1);
                String str8 = String.format("<msg fromusername=\"%s\" encryptusername=\"%s\" fromnickname=\"%s\" content=\"%s\" scene=\"%s\" ticket=\"%s\"><images><image aeskey=\"%s\" url=\"%s\" fileid=\"%s\"/></images></msg>", strH1, strQ0, x8.p(d3Var.k2()), x8.p(str7), Integer.valueOf(this.f145508m), str6, str3, ym5.k.c(str4), str2);
                m2.j("MicroMsg.ProfileUtils", "createSendMessage, change username talker = %s, talkerAddBySayHi = %s, targetTalker = %s.", strH12, str5, strH1);
                t6 t6Var = new t6();
                t6Var.field_createTime = g9.m(strH12, kc.c() / 1000);
                t6Var.field_isSend = 1;
                t6Var.field_msgContent = str8;
                t6Var.field_talker = strH1;
                t6Var.field_encryptTalker = strQ0;
                t6Var.field_type = i16;
                yv0.w.da().x0(t6Var);
                boolean zInsert = yv0.w.da().insert(t6Var);
                h8 h8VarF = h8.f(t6Var.field_msgContent);
                m2.j("MicroMsg.ProfileUtils", "FMessageConversationStorage createSendMessage, insert fmsg, ret = %s, lastRecvFmsg  = %s, verify = %s, Content = %s, DisplayName = %s, fMessageMsgInfoType = %s, fmsgInfo.field_createTime = %s, sytime = %s\uff0c xmlContent = %s.", Boolean.valueOf(zInsert), "", h8VarF, h8VarF.f183440f, h8VarF.b(), Integer.valueOf(i16), Long.valueOf(t6Var.field_createTime), Long.valueOf(System.currentTimeMillis() / 1000), str8);
                d3 d3VarN4 = ((o3) n8.b().r()).n(strH12, true);
                m2.j("MicroMsg.ProfileUtils", "isContactBeforeSendVerify = %s, contact1.isContact() = %s", Boolean.valueOf(z16), Boolean.valueOf(d3VarN4.u2()));
                if (d3VarN4.u2()) {
                    m2.j("MicroMsg.ProfileUtils", "createSendMessage, iscontact, contactTmp.getUsername() = %s, contactTmp.getEncryptUsername() = %s.", d3VarN4.h1(), d3VarN.Q0());
                    w0.e(d3VarN4.h1(), d3VarN4.Q0());
                    String strH13 = d3VarN4.h1();
                    if (strH13 == null) {
                        return;
                    }
                    m2.j("MicroMsg.ProfileUtilsKt", "tryToAddSayHiMsg called with: userName = ".concat(strH13), null);
                    LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
                    if (lifecycleScope != null) {
                        kotlinx.coroutines.l.d(lifecycleScope, p1.f293214a, null, new f1(strH13, t6Var, z16, null), 2, null);
                    }
                }
            } catch (Exception e16) {
                e = e16;
                m2.e("MicroMsg.ProfileUtils", str + e.getMessage(), null);
            }
        } catch (Exception e17) {
            e = e17;
            str = "exception in createSendMessage : ";
        }
    }
}
