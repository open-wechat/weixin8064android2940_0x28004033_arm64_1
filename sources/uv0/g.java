package uv0;

import bv4.n0;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dx.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import mv0.r0;
import nt0.w1;

/* loaded from: classes8.dex */
public class g {

    /* renamed from: a */
    public String f376203a = "BeiJing;GuangZhou;ShangHai;";

    /* renamed from: b */
    public int f376204b = 0;

    /* renamed from: c */
    public int f376205c = 2;

    /* renamed from: d */
    public int f376206d = 2;

    /* renamed from: e */
    public int f376207e = 2;

    /* renamed from: f */
    public int f376208f = Task.EXTRAS_LIMIT_BYTES;

    /* renamed from: g */
    public int f376209g = 10240000;

    /* renamed from: h */
    public int f376210h = 100;

    /* renamed from: i */
    public int f376211i = 100;

    /* renamed from: j */
    public int f376212j = 100;

    /* renamed from: k */
    public final Random f376213k = new Random();

    /* renamed from: l */
    public List f376214l = null;

    public static g b() {
        q qVar = (q) n0.c(q.class);
        StringBuilder sb6 = new StringBuilder();
        ((cx.c) qVar).getClass();
        r0.fa().getClass();
        sb6.append(gs1.a.a());
        sb6.append(r0.fa().t0(1, 9));
        String string = sb6.toString();
        int iL = (int) w6.l(string);
        if (iL == -1) {
            m2.e("upload", "read file failed " + iL + string, null);
            return null;
        }
        byte[] bArrO = w6.O(string, 0, iL);
        if (bArrO == null) {
            m2.e("upload", "read file failed " + iL + string, null);
            return null;
        }
        String str = new String(bArrO);
        if (x8.K0(str)) {
            return null;
        }
        int iIndexOf = str.indexOf(60);
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf);
        }
        int iHashCode = str.hashCode();
        g gVar = (g) ((u2) h.f376215f).get(Integer.valueOf(iHashCode));
        if (gVar != null) {
            return gVar;
        }
        Map mapC = da.c(str, "Config", null);
        if (mapC == null) {
            m2.e("upload", "parse msg failed", null);
            return null;
        }
        try {
            g gVar2 = new g();
            int i16 = 0;
            while (true) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(".Config.Item");
                Object objValueOf = "";
                sb7.append(i16 == 0 ? "" : Integer.valueOf(i16));
                sb7.append(".$key");
                String str2 = (String) mapC.get(sb7.toString());
                if (str2 == null) {
                    ((rj.l) h.f376215f).j(Integer.valueOf(iHashCode), gVar2);
                    return gVar2;
                }
                if (str2.equals("region")) {
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(".Config.Item");
                    if (i16 != 0) {
                        objValueOf = Integer.valueOf(i16);
                    }
                    sb8.append(objValueOf);
                    String str3 = (String) mapC.get(sb8.toString());
                    gVar2.f376203a = str3;
                    if (str3 != null && str3.length() > 0) {
                        String[] strArrSplit = gVar2.f376203a.split(";");
                        gVar2.f376214l = new ArrayList();
                        if (strArrSplit != null && strArrSplit.length > 0) {
                            for (int i17 = 0; i17 < strArrSplit.length; i17++) {
                                String str4 = strArrSplit[i17];
                                if (str4 != null && str4.length() > 0) {
                                    ((ArrayList) gVar2.f376214l).add(strArrSplit[i17]);
                                }
                            }
                        }
                    }
                } else if (str2.equals("sex")) {
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append(".Config.Item");
                    if (i16 != 0) {
                        objValueOf = Integer.valueOf(i16);
                    }
                    sb9.append(objValueOf);
                    gVar2.f376204b = x8.O((String) mapC.get(sb9.toString()), 0);
                } else if (str2.equals(TPReportKeys.Common.COMMON_MEDIA_RATE)) {
                    StringBuilder sb10 = new StringBuilder();
                    sb10.append(".Config.Item");
                    if (i16 != 0) {
                        objValueOf = Integer.valueOf(i16);
                    }
                    sb10.append(objValueOf);
                    x8.O((String) mapC.get(sb10.toString()), 0);
                } else if (str2.equals("minsize")) {
                    StringBuilder sb11 = new StringBuilder();
                    sb11.append(".Config.Item");
                    if (i16 != 0) {
                        objValueOf = Integer.valueOf(i16);
                    }
                    sb11.append(objValueOf);
                    gVar2.f376208f = x8.O((String) mapC.get(sb11.toString()), 0);
                } else if (str2.equals("maxsize")) {
                    StringBuilder sb12 = new StringBuilder();
                    sb12.append(".Config.Item");
                    if (i16 != 0) {
                        objValueOf = Integer.valueOf(i16);
                    }
                    sb12.append(objValueOf);
                    gVar2.f376209g = x8.O((String) mapC.get(sb12.toString()), 0);
                } else if (str2.equals("daycount_single")) {
                    StringBuilder sb13 = new StringBuilder();
                    sb13.append(".Config.Item");
                    if (i16 != 0) {
                        objValueOf = Integer.valueOf(i16);
                    }
                    sb13.append(objValueOf);
                    gVar2.f376210h = x8.O((String) mapC.get(sb13.toString()), 0);
                } else if (str2.equals("daycount_chatroom")) {
                    StringBuilder sb14 = new StringBuilder();
                    sb14.append(".Config.Item");
                    if (i16 != 0) {
                        objValueOf = Integer.valueOf(i16);
                    }
                    sb14.append(objValueOf);
                    gVar2.f376211i = x8.O((String) mapC.get(sb14.toString()), 0);
                } else if (str2.equals("daycount_app")) {
                    StringBuilder sb15 = new StringBuilder();
                    sb15.append(".Config.Item");
                    if (i16 != 0) {
                        objValueOf = Integer.valueOf(i16);
                    }
                    sb15.append(objValueOf);
                    gVar2.f376212j = x8.O((String) mapC.get(sb15.toString()), 0);
                } else if (str2.equals("rate_single")) {
                    StringBuilder sb16 = new StringBuilder();
                    sb16.append(".Config.Item");
                    if (i16 != 0) {
                        objValueOf = Integer.valueOf(i16);
                    }
                    sb16.append(objValueOf);
                    gVar2.f376205c = x8.O((String) mapC.get(sb16.toString()), 0);
                } else if (str2.equals("rate_chatroom")) {
                    StringBuilder sb17 = new StringBuilder();
                    sb17.append(".Config.Item");
                    if (i16 != 0) {
                        objValueOf = Integer.valueOf(i16);
                    }
                    sb17.append(objValueOf);
                    gVar2.f376206d = x8.O((String) mapC.get(sb17.toString()), 0);
                } else if (str2.equals("rate_app")) {
                    StringBuilder sb18 = new StringBuilder();
                    sb18.append(".Config.Item");
                    if (i16 != 0) {
                        objValueOf = Integer.valueOf(i16);
                    }
                    sb18.append(objValueOf);
                    gVar2.f376207e = x8.O((String) mapC.get(sb18.toString()), 0);
                }
                i16++;
            }
        } catch (Exception e16) {
            m2.e("upload", "exception:%s", c4.c(e16));
            return null;
        }
    }

    public boolean a() {
        List list;
        String[] strArrSplit;
        d3 d3VarH = w1.h();
        if (("  getRegionCode " + d3VarH) != null) {
            String str = d3VarH.f248400l1;
        }
        String str2 = d3VarH.f248400l1;
        if (str2 != null && str2.length() > 0 && (list = this.f376214l) != null && ((ArrayList) list).size() > 0 && (strArrSplit = str2.split("_")) != null && strArrSplit.length > 0) {
            for (int i16 = 0; i16 < strArrSplit.length; i16++) {
                String str3 = strArrSplit[i16];
                if (str3 != null && str3.length() > 0) {
                    Iterator it = ((ArrayList) this.f376214l).iterator();
                    while (it.hasNext()) {
                        if (((String) it.next()).trim().toLowerCase().equals(strArrSplit[i16].trim().toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
