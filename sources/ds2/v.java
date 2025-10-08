package ds2;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class v {

    /* renamed from: a */
    public static final v f215831a = new v();

    public final qn4.c a(String str, String str2, int i16, String str3, String str4, int i17, String str5) {
        bn4.b bVar = new bn4.b();
        int i18 = bVar.f437858d;
        bVar.set(i18 + 6, 97);
        bVar.set(i18 + 2, str == null ? "" : str);
        bVar.set(i18 + 3, str2 == null ? "" : str2);
        String str6 = str3 == null ? "" : str3;
        int i19 = bVar.f17155e;
        bVar.set(i19 + 14, str6);
        ym4.d dVar = new ym4.d();
        dVar.t(i16);
        if (str == null) {
            str = "";
        }
        dVar.u(str);
        if (str2 == null) {
            str2 = "";
        }
        dVar.m(str2);
        dVar.p(i17);
        if (str3 == null) {
            str3 = "";
        }
        dVar.o(str3);
        if (str4 == null) {
            str4 = "";
        }
        dVar.r(str4);
        if (str5 == null) {
            str5 = "";
        }
        dVar.s(str5);
        bVar.set(i19 + 21, dVar);
        qn4.c cVar = new qn4.c();
        cVar.r(bVar);
        return cVar;
    }

    public final qn4.c b(String str, String str2, String str3, String str4, String str5, HashMap params) {
        kotlin.jvm.internal.o.g(params, "params");
        qn4.c cVar = new qn4.c();
        bn4.b bVar = new bn4.b();
        en4.c cVar2 = new en4.c();
        en4.d dVar = new en4.d();
        dVar.s(str);
        dVar.r(str2);
        dVar.u(str3);
        dVar.w(str4);
        dVar.t(str5);
        cVar2.m(dVar);
        bVar.set(bVar.f17155e + 39, cVar2);
        fn4.d dVar2 = new fn4.d();
        String str6 = (String) params.get("liteapp_appId");
        if (str6 == null) {
            str6 = "";
        }
        dVar2.set(dVar2.f437858d + 0, str6);
        String str7 = (String) params.get("liteapp_path");
        if (str7 == null) {
            str7 = "";
        }
        dVar2.A(str7);
        String str8 = (String) params.get("liteapp_query");
        if (str8 == null) {
            str8 = "";
        }
        dVar2.B(str8);
        String str9 = (String) params.get("liteapp_minVersion");
        dVar2.z(str9 != null ? str9 : "");
        cVar.t(dVar2);
        cVar.r(bVar);
        return cVar;
    }

    public final qn4.c c(HashMap params) {
        kotlin.jvm.internal.o.g(params, "params");
        qn4.c cVar = new qn4.c();
        fn4.d dVar = new fn4.d();
        String str = (String) params.get("appId");
        if (str == null) {
            str = "";
        }
        dVar.set(dVar.f437858d + 0, str);
        String str2 = (String) params.get(ConstantsKinda.INTENT_LITEAPP_PATH);
        if (str2 == null) {
            str2 = "";
        }
        dVar.A(str2);
        String str3 = (String) params.get("query");
        if (str3 == null) {
            str3 = "";
        }
        dVar.B(str3);
        String str4 = (String) params.get("minVersion");
        if (str4 == null) {
            str4 = "";
        }
        dVar.z(str4);
        String str5 = (String) params.get("srcId");
        if (str5 == null) {
            str5 = "";
        }
        dVar.D(str5);
        String str6 = (String) params.get(oa.b.SOURCE);
        if (str6 == null) {
            str6 = "";
        }
        dVar.C(str6);
        dVar.E(kotlin.jvm.internal.o.b(params.get("isTransparent"), "1"));
        dVar.y(kotlin.jvm.internal.o.b(params.get("hideIcon"), "1"));
        String str7 = (String) params.get("isGameShareCard");
        if (str7 == null) {
            str7 = "";
        }
        dVar.x(str7);
        dVar.w(kotlin.jvm.internal.o.b(params.get("forbidForward"), "1"));
        cVar.t(dVar);
        fn4.b bVar = new fn4.b();
        bVar.t((String) params.get("bizData"));
        bVar.y((String) params.get(DownloadInfo.PRIORITY));
        bVar.x((String) params.get("gameShareId"));
        bVar.w((String) params.get("gameShareData"));
        bVar.z((String) params.get("isVideo"));
        bVar.u((String) params.get("duration"));
        cVar.s(bVar);
        bn4.b bVar2 = new bn4.b();
        String str8 = (String) params.get("srcId");
        if (str8 == null) {
            str8 = "";
        }
        int i16 = bVar2.f437858d;
        bVar2.set(i16 + 0, str8);
        String str9 = (String) params.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (str9 == null) {
            str9 = "";
        }
        bVar2.set(i16 + 2, str9);
        String str10 = (String) params.get("url");
        if (str10 == null) {
            str10 = "";
        }
        bVar2.set(i16 + 9, str10);
        String str11 = (String) params.get("desc");
        if (str11 == null) {
            str11 = "";
        }
        bVar2.set(i16 + 3, str11);
        String str12 = (String) params.get("img_url");
        if (str12 == null) {
            str12 = "";
        }
        int i17 = bVar2.f17155e;
        bVar2.set(i17 + 14, str12);
        String str13 = (String) params.get("srcUserName");
        if (str13 == null) {
            str13 = "";
        }
        bVar2.set(i17 + 11, str13);
        String str14 = (String) params.get("srcDisplayname");
        if (str14 == null) {
            str14 = "";
        }
        bVar2.set(i17 + 12, str14);
        bVar2.set(i16 + 6, 68);
        fn4.c cVar2 = new fn4.c();
        String str15 = (String) params.get("imageConf");
        if (str15 == null) {
            str15 = "";
        }
        cVar2.w(str15);
        cVar2.x(fn4.a.a((String) params.get("oldImageInfo")));
        String str16 = (String) params.get("transformedThumbUrl");
        cVar2.y(str16 != null ? str16 : "");
        bVar2.set(i17 + 62, cVar2);
        cVar.r(bVar2);
        return cVar;
    }

    public final qn4.c d(HashMap params) {
        kotlin.jvm.internal.o.g(params, "params");
        bn4.b bVar = new bn4.b();
        String str = (String) params.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (str == null) {
            str = "";
        }
        int i16 = bVar.f437858d;
        bVar.set(i16 + 2, str);
        String str2 = (String) params.get("url");
        if (str2 == null) {
            str2 = "";
        }
        bVar.set(i16 + 9, str2);
        String str3 = (String) params.get("desc");
        if (str3 == null) {
            str3 = "";
        }
        bVar.set(i16 + 3, str3);
        String str4 = (String) params.get("img_url");
        if (str4 == null) {
            str4 = "";
        }
        int i17 = bVar.f17155e;
        bVar.set(i17 + 14, str4);
        String str5 = (String) params.get("srcUserName");
        if (str5 == null) {
            str5 = "";
        }
        bVar.set(i17 + 11, str5);
        String str6 = (String) params.get("srcDisplayname");
        if (str6 == null) {
            str6 = "";
        }
        bVar.set(i17 + 12, str6);
        String str7 = (String) params.get("appId");
        if (str7 == null) {
            str7 = "";
        }
        bVar.set(i16 + 0, str7);
        bVar.set(i16 + 6, 5);
        ym4.f fVar = new ym4.f();
        fVar.A(x8.D1((String) params.get("item_show_type"), -1));
        fVar.B(x8.D1((String) params.get("picCount"), 0));
        fVar.x(x8.B1((String) params.get("coverPicWidth")));
        fVar.u(x8.B1((String) params.get("coverPicHeight")));
        String str8 = (String) params.get("coverPicImageUrl");
        fVar.w(str8 != null ? str8 : "");
        String str9 = (String) params.get("isfindercontact");
        if (str9 == null) {
            str9 = "0";
        }
        fVar.z(str9);
        fVar.y(x8.D1((String) params.get("duration"), -1));
        bVar.set(i17 + 25, fVar);
        qn4.c cVar = new qn4.c();
        cVar.r(bVar);
        return cVar;
    }
}
