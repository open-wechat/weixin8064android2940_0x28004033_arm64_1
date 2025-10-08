package x74;

import android.content.Context;
import android.util.Base64;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.a20;
import gf5.fx;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.kz;
import gf5.l20;
import gf5.m20;
import gf5.sy;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import rt.a0;
import th5.n;
import vj.d9;
import vj.u9;
import vj.v9;

/* loaded from: classes9.dex */
public final class l {

    /* renamed from: a */
    public static final l f421331a = new l();

    /* renamed from: b */
    public static final oh5.g f421332b = oh5.h.a(g.f421325d);

    /* renamed from: c */
    public static final oh5.g f421333c = oh5.h.a(h.f421326d);

    /* renamed from: d */
    public static Boolean f421334d;

    /* renamed from: e */
    public static String f421335e;

    public static final String d(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        ((w) ((a0) n0.c(a0.class))).getClass();
        q0 q0VarQ0 = b1.ma().q0(str);
        if (q0VarQ0 == null) {
            return "";
        }
        String strC = q0VarQ0.c();
        if (strC == null || strC.length() == 0) {
            strC = q0VarQ0.d();
        }
        return strC == null ? "" : strC;
    }

    public static final String e(Context context, int i16) {
        o.g(context, "context");
        return f(context, i16, true);
    }

    public static final String f(Context context, int i16, boolean z16) {
        o.g(context, "context");
        String string = !g(i16) ? context.getString(R.string.jyz) : context.getString(R.string.jyh);
        o.d(string);
        if (!z16) {
            return string;
        }
        return "[" + string + ']';
    }

    public static final boolean g(int i16) {
        if (k(i16) || h(i16)) {
            return true;
        }
        if (i16 == 2) {
            return true;
        }
        if (i16 == 100) {
            return true;
        }
        return i16 == 101;
    }

    public static final boolean h(int i16) {
        return i16 == 4;
    }

    public static final boolean j(int i16) {
        if (i16 == 100) {
            return true;
        }
        return i16 == 102;
    }

    public static final boolean k(int i16) {
        return i16 == 3;
    }

    public static final boolean l(int i16) {
        if (i16 == 1) {
            return true;
        }
        if (i16 == 102) {
            return true;
        }
        return i16 == 103;
    }

    public static final boolean m(int i16) {
        if (l(i16)) {
            return true;
        }
        return i16 == 7 || i16 == 8;
    }

    public static final boolean n(int i16) {
        kz kzVar;
        if (i16 == 5 || i16 == 6) {
            return false;
        }
        switch (i16) {
            case 1:
                kzVar = kz.MMLISTEN_ITEM_TYPE_MUSIC;
                break;
            case 2:
                kzVar = kz.MMLISTEN_ITEM_TYPE_ARTICLE;
                break;
            case 3:
                kzVar = kz.MMLISTEN_ITEM_TYPE_ARTICLE_AUDIO;
                break;
            case 4:
                kzVar = kz.MMLISTEN_ITEM_TYPE_FINDER;
                break;
            case 5:
                kzVar = kz.MMLISTEN_ITEM_TYPE_LIVE;
                break;
            case 6:
                kzVar = kz.MMLISTEN_ITEM_TYPE_BROADCAST;
                break;
            case 7:
                kzVar = kz.MMLISTEN_ITEM_TYPE_MV_V2;
                break;
            case 8:
                kzVar = kz.MMLISTEN_ITEM_TYPE_MV_BIZ;
                break;
            case 9:
                kzVar = kz.MMLISTEN_ITEM_TYPE_CHAT_TTS;
                break;
            case 10:
                kzVar = kz.MMLISTEN_ITEM_TYPE_CHATROOM_TTS;
                break;
            default:
                switch (i16) {
                    case 100:
                        kzVar = kz.MMLISTEN_ITEM_TYPE_LOCAL_FILE;
                        break;
                    case 101:
                        kzVar = kz.MMLISTEN_ITEM_TYPE_LOCAL_WEAPP;
                        break;
                    case 102:
                        kzVar = kz.MMLISTEN_ITEM_TYPE_LOCAL_MUSIC_FILE;
                        break;
                    case 103:
                        kzVar = kz.MMLISTEN_ITEM_TYPE_LOCAL_MUSIC_WEAPP;
                        break;
                    default:
                        kzVar = null;
                        break;
                }
        }
        return kzVar != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:437:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v30, types: [b94.l3] */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v13, types: [x84.f] */
    /* JADX WARN: Type inference failed for: r14v11, types: [b94.l3] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v27, types: [b94.l3] */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v9, types: [int] */
    /* JADX WARN: Type inference failed for: r6v29, types: [b94.l3] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void q(x74.e r12, boolean r13, android.content.Context r14, gf5.kb0 r15) {
        /*
            Method dump skipped, instructions count: 905
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x74.l.q(x74.e, boolean, android.content.Context, gf5.kb0):void");
    }

    public static /* synthetic */ void r(e eVar, boolean z16, Context context, kb0 kb0Var, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            context = null;
        }
        if ((i16 & 8) != 0) {
            kb0Var = null;
        }
        q(eVar, z16, context, kb0Var);
    }

