package v14;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import wq4.l26;
import wq4.o16;
import wq4.r95;
import wq4.x16;

/* loaded from: classes4.dex */
public final class g0 {
    public g0(kotlin.jvm.internal.i iVar) {
    }

    public final l26 a(String xml) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        kotlin.jvm.internal.o.g(xml, "xml");
        Map mapC = da.c(xml, "StoryObject", null);
        if (mapC == null) {
            return null;
        }
        l26 l26Var = new l26();
        o16 o16Var = new o16();
        r95 r95Var = new r95();
        r95Var.f408896e = 0.0f;
        r95Var.f408895d = 0.0f;
        l26Var.f403695g = r95Var;
        l26Var.f403696h = o16Var;
        l26Var.f403692d = "";
        l26Var.f403694f = 0;
        String str12 = (String) mapC.get(".StoryObject.id");
        if (str12 == null) {
            str12 = "";
        }
        l26Var.f403692d = str12;
        String str13 = (String) mapC.get(".StoryObject.username");
        if (str13 == null) {
            str13 = "";
        }
        l26Var.f403693e = str13;
        l26Var.f403694f = x8.O((String) mapC.get(".StoryObject.createTime"), 0);
        l26Var.f403699n = x8.O((String) mapC.get(".StoryObject.scope"), 0);
        r95 r95Var2 = new r95();
        r95Var2.f408895d = 0.0f;
        r95Var2.f408896e = 0.0f;
        r95Var2.f408897f = "";
        r95Var2.f408903o = 0;
        r95Var2.f408900i = "";
        r95Var2.f408901m = 0;
        r95Var2.f408899h = "";
        r95Var2.f408898g = "";
        r95Var2.f408904p = 1;
        r95Var2.f408909u = "";
        r95Var2.f408910v = "";
        l26Var.f403695g = r95Var2;
        if (l26Var.f403696h == null) {
            l26Var.f403696h = new o16();
        }
        o16 o16Var2 = l26Var.f403696h;
        String str14 = (String) mapC.get("contTitle");
        if (str14 == null) {
            str14 = "";
        }
        o16Var2.f406186d = str14;
        int i16 = 0;
        while (true) {
            if (i16 != 0) {
                str = ".StoryObject.ContentObject.mediaList.media" + i16 + ".id";
                str2 = ".StoryObject.ContentObject.mediaList.media" + i16 + ".type";
                str3 = ".StoryObject.ContentObject.mediaList.media" + i16 + ".url";
                str4 = ".StoryObject.ContentObject.mediaList.media" + i16 + ".url.$videomd5";
                str5 = ".StoryObject.ContentObject.mediaList.media" + i16 + ".thumb";
                str6 = ".StoryObject.ContentObject.mediaList.media" + i16 + ".url.$type";
                str7 = ".StoryObject.ContentObject.mediaList.media" + i16 + ".thumb.$type";
                str8 = ".StoryObject.ContentObject.mediaList.media" + i16 + ".subType";
                str9 = ".StoryObject.ContentObject.mediaList.media" + i16 + ".userData";
                str10 = ".StoryObject.ContentObject.mediaList.media" + i16 + ".url.$md5";
                str11 = ".StoryObject.ContentObject.mediaList.media" + i16 + ".duration";
            } else {
                str = ".StoryObject.ContentObject.mediaList.media.id";
                str2 = ".StoryObject.ContentObject.mediaList.media.type";
                str3 = ".StoryObject.ContentObject.mediaList.media.url";
                str4 = ".StoryObject.ContentObject.mediaList.media.url.$videomd5";
                str5 = ".StoryObject.ContentObject.mediaList.media.thumb";
                str6 = ".StoryObject.ContentObject.mediaList.media.url.$type";
                str7 = ".StoryObject.ContentObject.mediaList.media.thumb.$type";
                str8 = ".StoryObject.ContentObject.mediaList.media.subType";
                str9 = ".StoryObject.ContentObject.mediaList.media.userData";
                str10 = ".StoryObject.ContentObject.mediaList.media.url.$md5";
                str11 = ".StoryObject.ContentObject.mediaList.media.duration";
            }
            String str15 = (String) mapC.get(str);
            String str16 = (String) mapC.get(str2);
            if (str16 == null) {
                str16 = "";
            }
            String str17 = (String) mapC.get(str3);
            if (str17 == null) {
                str17 = "";
            }
            String str18 = (String) mapC.get(str5);
            if (str18 == null) {
                str18 = "";
            }
            String str19 = (String) mapC.get(str4);
            if (str19 == null) {
                str19 = "";
            }
            String str20 = (String) mapC.get(str6);
            if (str20 == null) {
                str20 = "";
            }
            String str21 = (String) mapC.get(str7);
            if (str21 == null) {
                str21 = "";
            }
            String str22 = (String) mapC.get(str8);
            if (str22 == null) {
                str22 = "";
            }
            String str23 = (String) mapC.get(str10);
            if (str23 == null) {
                str23 = "";
            }
            String str24 = (String) mapC.get(str11);
            if (str24 == null) {
                str24 = "";
            }
            if (str15 == null) {
                return l26Var;
            }
            x16 x16Var = new x16();
            x16Var.f413917d = str15;
            x16Var.f413918e = x8.O(str16, 0);
            x16Var.f413919f = str17;
            x16Var.f413920g = x8.O(str20, 0);
            x16Var.f413921h = str18;
            x16Var.f413922i = x8.O(str21, 0);
            x16Var.f413923m = x8.O(str22, 0);
            x16Var.f413924n = str23;
            x16Var.f413925o = str19;
            x16Var.f413936z = x8.K(str24, 0.0f);
            l26Var.f403696h.f406187e.add(x16Var);
            i16++;
        }
    }
}
