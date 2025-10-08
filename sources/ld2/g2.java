package ld2;

import com.tencent.mm.storage.y2;
import dz0.pa;
import dz0.qa;
import java.util.Iterator;
import java.util.LinkedList;
import md2.k4;
import qb2.vc;
import wq4.ay2;
import wq4.k91;
import wq4.ku1;
import wq4.l91;
import wq4.zx2;
import zd2.t4;

/* loaded from: classes3.dex */
public final class g2 {

    /* renamed from: a */
    public static final g2 f297647a = new g2();

    /* JADX WARN: Removed duplicated region for block: B:101:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.rtmp.TXLivePlayConfig c(ld2.g2 r4, java.lang.String r5, boolean r6, wq4.jp1 r7, wq4.rz3 r8, int r9, int r10, int r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ld2.g2.c(ld2.g2, java.lang.String, boolean, wq4.jp1, wq4.rz3, int, int, int, java.lang.Object):com.tencent.rtmp.TXLivePlayConfig");
    }

    public final void a(String content, tb2.e liveData) {
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        ku1 ku1Var = new ku1();
        ku1Var.set(3, 10001);
        ku1Var.set(2, content);
        ((t4) ((zd2.v0) liveData.a(zd2.v0.class)).business(t4.class)).f444085f.add(new vc(ku1Var));
        xi0.h.f423953a.a();
    }

    public final LinkedList b() {
        Object next;
        LinkedList linkedList = new LinkedList();
        try {
            try {
                String str = (String) rg0.j1.u().d().m(y2.USERINFO_FINDER_LIVE_ALIAS_LIST1_STRING_SYNC, null);
                l91 l91Var = new l91();
                if (str != null) {
                    byte[] bytes = str.getBytes(wk5.c.f393262c);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                    l91Var.parseFrom(bytes);
                }
                LinkedList list = l91Var.getList(0);
                kotlin.jvm.internal.o.f(list, "getAlias_info(...)");
                try {
                    q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
                    if (bVarV2 != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (((k91) next).getInteger(2) == 3) {
                                break;
                            }
                        }
                        k91 k91Var = (k91) next;
                        if (k91Var != null) {
                            k91Var.set(0, bVarV2.field_nickname);
                            k91Var.set(1, bVarV2.field_avatarUrl);
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("LiveUtil", "getAliasInfoList result:" + ah0.b0.g(l91Var), null);
                    return list;
                } catch (Exception e16) {
                    e = e16;
                    linkedList = list;
                    j42.c.a(e, "getAliasInfoList:" + e.getMessage());
                    return linkedList;
                } catch (Throwable unused) {
                    return list;
                }
            } catch (Exception e17) {
                e = e17;
            }
        } catch (Throwable unused2) {
            return linkedList;
        }
    }

    public final boolean d(long j16) {
        boolean zY = ah0.v.y((int) j16, 2);
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        ((dz0.d2) ((pa) bv4.n0.c(pa.class))).getClass();
        ((f12.a1) ((qa) bv4.n0.c(qa.class))).getClass();
        k4 k4Var = k4.f304092a;
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("xlab");
        com.tencent.mm.sdk.platformtools.m2.j("LiveUtil", "giftFuncEnableBySwitchFlag isTeenMode:" + zIsTeenMode + " pagEnable:true enableGiftBySwitchFlag:" + zY + " switchFlag:" + j16, null);
        return zY && !zIsTeenMode;
    }

    public final void e(ay2 ay2Var, String TAG) {
        kotlin.jvm.internal.o.g(ay2Var, "<this>");
        kotlin.jvm.internal.o.g(TAG, "TAG");
        LinkedList<zx2> list = ay2Var.getList(0);
        if (list != null) {
            for (zx2 zx2Var : list) {
                if (zx2Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(TAG, "GameRankSwitch appid:" + zx2Var.getString(0) + ", name:" + zx2Var.getString(1) + ", enable:" + zx2Var.getInteger(2), null);
                }
            }
        }
    }

    public final void f(String tag, int i16) {
        kotlin.jvm.internal.o.g(tag, "tag");
        com.tencent.mm.sdk.platformtools.m2.j(tag, "check AnchorStatus1, tag:" + tag + ", status:" + i16 + ", BAN_COMMENT:" + ah0.v.y(i16, 8) + ", SHOPPING:" + ah0.v.y(i16, 16) + ", GIFT:" + ah0.v.y(i16, 128) + ", BAN_LIKE:" + ah0.v.y(i16, 512) + ", LINK_MIC:" + ah0.v.y(i16, 64) + ", SING_SONG:" + ah0.v.y(i16, 32768) + ", ", null);
        com.tencent.mm.sdk.platformtools.m2.j(tag, "check AnchorStatus2, tag:" + tag + ", status:" + i16 + ", ENTER_BACKGROUND:" + ah0.v.y(i16, 1) + ", CALL_INTERRUPTION:" + ah0.v.y(i16, 2) + ", RECORD_SCREEN_ON:" + ah0.v.y(i16, 4) + ", BREAK_LIVE_RULE:" + ah0.v.y(i16, 32) + ", AUDIO_MODE:" + ah0.v.y(i16, 256) + ", SCREEN_SHARE:" + ah0.v.y(i16, 1024) + ", HIDE_AUDIENCE_NICKNAME:" + ah0.v.y(i16, 8192) + ", DISABLE_SHOW_BIZ:" + ah0.v.y(i16, 4096) + ", ENABLE_ANCHOR_DATA_PANEL:" + ah0.v.y(i16, 8388608) + ", ", null);
    }
}
