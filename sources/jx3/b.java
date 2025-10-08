package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.Map;
import wq4.ea;
import wq4.fa;
import wq4.fk3;
import wq4.i6;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public abstract class b {
    public static s84 a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("fillContentMediaSize", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
        String str2 = str + ".size.$width";
        String str3 = str + ".size.$height";
        String str4 = (String) map.get(str2);
        String str5 = (String) map.get(str3);
        String str6 = (String) map.get(str + ".size.$totalSize");
        s84 s84Var = new s84();
        s84Var.f409682e = 0.0f;
        s84Var.f409681d = 0.0f;
        s84Var.f409683f = 0.0f;
        if (str4 != null) {
            s84Var.f409681d = b(str4);
        }
        if (str5 != null) {
            s84Var.f409682e = b(str5);
        }
        if (str6 != null) {
            s84Var.f409683f = b(str6);
        }
        SnsMethodCalculate.markEndTimeMs("fillContentMediaSize", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
        return s84Var;
    }

    public static float b(String str) {
        SnsMethodCalculate.markStartTimeMs("parserFloat", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
        float fK = 0.0f;
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("parserFloat", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
            return 0.0f;
        }
        try {
            fK = x8.K(str, 0.0f);
        } catch (Exception unused) {
            m2.e("MicroMsg.AlbumBgHelper", "parseFloat error ".concat(str), null);
        }
        SnsMethodCalculate.markEndTimeMs("parserFloat", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
        return fK;
    }

    public static i6 c(String str) {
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
        String str12;
        String str13;
        String string;
        String str14;
        int i16;
        i6 i6Var;
        SnsMethodCalculate.markStartTimeMs("parserFromXml", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
        Map mapC = da.c(str, "albumList", null);
        SnsMethodCalculate.markStartTimeMs("getNewAlbumBG", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
        i6 i6Var2 = new i6();
        SnsMethodCalculate.markEndTimeMs("getNewAlbumBG", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
        if (mapC != null) {
            i6Var2.f401351f = e((String) mapC.get(".albumList.$lang"));
            SnsMethodCalculate.markStartTimeMs("fillAuthor", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
            ea eaVar = new ea();
            eaVar.f398061d = e((String) mapC.get(".albumList.album.author.name"));
            eaVar.f398062e = e((String) mapC.get(".albumList.album.author.title"));
            eaVar.f398064g = e((String) mapC.get(".albumList.album.author.description"));
            eaVar.f398063f = e((String) mapC.get(".albumList.album.author.quote"));
            SnsMethodCalculate.markStartTimeMs("fillAuthorIcon", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
            fa faVar = new fa();
            s84 s84VarA = a(mapC, ".albumList.album.author.icon.media");
            String str15 = (String) mapC.get(".albumList.album.author.icon.media.id");
            String str16 = (String) mapC.get(".albumList.album.author.icon.media.type");
            String str17 = (String) mapC.get(".albumList.album.author.icon.media.title");
            String str18 = (String) mapC.get(".albumList.album.author.icon.media.desc");
            String str19 = (String) mapC.get(".albumList.album.author.icon.media.url");
            String str20 = (String) mapC.get(".albumList.album.author.icon.media.private");
            String str21 = (String) mapC.get(".albumList.album.author.icon.media.thumb");
            str2 = "parserFromXml";
            String str22 = (String) mapC.get(".albumList.album.author.icon.media.url.$type");
            String str23 = (String) mapC.get(".albumList.album.author.icon.media.thumb.$type");
            Map map = mapC;
            q84 q84Var = new q84();
            q84Var.f408099d = e(str15);
            q84Var.f408100e = d(str16);
            q84Var.f408108o = e(str17);
            q84Var.f408101f = e(str18);
            q84Var.f408102g = e(str19);
            q84Var.f408103h = d(str22);
            q84Var.f408104i = e(str21);
            q84Var.f408106m = d(str23);
            q84Var.f408107n = d(str20);
            q84Var.f408109p = s84VarA;
            faVar.f398912d = q84Var;
            SnsMethodCalculate.markEndTimeMs("fillAuthorIcon", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
            eaVar.f398065h = faVar;
            i6Var2.f401349d = eaVar;
            SnsMethodCalculate.markEndTimeMs("fillAuthor", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
            String str24 = "fillGroupList";
            SnsMethodCalculate.markStartTimeMs("fillGroupList", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
            int i17 = 0;
            while (true) {
                fk3 fk3Var = new fk3();
                if (i17 == 0) {
                    str3 = ".albumList.album.groupList.group.name";
                    str4 = ".albumList.album.groupList.group.mediaList";
                } else {
                    str3 = ".albumList.album.groupList.group" + i17 + ".name";
                    str4 = ".albumList.album.groupList.group" + i17 + ".mediaList";
                }
                Map map2 = map;
                String str25 = (String) map2.get(str3);
                if (str25 == null) {
                    break;
                }
                fk3Var.f399135d = e(str25);
                SnsMethodCalculate.markStartTimeMs("fillMediaList", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
                LinkedList linkedList = new LinkedList();
                int i18 = 0;
                while (true) {
                    if (i18 != 0) {
                        str6 = str4 + ".media" + i18 + ".id";
                        str7 = str4 + ".media" + i18 + ".type";
                        str8 = str4 + ".media" + i18 + ".title";
                        str9 = str4 + ".media" + i18 + ".desc";
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(str4);
                        sb6.append(".media");
                        sb6.append(i18);
                        str5 = str24;
                        sb6.append(".url");
                        String string2 = sb6.toString();
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(str4);
                        sb7.append(".media");
                        sb7.append(i18);
                        str10 = string2;
                        sb7.append(".thumb");
                        String string3 = sb7.toString();
                        StringBuilder sb8 = new StringBuilder();
                        sb8.append(str4);
                        sb8.append(".media");
                        sb8.append(i18);
                        str11 = string3;
                        sb8.append(".url.$type");
                        String string4 = sb8.toString();
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(str4);
                        sb9.append(".media");
                        sb9.append(i18);
                        str12 = string4;
                        sb9.append(".thumb.$type");
                        String string5 = sb9.toString();
                        StringBuilder sb10 = new StringBuilder();
                        sb10.append(str4);
                        sb10.append(".media");
                        sb10.append(i18);
                        str13 = string5;
                        sb10.append(".private");
                        string = sb10.toString();
                        str14 = str4 + ".media" + i18;
                    } else {
                        str5 = str24;
                        str6 = str4 + ".media.id";
                        str7 = str4 + ".media.type";
                        str8 = str4 + ".media.title";
                        str9 = str4 + ".media.desc";
                        StringBuilder sb11 = new StringBuilder();
                        sb11.append(str4);
                        str10 = str4 + ".media.url";
                        sb11.append(".media.thumb");
                        String string6 = sb11.toString();
                        StringBuilder sb12 = new StringBuilder();
                        sb12.append(str4);
                        str11 = string6;
                        sb12.append(".media.url.$type");
                        String string7 = sb12.toString();
                        StringBuilder sb13 = new StringBuilder();
                        sb13.append(str4);
                        str12 = string7;
                        sb13.append(".media.thumb.$type");
                        String string8 = sb13.toString();
                        StringBuilder sb14 = new StringBuilder();
                        sb14.append(str4);
                        str13 = string8;
                        sb14.append(".media.private");
                        string = sb14.toString();
                        str14 = str4 + ".media";
                    }
                    String str26 = str14;
                    String str27 = string;
                    String str28 = str11;
                    i16 = i17;
                    String str29 = str7;
                    String str30 = str10;
                    String str31 = str4;
                    String str32 = str6;
                    String str33 = str13;
                    String str34 = str8;
                    String str35 = str9;
                    String str36 = str12;
                    i6Var = i6Var2;
                    if (str32 == null || str29 == null) {
                        break;
                    }
                    s84 s84VarA2 = a(map2, str26);
                    String str37 = (String) map2.get(str32);
                    String str38 = (String) map2.get(str29);
                    String str39 = (String) map2.get(str34);
                    String str40 = (String) map2.get(str35);
                    String str41 = (String) map2.get(str30);
                    String str42 = (String) map2.get(str27);
                    String str43 = (String) map2.get(str28);
                    String str44 = (String) map2.get(str36);
                    String str45 = (String) map2.get(str33);
                    if (str37 == null || str38 == null) {
                        break;
                    }
                    Map map3 = map2;
                    q84 q84Var2 = new q84();
                    q84Var2.f408099d = e(str37);
                    q84Var2.f408100e = d(str38);
                    q84Var2.f408108o = e(str39);
                    q84Var2.f408101f = e(str40);
                    q84Var2.f408102g = e(str41);
                    q84Var2.f408103h = d(str44);
                    q84Var2.f408104i = e(str43);
                    q84Var2.f408106m = d(str45);
                    q84Var2.f408107n = d(str42);
                    q84Var2.f408109p = s84VarA2;
                    linkedList.add(q84Var2);
                    i18++;
                    str24 = str5;
                    str4 = str31;
                    i17 = i16;
                    i6Var2 = i6Var;
                    map2 = map3;
                }
                SnsMethodCalculate.markEndTimeMs("fillMediaList", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
                fk3Var.f399136e = linkedList;
                i6Var.f401350e.add(fk3Var);
                i17 = i16 + 1;
                i6Var2 = i6Var;
                str24 = str5;
                map = map2;
            }
            SnsMethodCalculate.markEndTimeMs(str24, "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
        } else {
            str2 = "parserFromXml";
        }
        i6 i6Var3 = i6Var2;
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
        return i6Var3;
    }

    public static int d(String str) {
        SnsMethodCalculate.markStartTimeMs("parserInt", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
        int iO = 0;
        try {
            iO = x8.O(str, 0);
        } catch (Exception unused) {
            m2.e("MicroMsg.AlbumBgHelper", "parserInt error " + str, null);
        }
        SnsMethodCalculate.markEndTimeMs("parserInt", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
        return iO;
    }

    public static String e(String str) {
        SnsMethodCalculate.markStartTimeMs("parserString", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("parserString", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
            return "";
        }
        SnsMethodCalculate.markEndTimeMs("parserString", "com.tencent.mm.plugin.sns.snstimeline.AlbumBgHelper");
        return str;
    }
}
