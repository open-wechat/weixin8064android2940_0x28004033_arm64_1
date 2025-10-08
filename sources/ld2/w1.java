package ld2;

import com.tencent.mm.vfs.q7;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.mq1;
import wq4.sq1;
import wq4.ux3;
import wq4.vq1;

/* loaded from: classes9.dex */
public abstract class w1 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f297837a = q7.b("finder_live_ktv_sing_temp_song") + '/';

    /* renamed from: b, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.u2 f297838b = new com.tencent.mm.sdk.platformtools.u2(30);

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f297839c;

    static {
        new LinkedHashMap();
        f297839c = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x022c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(tb2.e r24, wq4.sq1 r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 699
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ld2.w1.a(tb2.e, wq4.sq1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final ae2.r b(String songMid) {
        ae2.r rVar;
        kotlin.jvm.internal.o.g(songMid, "songMid");
        com.tencent.mm.sdk.platformtools.u2 u2Var = f297838b;
        synchronized (u2Var) {
            rVar = (ae2.r) u2Var.get(songMid);
        }
        return rVar;
    }

    public static final ae2.r c(sq1 songInfo) {
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        String str = songInfo.f410092d;
        if (str == null) {
            str = "";
        }
        ae2.r rVarB = b(str);
        com.tencent.mm.sdk.platformtools.m2.j("LiveKTVResourceUtil", "getBaseResourceSongInfo unique_id: " + songInfo.f410093e + " songMid: " + songInfo.f410092d + " res: " + rVarB, null);
        if ((rVarB != null ? rVarB.f2681b : null) != null) {
            return rVarB;
        }
        vq1 vq1Var = songInfo.f410100o;
        String str2 = songInfo.f410093e;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = songInfo.f410092d;
        return e(vq1Var, str2, str3 != null ? str3 : "");
    }

    public static final void d(mq1 mq1Var) {
        LinkedList<ux3> linkedList;
        if (mq1Var == null || (linkedList = mq1Var.f405103d) == null) {
            return;
        }
        for (ux3 ux3Var : linkedList) {
            try {
                String string = ux3Var.getString(0);
                int iOptInt = new JSONObject(ux3Var.getString(5)).optInt("reverb_type");
                LinkedHashMap linkedHashMap = f297839c;
                Integer numValueOf = Integer.valueOf(iOptInt);
                String str = "";
                if (string == null) {
                    string = "";
                }
                String string2 = ux3Var.getString(2);
                if (string2 == null) {
                    string2 = "";
                }
                String string3 = ux3Var.getString(1);
                if (string3 != null) {
                    str = string3;
                }
                ae2.b bVar = new ae2.b(string, iOptInt, string2, str);
                com.tencent.mm.sdk.platformtools.m2.j("LiveKTVResourceUtil", "reverbData: " + bVar, null);
                linkedHashMap.put(numValueOf, bVar);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("LiveKTVResourceUtil", "parse reverbData error", th6);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0179  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final ae2.r e(wq4.vq1 r16, java.lang.String r17, java.lang.String r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 531
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ld2.w1.e(wq4.vq1, java.lang.String, java.lang.String):ae2.r");
    }
}
