package mq4;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public String f306270a;

    /* renamed from: c, reason: collision with root package name */
    public String f306272c;

    /* renamed from: d, reason: collision with root package name */
    public String f306273d;

    /* renamed from: e, reason: collision with root package name */
    public String f306274e;

    /* renamed from: f, reason: collision with root package name */
    public String f306275f;

    /* renamed from: h, reason: collision with root package name */
    public String f306277h;

    /* renamed from: i, reason: collision with root package name */
    public String f306278i;

    /* renamed from: j, reason: collision with root package name */
    public String f306279j;

    /* renamed from: k, reason: collision with root package name */
    public String f306280k;

    /* renamed from: b, reason: collision with root package name */
    public int f306271b = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f306276g = false;

    /* renamed from: l, reason: collision with root package name */
    public final List f306281l = new ArrayList();

    public static u a(String str) {
        Map mapC = da.c(str, "msg", null);
        u uVar = new u();
        if (mapC == null) {
            m2.j("WXPayTemplateMsgContent", "values map is null.", null);
            return uVar;
        }
        String str2 = (String) mapC.get(".msg.fromusername");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        uVar.f306270a = str2;
        int iO = x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_show_type"), 0);
        uVar.f306271b = iO;
        if (iO != 0) {
            String str3 = (String) mapC.get(".msg.appmsg.mmreader.template_header.display_name");
            if (str3 == null) {
                str3 = "";
            }
            uVar.f306273d = str3;
            String str4 = (String) mapC.get(".msg.appmsg.mmreader.template_header.title");
            if (str4 == null) {
                str4 = "";
            }
            uVar.f306274e = str4;
            String str5 = (String) mapC.get(".msg.appmsg.mmreader.template_header.first_data");
            if (str5 == null) {
                str5 = "";
            }
            uVar.f306275f = str5;
            String str6 = (String) mapC.get(".msg.appmsg.mmreader.template_header.icon_url");
            if (str6 == null) {
                str6 = "";
            }
            uVar.f306277h = str6;
            String str7 = (String) mapC.get(".msg.appmsg.mmreader.template_header.hide_title");
            if (str7 == null) {
                str7 = "";
            }
            if ("1".equals(str7)) {
                uVar.f306276g = true;
            }
            String str8 = (String) mapC.get(".msg.appmsg.mmreader.template_detail.line_content.topline.key.word");
            String str9 = (String) mapC.get(".msg.appmsg.mmreader.template_detail.line_content.topline.value.word");
            boolean zK0 = x8.K0(str9);
            List list = uVar.f306281l;
            if (!zK0) {
                String str10 = (String) mapC.get(".msg.appmsg.mmreader.template_detail.line_content.topline.value.strikethrough_word");
                if (str10 == null) {
                    str10 = "";
                }
                uVar.f306278i = str10;
                t tVar = new t();
                if (str8 == null) {
                    str8 = "";
                }
                tVar.f306267a = str8;
                if (str9 == null) {
                    str9 = "";
                }
                tVar.f306268b = str9;
                tVar.f306269c = true;
                ((ArrayList) list).add(tVar);
            }
            String str11 = (String) mapC.get(".msg.appmsg.mmreader.template_detail.middle_tips_with_background.text");
            if (str11 == null) {
                str11 = "";
            }
            uVar.f306279j = str11;
            String str12 = (String) mapC.get(".msg.appmsg.mmreader.template_detail.pay_recepit_middle_tips_word");
            if (str12 == null) {
                str12 = "";
            }
            uVar.f306280k = str12;
            int i16 = 0;
            while (true) {
                if (i16 >= 100) {
                    break;
                }
                String str13 = ".msg.appmsg.mmreader.template_detail.line_content.lines.line";
                if (i16 != 0) {
                    str13 = ".msg.appmsg.mmreader.template_detail.line_content.lines.line" + i16;
                }
                String str14 = (String) mapC.get(str13 + ".value.word");
                String str15 = (String) mapC.get(str13 + ".key.word");
                if (x8.K0(str14) && x8.K0(str15)) {
                    m2.j("WXPayTemplateMsgContent", "visit lines: lines count=%d", Integer.valueOf(i16));
                    break;
                }
                t tVar2 = new t();
                if (str14 == null) {
                    str14 = "";
                }
                tVar2.f306268b = str14;
                if (str15 == null) {
                    str15 = "";
                }
                tVar2.f306267a = str15;
                x8.O((String) mapC.get(str13 + ".key.hide"), 0);
                ((ArrayList) list).add(tVar2);
                i16++;
            }
        } else {
            uVar.f306276g = false;
            String str16 = (String) mapC.get(".msg.appmsg.mmreader.category.item.title");
            if (str16 == null) {
                str16 = "";
            }
            uVar.f306274e = str16;
            String str17 = (String) mapC.get(".msg.appmsg.mmreader.category.item.digest");
            uVar.f306272c = str17 != null ? str17 : "";
        }
        return uVar;
    }
}
