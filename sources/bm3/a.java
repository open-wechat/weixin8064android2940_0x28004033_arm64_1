package bm3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import kotlin.jvm.internal.o;
import rn0.q;

/* loaded from: classes9.dex */
public final class a extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public cm3.i f17003b = new cm3.i();

    @Override // rn0.h
    public rn0.h a() {
        a aVar = new a();
        aVar.f17003b = this.f17003b;
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    @Override // rn0.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.lang.StringBuilder r7, rn0.q r8, java.lang.String r9, dm.g r10, int r11, int r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bm3.a.c(java.lang.StringBuilder, rn0.q, java.lang.String, dm.g, int, int):void");
    }

    @Override // rn0.h
    public void d(Map values, q qVar) {
        o.g(values, "values");
        cm3.i iVar = this.f17003b;
        iVar.getClass();
        try {
            String strConcat = ".msg.appmsg".concat(".TPMediaInfoDesc");
            if (!values.isEmpty()) {
                cm3.h hVar = cm3.i.D;
                r64.a aVar = new r64.a();
                String str = (String) values.get(strConcat + ".info");
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "{}";
                }
                iVar.f25276a = hVar.a(aVar, str);
                iVar.f25277b = x8.E1((String) values.get(strConcat + ".startTime"));
                iVar.f25278c = x8.E1((String) values.get(strConcat + ".endTime"));
                String str2 = (String) values.get(strConcat + ".endTime");
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                iVar.f25280e = str2;
                iVar.f25282g = x8.E1((String) values.get(strConcat + ".duration"));
                String str4 = (String) values.get(strConcat + ".shortSongName");
                if (str4 == null) {
                    str4 = "";
                }
                iVar.f25284i = str4;
                String str5 = (String) values.get(strConcat + ".songName");
                if (str5 == null) {
                    str5 = "";
                }
                iVar.f25283h = str5;
                String str6 = (String) values.get(strConcat + ".singerName");
                if (str6 == null) {
                    str6 = "";
                }
                iVar.f25285j = str6;
                String str7 = (String) values.get(strConcat + ".cover");
                if (str7 == null) {
                    str7 = "";
                }
                iVar.f25286k = str7;
                String str8 = (String) values.get(strConcat + ".channelId");
                if (str8 == null) {
                    str8 = "";
                }
                iVar.f25287l = str8;
                iVar.f25288m = cm3.g.f25269d.a(x8.D1((String) values.get(strConcat + ".channelId"), 0));
                iVar.f25290o = x8.E1((String) values.get(strConcat + ".finderObjectId"));
                String str9 = (String) values.get(strConcat + ".finderNonceId");
                if (str9 == null) {
                    str9 = "";
                }
                iVar.f25291p = str9;
                iVar.f25292q = x8.D1((String) values.get(strConcat + ".musicSid"), 0);
                String str10 = (String) values.get(strConcat + ".unAvailable");
                if (str10 == null) {
                    str10 = "";
                }
                iVar.f25289n = Boolean.parseBoolean(str10);
                String str11 = (String) values.get(strConcat + ".finderAuthorHeadUrl");
                if (str11 == null) {
                    str11 = "";
                }
                iVar.f25295t = str11;
                String str12 = (String) values.get(strConcat + ".finderAuthIconUrl");
                if (str12 == null) {
                    str12 = "";
                }
                iVar.f25296u = str12;
                String str13 = (String) values.get(strConcat + ".finderAuthProfession");
                if (str13 == null) {
                    str13 = "";
                }
                iVar.f25297v = str13;
                iVar.f25298w = x8.D1((String) values.get(strConcat + ".finderAuthProfessionType"), 0);
                iVar.f25299x = x8.D1((String) values.get(strConcat + ".authProfessionType"), 0);
                String str14 = (String) values.get(strConcat + ".singerFinderUserName");
                if (str14 == null) {
                    str14 = "";
                }
                iVar.A = str14;
                String str15 = (String) values.get(strConcat + ".singerBaikeURL");
                if (str15 == null) {
                    str15 = "";
                }
                iVar.B = str15;
                String str16 = (String) values.get(strConcat + ".finderUserName");
                if (str16 != null) {
                    str3 = str16;
                }
                iVar.f25301z = str3;
                iVar.f25300y = x8.y((String) values.get(strConcat + ".hasBgm"), false);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.TPMediaInfoDesc", "parse error! %s", e16.getMessage());
        }
    }

    public final cm3.i f() {
        return this.f17003b;
    }
}