    public final jx a(m20 simPlayInfo, a20 a20Var) {
        o.g(simPlayInfo, "simPlayInfo");
        jx jxVar = new jx();
        jxVar.m(simPlayInfo.f242166e);
        jxVar.j(simPlayInfo.b());
        jxVar.k(simPlayInfo.f242167f);
        jxVar.f241426e = simPlayInfo.d();
        boolean[] zArr = jxVar.f241457y1;
        zArr[2] = true;
        jxVar.Q = simPlayInfo.f242174p[6] ? simPlayInfo.f242170i : "";
        zArr[36] = true;
        jxVar.f241429h = simPlayInfo.c();
        zArr[5] = true;
        jxVar.f241444t = simPlayInfo.f242171m;
        zArr[14] = true;
        if (a20Var != null) {
            jxVar.f241455y = a20Var;
            zArr[19] = true;
        }
        return jxVar;
    }

    public final jx b(String simplePlayableInfoBuff, a20 a20Var) {
        o.g(simplePlayableInfoBuff, "simplePlayableInfoBuff");
        try {
            m20 from = new m20().parseFrom(Base64.decode(simplePlayableInfoBuff, 0));
            o.d(from);
            return a(from, a20Var);
        } catch (Exception e16) {
            m2.s("MicroMsg.TingMusicUtils", "tingItemFromListenPlayableInfoBuff ex " + e16.getMessage(), null);
            return null;
        }
    }

    public final Object c(String str, Continuation continuation) {
        n nVar = new n(uh5.f.b(continuation));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        fx fxVar = new fx();
        fxVar.f240131e = str;
        fxVar.f240139p[4] = true;
        byte[] byteArray = fxVar.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        lVar.f66574a = new u9(byteArray);
        lVar.f66575b = new v9();
        lVar.f66576c = "/cgi-bin/mmlistenappsvr/listencategories";
        lVar.f66577d = 6264;
        c3.d(lVar.a(), new k(new c0(), nVar), false);
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean i(Context context) {
        return (context instanceof d9) && ((d9) context).getF103741s();
    }

    public final m20 o(jx categoryItem) {
        o.g(categoryItem, "categoryItem");
        m20 m20Var = new m20();
        m20Var.f242166e = categoryItem.f241433n;
        boolean[] zArr = m20Var.f242174p;
        zArr[2] = true;
        m20Var.f242165d = categoryItem.c();
        zArr[1] = true;
        m20Var.f242167f = categoryItem.S;
        zArr[3] = true;
        m20Var.f242168g = categoryItem.f();
        zArr[4] = true;
        m20Var.f242170i = categoryItem.f241457y1[36] ? categoryItem.Q : "";
        zArr[6] = true;
        m20Var.f242169h = categoryItem.d();
        zArr[5] = true;
        m20Var.f242171m = categoryItem.f241444t;
        zArr[7] = true;
        return m20Var;
    }

    public final a20 p(String simplePlayableInfoBuff) {
        o.g(simplePlayableInfoBuff, "simplePlayableInfoBuff");
        try {
            return new a20().parseFrom(Base64.decode(simplePlayableInfoBuff, 0));
        } catch (Exception e16) {
            m2.s("MicroMsg.TingMusicUtils", "recommendInfoFromBuffer ex " + e16.getMessage(), null);
            return null;
        }
    }

    public final fz s(l20 simPlayInfo, a20 a20Var) {
        o.g(simPlayInfo, "simPlayInfo");
        fz fzVar = new fz();
        fzVar.A(simPlayInfo.f241836e);
        fzVar.x(simPlayInfo.getListenId());
        boolean[] zArr = simPlayInfo.f241846r;
        fzVar.z(zArr[3] ? simPlayInfo.f241837f : "");
        fzVar.t(simPlayInfo.f241840i);
        fzVar.r(zArr[4] ? simPlayInfo.f241838g : "");
        fzVar.s(simPlayInfo.b());
        String strC = simPlayInfo.c();
        o.f(strC, "getFinderFeedId(...)");
        if (strC.length() > 0) {
            String strD = simPlayInfo.d();
            o.f(strD, "getFinderNonceId(...)");
            if (strD.length() > 0) {
                sy syVar = new sy();
                syVar.g(simPlayInfo.c());
                syVar.f(simPlayInfo.d());
                fzVar.u(syVar);
            }
        }
        if (a20Var != null) {
            fzVar.f240147f = a20Var;
            fzVar.N.put(3, Boolean.TRUE);
        }
        return fzVar;
    }
}
