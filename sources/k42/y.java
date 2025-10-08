package k42;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import nt0.kc;

/* loaded from: classes7.dex */
public final class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Map f286240d;

    /* renamed from: e */
    public final /* synthetic */ int f286241e;

    /* renamed from: f */
    public final /* synthetic */ String f286242f;

    /* renamed from: g */
    public final /* synthetic */ String f286243g;

    /* renamed from: h */
    public final /* synthetic */ String f286244h;

    /* renamed from: i */
    public final /* synthetic */ kotlin.jvm.internal.h0 f286245i;

    /* renamed from: m */
    public final /* synthetic */ z f286246m;

    public y(Map map, int i16, String str, String str2, String str3, kotlin.jvm.internal.h0 h0Var, z zVar) {
        this.f286240d = map;
        this.f286241e = i16;
        this.f286242f = str;
        this.f286243g = str2;
        this.f286244h = str3;
        this.f286245i = h0Var;
        this.f286246m = zVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [k42.y] */
    /* JADX WARN: Type inference failed for: r1v2 */
    @Override // java.lang.Runnable
    public final void run() {
        z zVar;
        String str;
        String str2;
        Object[] objArr = this;
        Map map = objArr.f286240d;
        String str3 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.force_push_info");
        boolean z16 = x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.msg_type");
        if (str4 == null) {
            str4 = "";
        }
        String str5 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.sessionbuffer");
        String str6 = str5 == null ? "" : str5;
        if ((str3.length() > 0 ? str3 : null) == null) {
            return;
        }
        String str7 = objArr.f286242f;
        String str8 = objArr.f286243g;
        String str9 = objArr.f286244h;
        kotlin.jvm.internal.h0 h0Var = objArr.f286245i;
        int i16 = objArr.f286241e;
        z zVar2 = objArr.f286246m;
        try {
            if (i16 != 1) {
                zVar2.getClass();
                m2.j("FinderLiveNotifyMsgInterceptor", "dont show force notify,case live has end.", null);
                return;
            }
            try {
                lf0.g gVar = new lf0.g(str3);
                String strOptString = gVar.optString("description");
                long jOptLong = gVar.optLong("expiredTime");
                lf0.g gVar2 = new lf0.g(gVar.optString("extinfo"));
                String strOptString2 = gVar2.optString("auth_icon_url");
                String str10 = strOptString2 == null ? "" : strOptString2;
                String strOptString3 = gVar2.optString("nickname");
                if (strOptString3 == null) {
                    strOptString3 = "";
                    str = strOptString3;
                } else {
                    str = "";
                }
                String strOptString4 = gVar2.optString("notify_wording");
                if (strOptString4 == null) {
                    strOptString4 = str;
                }
                try {
                    gVar2.optString("start_time");
                    String strOptString5 = gVar.optString("subject");
                    String str11 = strOptString5 == null ? str : strOptString5;
                    String strOptString6 = gVar.optString("forcePushId");
                    String strOptString7 = gVar.optString("userIcon");
                    try {
                        String strOptString8 = gVar.optString("userName");
                        kotlin.jvm.internal.o.d(strOptString8);
                        if (strOptString8.length() == 0) {
                            str2 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.finder_username");
                            if (str2 == null) {
                                str2 = str;
                            }
                        } else {
                            str2 = strOptString8;
                        }
                        e10.o oVar = (e10.o) bv4.n0.c(e10.o.class);
                        kotlin.jvm.internal.o.d(strOptString6);
                        kotlin.jvm.internal.o.d(strOptString7);
                        kotlin.jvm.internal.o.d(strOptString);
                        kotlin.jvm.internal.o.d(str7);
                        kotlin.jvm.internal.o.d(str8);
                        kotlin.jvm.internal.o.d(str9);
                        zVar = zVar2;
                        str3 = "FinderLiveNotifyMsgInterceptor";
                        try {
                            e10.p pVarDa = ((d10.i) oVar).da(strOptString6, strOptString7, strOptString3, strOptString, str7, str8, str9, strOptString4, str10, str11, str2, (String) h0Var.f292782d, str4, x8.D1(str4, 0), str6);
                            if (jOptLong <= 0 || jOptLong >= kc.e()) {
                                ((d10.i) ((e10.o) bv4.n0.c(e10.o.class))).getClass();
                                ((xr2.l0) bv4.n0.c(xr2.l0.class)).Fa((yr2.o) pVarDa);
                            } else {
                                zVar.getClass();
                                m2.j(str3, "has expired, not force push, expiredTime = " + jOptLong, null);
                            }
                        } catch (Exception e16) {
                            e = e16;
                            objArr = 0;
                            zVar.getClass();
                            m2.j(str3, "force notify exception:" + e.getMessage(), objArr);
                        }
                    } catch (Exception e17) {
                        e = e17;
                        zVar = zVar2;
                        str3 = "FinderLiveNotifyMsgInterceptor";
                    }
                } catch (Exception e18) {
                    e = e18;
                    str3 = "FinderLiveNotifyMsgInterceptor";
                    zVar = zVar2;
                }
            } catch (Exception e19) {
                e = e19;
                zVar = zVar2;
                str3 = "FinderLiveNotifyMsgInterceptor";
            }
        } catch (Exception e26) {
            e = e26;
        }
    }
}
