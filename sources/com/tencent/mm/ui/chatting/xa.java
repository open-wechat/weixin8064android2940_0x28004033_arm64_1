package com.tencent.mm.ui.chatting;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* loaded from: classes7.dex */
public class xa {

    /* renamed from: a */
    public final Context f193299a;

    /* renamed from: b */
    public final List f193300b;

    /* renamed from: d */
    public final com.tencent.mm.storage.d3 f193302d;

    /* renamed from: c */
    public String f193301c = null;

    /* renamed from: e */
    public final SimpleDateFormat f193303e = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: f */
    public String f193304f = null;

    /* renamed from: g */
    public final ArrayList f193305g = new ArrayList();

    public xa(Context context, List list, com.tencent.mm.storage.d3 d3Var) {
        this.f193302d = null;
        this.f193299a = context;
        this.f193300b = list;
        this.f193302d = d3Var;
    }

    public final String a(com.tencent.mm.storage.i8 i8Var) {
        String strC;
        if (com.tencent.mm.storage.d3.E4(this.f193302d.h1())) {
            String strJ = i8Var.j();
            int iT = nt0.g9.t(strJ);
            if (iT != -1) {
                String strTrim = strJ.substring(0, iT).trim();
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                strC = nt0.x1.c(strTrim);
            } else {
                strC = null;
            }
        } else {
            String strV0 = i8Var.V0();
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            strC = nt0.x1.c(strV0);
        }
        if (i8Var.J0() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OtherMailHistoryExporter", "isSend", null);
            strC = nt0.w1.m();
        }
        return "" + strC + "  " + new SimpleDateFormat("HH:mm").format(new Date(i8Var.getCreateTime()));
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String b() {
        /*
            Method dump skipped, instructions count: 669
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.xa.b():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String c(com.tencent.mm.storage.i8 r10) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.xa.c(com.tencent.mm.storage.i8):java.lang.String");
    }
}
