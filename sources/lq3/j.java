package lq3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.Map;
import jq3.z;
import rn0.q;

/* loaded from: classes9.dex */
public abstract class j {
    public static String a(i iVar) {
        StringBuilder sb6 = new StringBuilder(256);
        sb6.append("<tv>");
        if (!x8.K0(iVar.field_id)) {
            sb6.append("<id>" + x8.p(iVar.field_id) + "</id>");
        }
        sb6.append("<title>" + x8.p(iVar.field_title) + "</title>");
        sb6.append("<subtitle>" + x8.p(iVar.field_subtitle) + "</subtitle>");
        sb6.append("<topic>" + x8.p(iVar.field_topic) + "</topic>");
        sb6.append("<thumburl>" + x8.p(iVar.field_thumburl) + "</thumburl>");
        sb6.append("<shareurl>" + x8.p(iVar.field_shareurl) + "</shareurl>");
        if (x8.K0(iVar.field_playstatid)) {
            sb6.append("<playurl>" + x8.p(iVar.field_playurl) + "</playurl>");
        } else {
            sb6.append("<playurl statid=\"" + iVar.field_playstatid + "\">" + x8.p(iVar.field_playurl) + "</playurl>");
        }
        sb6.append("<source>" + x8.p(iVar.field_source) + "</source>");
        sb6.append("</tv>");
        return sb6.toString();
    }

    public static i b(String str) {
        Map mapC;
        f fVarA;
        if (str == null || (mapC = da.c(str, "tv", null)) == null) {
            return null;
        }
        i iVar = new i();
        String str2 = (String) mapC.get(".tv.id");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        iVar.field_id = str2;
        String str3 = (String) mapC.get(".tv.topic");
        if (str3 == null) {
            str3 = "";
        }
        iVar.field_topic = str3;
        String str4 = (String) mapC.get(".tv.title");
        if (str4 == null) {
            str4 = "";
        }
        iVar.field_title = str4;
        String str5 = (String) mapC.get(".tv.subtitle");
        if (str5 == null) {
            str5 = "";
        }
        iVar.field_subtitle = str5;
        String str6 = (String) mapC.get(".tv.thumburl");
        if (str6 == null) {
            str6 = "";
        }
        iVar.field_thumburl = str6;
        String str7 = (String) mapC.get(".tv.shareurl");
        if (str7 == null) {
            str7 = "";
        }
        iVar.field_shareurl = str7;
        String str8 = (String) mapC.get(".tv.playurl");
        if (str8 == null) {
            str8 = "";
        }
        iVar.field_playurl = str8;
        String str9 = (String) mapC.get(".tv.playurl$statid");
        if (str9 == null) {
            str9 = "";
        }
        iVar.field_playstatid = str9;
        String str10 = (String) mapC.get(".tv.source");
        if (str10 == null) {
            str10 = "";
        }
        iVar.field_source = str10;
        LinkedList linkedList = new LinkedList();
        boolean z17 = false;
        int i16 = 0;
        while (i16 < 1000) {
            g gVar = new g();
            StringBuilder sb6 = new StringBuilder(".tv.actionlist");
            sb6.append(i16 > 0 ? Integer.valueOf(i16) : "");
            String string = sb6.toString();
            LinkedList linkedList2 = new LinkedList();
            boolean z18 = z17;
            int i17 = 0;
            while (i17 < 1000) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(string);
                sb7.append(".action");
                sb7.append(i17 > 0 ? Integer.valueOf(i17) : "");
                String string2 = sb7.toString();
                if (!x8.K0((String) mapC.get(string2 + ".type"))) {
                    try {
                        int iIntValue = Integer.valueOf((String) mapC.get(string2 + ".type")).intValue();
                        if (iIntValue == 2) {
                            fVarA = new f(iIntValue);
                            String str11 = (String) mapC.get(string2 + ".comment.id");
                            if (str11 == null) {
                                str11 = "";
                            }
                            fVarA.f299293d = str11;
                            String str12 = (String) mapC.get(string2 + ".comment.title");
                            if (str12 == null) {
                                str12 = "";
                            }
                            fVarA.f299291b = str12;
                        } else {
                            fVarA = (iIntValue == 3 || iIntValue == 4 || iIntValue == 5 || iIntValue == 6) ? g.a(mapC, iIntValue, string2) : null;
                        }
                        if (fVarA != null) {
                            linkedList2.add(fVarA);
                        }
                        i17++;
                        z18 = false;
                    } catch (Exception e16) {
                        e16.getMessage();
                        if (z18) {
                            break;
                        }
                        gVar.f299297a = linkedList2;
                    }
                } else {
                    if (z18) {
                        break;
                    }
                    gVar.f299297a = linkedList2;
                    z17 = true;
                }
                linkedList.add(gVar);
                i16++;
            }
            z17 = z18;
            linkedList.add(gVar);
            i16++;
        }
        iVar.f299300a = linkedList;
        iVar.field_xml = str;
        return iVar;
    }

    public static String c(Context context, i iVar) {
        q qVar = new q();
        qVar.f347423f = iVar.field_title;
        if (x8.K0(iVar.field_topic)) {
            qVar.f347427g = iVar.field_subtitle;
        } else {
            qVar.f347427g = iVar.field_topic;
        }
        qVar.f347435i = 20;
        qVar.f347439j = iVar.field_shareurl;
        qVar.f347431h = "";
        if (z.e()) {
            qVar.G = context.getString(R.string.ib3);
            qVar.f347415d = "wxaf060266bfa9a35c";
        }
        qVar.f347499y = iVar.field_thumburl;
        qVar.f347424f0 = a(iVar);
        return q.t(qVar, null, null);
    }
}
