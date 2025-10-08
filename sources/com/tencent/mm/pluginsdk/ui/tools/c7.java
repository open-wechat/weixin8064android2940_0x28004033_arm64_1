package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXTextObject;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public abstract class c7 extends a {
    public static void c(int i16, com.tencent.mm.pluginsdk.model.app.m mVar, WXMediaMessage wXMediaMessage, LinkedList linkedList) {
        String str;
        String str2;
        com.tencent.mm.pluginsdk.model.app.m mVar2 = mVar;
        WXMediaMessage wXMediaMessage2 = wXMediaMessage;
        String str3 = rv.f32703b;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String str4 = (String) it.next();
            String str5 = mVar2.field_appId;
            String str6 = mVar2.field_appName;
            boolean zK = mVar.k();
            int type = wXMediaMessage.getType();
            boolean zE4 = com.tencent.mm.storage.d3.E4(str4);
            try {
                String strB = a.b(wXMediaMessage);
                if (strB == null) {
                    strB = "";
                }
                String strB2 = eo.r0.b(strB, str3);
                String strA = a.a(wXMediaMessage);
                if (strA == null) {
                    strA = "";
                }
                String strB3 = eo.r0.b(strA, str3);
                String str7 = wXMediaMessage2.title;
                if (str7 == null) {
                    str7 = "";
                }
                String strB4 = eo.r0.b(str7, str3);
                String str8 = wXMediaMessage2.description;
                if (str8 == null) {
                    str8 = "";
                }
                String strB5 = eo.r0.b(str8, str3);
                str = str3;
                if (wXMediaMessage.getType() == 1) {
                    try {
                        str2 = ((WXTextObject) wXMediaMessage2.mediaObject).text;
                    } catch (UnsupportedEncodingException unused) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareReport", "URLEncoder.encode Error", null);
                        mVar2 = mVar;
                        wXMediaMessage2 = wXMediaMessage;
                        str3 = str;
                    }
                } else {
                    str2 = strB5;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareReport", i16 + "," + str5 + "," + str6 + "," + (zK ? 1 : 0) + "," + type + "," + (zE4 ? 1 : 0) + ",1," + str4 + "," + strB4 + "," + str2 + "," + strB2 + ",,,," + strB3, null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16492, Integer.valueOf(i16), str5, str6, Integer.valueOf(zK ? 1 : 0), Integer.valueOf(type), Integer.valueOf(zE4 ? 1 : 0), 1, str4, strB4, str2, strB2, "", "", "", strB3);
            } catch (UnsupportedEncodingException unused2) {
                str = str3;
            }
            mVar2 = mVar;
            wXMediaMessage2 = wXMediaMessage;
            str3 = str;
        }
    }
}
