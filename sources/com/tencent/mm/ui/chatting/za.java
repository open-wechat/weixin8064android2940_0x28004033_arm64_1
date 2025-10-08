package com.tencent.mm.ui.chatting;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* loaded from: classes7.dex */
public class za {

    /* renamed from: e */
    public static final String f193348e;

    /* renamed from: f */
    public static final char[] f193349f;

    /* renamed from: g */
    public static final String[] f193350g;

    /* renamed from: a */
    public final Context f193351a;

    /* renamed from: c */
    public final com.tencent.mm.storage.d3 f193353c;

    /* renamed from: b */
    public String f193352b = null;

    /* renamed from: d */
    public float f193354d = 1.0f;

    static {
        String str;
        StringBuilder sb6 = new StringBuilder("<img id=\"%s\" src=\"%s\" height=\"100\" onclick=\"");
        com.tencent.mm.sdk.platformtools.m6 m6Var = com.tencent.mm.pluginsdk.ui.tools.z8.f181549a;
        if (com.tencent.mm.sdk.platformtools.x8.K0("weixin://img_onclick/") || com.tencent.mm.sdk.platformtools.x8.K0("this.id + '@@' + this.src")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUtil", "genJsCode fail, invalid argument, scheme = %s, jsCode = %s", "weixin://img_onclick/", "this.id + '@@' + this.src");
            str = null;
        } else {
            str = "document.getElementById('_edw_iframe_').src = 'weixin://img_onclick/' + this.id + '@@' + this.src";
        }
        sb6.append(str);
        sb6.append("\"></img>");
        f193348e = sb6.toString();
        f193349f = new char[]{'<', '>', '\"', '\'', '&', '\n'};
        f193350g = new String[]{"&lt;", "&gt;", "&quot;", "&apos;", "&amp;", "<br />"};
    }

    public za(Context context, List list, com.tencent.mm.storage.d3 d3Var) {
        this.f193353c = null;
        this.f193351a = context;
        this.f193353c = d3Var;
    }

    public static String b(String str) {
        if (str == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i16 = 0; i16 < length; i16++) {
            char cCharAt = str.charAt(i16);
            char[] cArr = f193349f;
            boolean z16 = true;
            int length2 = cArr.length - 1;
            while (true) {
                if (length2 < 0) {
                    break;
                }
                if (cArr[length2] == cCharAt) {
                    stringBuffer.append(f193350g[length2]);
                    z16 = false;
                    break;
                }
                length2--;
            }
            if (z16) {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    public final String a(com.tencent.mm.storage.i8 i8Var) {
        String strC;
        if (com.tencent.mm.storage.d3.E4(this.f193353c.h1())) {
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QQMailHistoryExporter", "isSend", null);
            strC = nt0.w1.m();
        }
        return "" + strC + "  " + new SimpleDateFormat("HH:mm").format(new Date(i8Var.getCreateTime()));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x0278  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String c(com.tencent.mm.storage.i8 r22) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.za.c(com.tencent.mm.storage.i8):java.lang.String");
    }
}
