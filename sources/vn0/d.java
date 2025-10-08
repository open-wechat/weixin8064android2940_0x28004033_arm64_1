package vn0;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public String f385002a;

    /* renamed from: b, reason: collision with root package name */
    public String f385003b;

    /* renamed from: c, reason: collision with root package name */
    public String f385004c;

    /* renamed from: d, reason: collision with root package name */
    public String f385005d;

    /* renamed from: e, reason: collision with root package name */
    public String f385006e;

    /* renamed from: f, reason: collision with root package name */
    public String f385007f;

    /* renamed from: g, reason: collision with root package name */
    public int f385008g;

    /* renamed from: h, reason: collision with root package name */
    public String f385009h;

    /* renamed from: i, reason: collision with root package name */
    public int f385010i;

    /* renamed from: j, reason: collision with root package name */
    public int f385011j;

    public static d a(String str) {
        Map mapC = da.c(str, "sysmsg", null);
        d dVar = new d();
        if (mapC == null) {
            return dVar;
        }
        dVar.f385003b = (String) mapC.get(".sysmsg.subscribesysmsg.content_template.template");
        String str2 = (String) mapC.get(".sysmsg.subscribesysmsg.content_template.link_list.link.title");
        dVar.f385004c = str2;
        dVar.f385002a = dVar.f385003b.replace("$wxaapp_view$", str2);
        dVar.f385005d = (String) mapC.get(".sysmsg.subscribesysmsg.content_template.link_list.link.appid");
        boolean z16 = x8.f182599a;
        dVar.f385006e = (String) mapC.get(".sysmsg.subscribesysmsg.content_template.link_list.link.username");
        dVar.f385007f = (String) mapC.get(".sysmsg.subscribesysmsg.content_template.link_list.link.path");
        dVar.f385008g = x8.O((String) mapC.get(".sysmsg.subscribesysmsg.content_template.link_list.link.type"), 0);
        dVar.f385009h = (String) mapC.get(".sysmsg.subscribesysmsg.content_template.link_list.link.share_key");
        dVar.f385010i = x8.O((String) mapC.get(".sysmsg.subscribesysmsg.content_template.link_list.link.forbids"), 0);
        dVar.f385011j = x8.O((String) mapC.get(".sysmsg.subscribesysmsg.content_template.link_list.link.wxaapp_type"), 1);
        x8.O((String) mapC.get(".sysmsg.subscribesysmsg.content_template.link_list.link.updatable_msg_type"), 0);
        return dVar;
    }
}
