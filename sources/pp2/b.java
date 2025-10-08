package pp2;

import java.util.Map;
import wq4.s12;

/* loaded from: classes4.dex */
public final class b extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public s12 f329409b = new s12();

    @Override // rn0.h
    public rn0.h a() {
        b bVar = new b();
        bVar.f329409b = this.f329409b;
        return bVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        s12 s12Var = this.f329409b;
        StringBuilder sb7 = new StringBuilder();
        if (s12Var != null) {
            try {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(s12Var.getString(0))) {
                    sb7.append("<finderLiveInvite>");
                    sb7.append("<finderLiveID>");
                    sb7.append(s12Var.getString(0));
                    sb7.append("</finderLiveID>");
                    sb7.append("<finderUsername>");
                    sb7.append(com.tencent.mm.sdk.platformtools.x8.p(s12Var.getString(1)));
                    sb7.append("</finderUsername>");
                    sb7.append("<finderObjectID>");
                    sb7.append(s12Var.getString(2));
                    sb7.append("</finderObjectID>");
                    sb7.append("<nickname>");
                    sb7.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(3)));
                    sb7.append("</nickname>");
                    sb7.append("<desc>");
                    sb7.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(4)));
                    sb7.append("</desc>");
                    sb7.append("<finderNonceID>");
                    sb7.append(com.tencent.mm.sdk.platformtools.x8.p(s12Var.getString(12)));
                    sb7.append("</finderNonceID>");
                    sb7.append("<headUrl>");
                    sb7.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(11)));
                    sb7.append("</headUrl>");
                    sb7.append("<coverUrl>");
                    sb7.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(11)));
                    sb7.append("</coverUrl>");
                    sb7.append("<liveMicId>");
                    sb7.append(com.tencent.mm.sdk.platformtools.x8.p(s12Var.getString(9)));
                    sb7.append("</liveMicId>");
                    sb7.append("<liveMicSdkUserId>");
                    sb7.append(com.tencent.mm.sdk.platformtools.x8.p(s12Var.getString(10)));
                    sb7.append("</liveMicSdkUserId>");
                    sb7.append("</finderLiveInvite>");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "make content error! %s", e16.getMessage());
            }
        }
        sb6.append(sb7.toString());
    }

    @Override // rn0.h
    public void d(Map values, rn0.q content) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(content, "content");
        s12 s12Var = new s12();
        try {
            if (!values.isEmpty() && values.containsKey(".msg.appmsg.finderLiveInvite.finderLiveID")) {
                String str = (String) values.get(".msg.appmsg.finderLiveInvite.finderLiveID");
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                s12Var.set(0, str);
                String str3 = (String) values.get(".msg.appmsg.finderLiveInvite.finderUsername");
                if (str3 == null) {
                    str3 = "";
                }
                s12Var.set(1, str3);
                String str4 = (String) values.get(".msg.appmsg.finderLiveInvite.finderObjectID");
                if (str4 == null) {
                    str4 = "";
                }
                s12Var.set(2, str4);
                String str5 = (String) values.get(".msg.appmsg.finderLiveInvite.nickname");
                if (str5 == null) {
                    str5 = "";
                }
                s12Var.set(3, str5);
                String str6 = (String) values.get(".msg.appmsg.finderLiveInvite.desc");
                if (str6 == null) {
                    str6 = "";
                }
                s12Var.set(4, str6);
                String str7 = (String) values.get(".msg.appmsg.finderLiveInvite.coverUrl");
                if (str7 == null) {
                    str7 = "";
                }
                s12Var.set(5, str7.replace("&amp;", "&"));
                String str8 = (String) values.get(".msg.appmsg.finderLiveInvite.headUrl");
                if (str8 == null) {
                    str8 = "";
                }
                s12Var.set(11, str8);
                String str9 = (String) values.get(".msg.appmsg.finderLiveInvite.finderNonceID");
                if (str9 == null) {
                    str9 = "";
                }
                s12Var.set(12, str9);
                String str10 = (String) values.get(".msg.appmsg.finderLiveInvite.liveMicId");
                if (str10 == null) {
                    str10 = "";
                }
                s12Var.set(9, str10);
                String str11 = (String) values.get(".msg.appmsg.finderLiveInvite.liveMicSdkUserId");
                if (str11 != null) {
                    str2 = str11;
                }
                s12Var.set(10, str2);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "parse error! %s", e16.getMessage());
        }
        this.f329409b = s12Var;
    }
}
