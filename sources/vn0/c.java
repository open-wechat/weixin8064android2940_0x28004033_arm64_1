package vn0;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public int f384992a;

    /* renamed from: b, reason: collision with root package name */
    public String f384993b;

    /* renamed from: c, reason: collision with root package name */
    public String f384994c;

    /* renamed from: d, reason: collision with root package name */
    public String f384995d;

    /* renamed from: e, reason: collision with root package name */
    public String f384996e;

    /* renamed from: f, reason: collision with root package name */
    public int f384997f;

    /* renamed from: g, reason: collision with root package name */
    public int f384998g;

    /* renamed from: h, reason: collision with root package name */
    public String f384999h;

    /* renamed from: i, reason: collision with root package name */
    public final List f385000i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public String f385001j;

    public static c a(String str) {
        Map mapC = da.c(str, "msg", null);
        c cVar = new c();
        if (mapC == null) {
            m2.j("TemplateMsgContent", "values map is null.", null);
            return cVar;
        }
        cVar.f384992a = x8.O((String) mapC.get(".msg.appmsg.mmreader.category.item.template_op_type"), -1);
        String str2 = (String) mapC.get(".msg.fromusername");
        if (str2 == null) {
            str2 = "";
        }
        cVar.f384993b = str2;
        cVar.f384994c = (String) mapC.get(".msg.appmsg.mmreader.category.item.title");
        cVar.f384997f = x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_show_type"), 0);
        cVar.f384995d = (String) mapC.get(".msg.appmsg.template_id");
        cVar.f384996e = (String) mapC.get(".msg.appmsg.mmreader.category.item.weapp_username");
        cVar.f384998g = x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.new_tmpl_type"), -1);
        cVar.f384999h = (String) mapC.get(".msg.appmsg.mmreader.category.item.digest");
        cVar.f385001j = (String) mapC.get(".msg.appmsg.mmreader.template_detail.message_folder_id");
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
                m2.j("TemplateMsgContent", "visit lines: lines count=%d", Integer.valueOf(i16));
                break;
            }
            b bVar = new b();
            bVar.f384991b = str4;
            if (str5 == null) {
                str5 = "";
            }
            bVar.f384990a = str5;
            x8.O((String) mapC.get(str3 + ".key.hide"), 0);
            ((ArrayList) cVar.f385000i).add(bVar);
            i16++;
        }
        return cVar;
    }
}
