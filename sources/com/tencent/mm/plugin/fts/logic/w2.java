package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class w2 {

    /* renamed from: a, reason: collision with root package name */
    public String f129483a;

    /* renamed from: b, reason: collision with root package name */
    public String f129484b;

    /* renamed from: c, reason: collision with root package name */
    public final List f129485c = new ArrayList();

    public static w2 a(String str) {
        Map mapC = da.c(str, "msg", null);
        w2 w2Var = new w2();
        if (mapC == null) {
            com.tencent.mm.sdk.platformtools.m2.j("TemplateMsgContent", "values map is null.", null);
            return w2Var;
        }
        String str2 = (String) mapC.get(".msg.fromusername");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        w2Var.f129483a = str2;
        w2Var.f129484b = (String) mapC.get(".msg.appmsg.mmreader.category.item.title");
        int i16 = 0;
        while (true) {
            if (i16 >= 100) {
                break;
            }
            String str3 = ".msg.appmsg.mmreader.template_detail.line_content.lines.line";
            if (i16 != 0) {
                str3 = ".msg.appmsg.mmreader.template_detail.line_content.lines.line" + i16;
            }
            String str4 = (String) mapC.get(str3 + ".value.word");
            String str5 = (String) mapC.get(str3 + ".key.word");
            if (x8.K0(str4) && x8.K0(str5)) {
                com.tencent.mm.sdk.platformtools.m2.j("TemplateMsgContent", "visit lines: lines count=%d", Integer.valueOf(i16));
                break;
            }
            v2 v2Var = new v2();
            v2Var.f129478a = str4;
            x8.O((String) mapC.get(str3 + ".key.hide"), 0);
            ((ArrayList) w2Var.f129485c).add(v2Var);
            i16++;
        }
        return w2Var;
    }
}
