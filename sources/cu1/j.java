package cu1;

import bv4.n0;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.autogen.events.EmojiConfigEvent;
import com.tencent.mm.autogen.mmdata.rpt.EmojiResReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r4;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import dl.s2;
import java.util.ArrayList;
import java.util.HashMap;
import lq.s;
import lq.t;
import rg0.j1;
import rw.r;
import uu4.b0;

/* loaded from: classes10.dex */
public class j {

    /* renamed from: c */
    public static int f206127c;

    /* renamed from: d */
    public static int f206128d;

    /* renamed from: e */
    public static int f206129e;

    /* renamed from: f */
    public static int f206130f;

    /* renamed from: g */
    public static j f206131g;

    /* renamed from: a */
    public final HashMap f206132a = new HashMap();

    /* renamed from: b */
    public mv0.g f206133b;

    public static String c() {
        return s.f299225a.a();
    }

    public static j e() {
        if (f206131g == null) {
            synchronized (j.class) {
                f206131g = new j();
            }
        }
        return f206131g;
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0134 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(java.lang.String r14, java.lang.String r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cu1.j.a(java.lang.String, java.lang.String):boolean");
    }

    public final int b(i iVar) {
        int iOrdinal = iVar.ordinal();
        if (iOrdinal == 0) {
            int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_EMOJI_NEW_EMOJI_INT, 0)).intValue();
            f206127c = iIntValue;
            return iIntValue;
        }
        if (iOrdinal == 1) {
            int iIntValue2 = ((Integer) j1.u().d().m(y2.USERINFO_EMOJI_NEW_PANEL_INT, 0)).intValue();
            f206128d = iIntValue2;
            return iIntValue2;
        }
        if (iOrdinal == 2) {
            int iIntValue3 = ((Integer) j1.u().d().m(y2.USERINFO_EMOJI_NEW_SUGGEST_INT, 0)).intValue();
            f206129e = iIntValue3;
            return iIntValue3;
        }
        if (iOrdinal == 3) {
            return ou0.e.f322467a;
        }
        if (iOrdinal != 4) {
            return -1;
        }
        int iIntValue4 = ((Integer) j1.u().d().m(y2.USERINFO_EMOJI_EGG_INT, 0)).intValue();
        f206130f = iIntValue4;
        return iIntValue4;
    }

    public mv0.g d() {
        mv0.g gVar;
        synchronized (this) {
            mv0.g gVar2 = this.f206133b;
            if (gVar2 != null) {
                return gVar2;
            }
            r6 r6Var = new r6(new r6(c(), "egg"), "egg.xml");
            if (r6Var.m()) {
                g(r6Var);
            }
            m2.j("MicroMsg.emoji.EmojiResUpdateMgr", "getEggList: from xml", null);
            synchronized (this) {
                gVar = this.f206133b;
            }
            return gVar;
        }
    }

    public final iq.g f(i iVar) {
        HashMap map = this.f206132a;
        iq.g gVar = (iq.g) map.get(iVar);
        if (gVar == null) {
            gVar = new iq.g();
            map.put(iVar, gVar);
        }
        int iOrdinal = iVar.ordinal();
        EmojiResReportStruct emojiResReportStruct = gVar.f271886a;
        if (iOrdinal == 0) {
            emojiResReportStruct.f53258i = 1;
        } else if (iOrdinal == 1) {
            emojiResReportStruct.f53258i = 2;
        } else if (iOrdinal == 2) {
            emojiResReportStruct.f53258i = 3;
        } else if (iOrdinal == 4) {
            emojiResReportStruct.f53258i = 5;
        } else if (iOrdinal == 5) {
            emojiResReportStruct.f53258i = 6;
        } else if (iOrdinal == 6) {
            emojiResReportStruct.f53258i = 7;
        }
        return gVar;
    }

    public final boolean g(r6 r6Var) {
        z7 z7Var;
        try {
            mv0.g gVarB = t.b(r6Var);
            z7 z7VarA = null;
            if (gVarB == null) {
                m2.e("MicroMsg.emoji.EmojiResUpdateMgr", "parserEmojiEggConfig: error null", null);
                return false;
            }
            m2.j("MicroMsg.emoji.EmojiResUpdateMgr", "parserEmojiEggConfig: %s", Integer.valueOf(gVarB.f307228d.size()));
            synchronized (this) {
                this.f206133b = gVarB;
            }
            String str = c() + "/egg";
            if (str != null) {
                z7VarA = z7.a(str);
            }
            if (z7VarA == null) {
                z7Var = new z7(null, null, e8.k("config.conf", false, false), null, null);
            } else {
                z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, e8.k(z7VarA.f199965f + "/config.conf", false, false), z7VarA.f199966g, z7VarA.f199967h);
            }
            f206130f = t.d(z7Var.toString());
            j1.u().d().x(y2.USERINFO_EMOJI_EGG_INT, Integer.valueOf(f206130f));
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.emoji.EmojiResUpdateMgr", e16, "", new Object[0]);
            return false;
        }
    }

    public void h(CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent, boolean z16) {
        z7 z7Var;
        b0 b0Var;
        z7 z7Var2;
        i iVar = i.EMOJI;
        int iB = b(iVar);
        iq.g gVarF = f(iVar);
        boolean zA = a(checkResUpdateCacheFileEvent.f51400g.f214048c, "temp");
        String str = c() + "/temp";
        z7 z7VarA = str == null ? null : z7.a(str);
        if (z7VarA == null) {
            z7Var = new z7(null, null, e8.k("config.conf", false, false), null, null);
        } else {
            z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, e8.k(z7VarA.f199965f + "/config.conf", false, false), z7VarA.f199966g, z7VarA.f199967h);
        }
        int iD = t.d(z7Var.toString());
        EmojiResReportStruct emojiResReportStruct = gVarF.f271886a;
        emojiResReportStruct.f53256g = iB;
        emojiResReportStruct.f53257h = iD;
        gVarF.b(zA);
        EmojiResReportStruct emojiResReportStruct2 = gVarF.f271886a;
        emojiResReportStruct2.f53255f = 0;
        emojiResReportStruct2.k();
        if (!zA) {
            m2.j("MicroMsg.emoji.EmojiResUpdateMgr", "updateEmoji unzip file failed.", null);
            return;
        }
        w6.f(c() + "/newemoji");
        w6.w(c() + "/temp", c() + "/newemoji");
        r6 r6Var = new r6(new r6(c(), "newemoji"), "newemoji-config.xml");
        if (!r6Var.m()) {
            m2.j("MicroMsg.emoji.EmojiResUpdateMgr", "updateEmoji config don't exist.", null);
            return;
        }
        ArrayList arrayListC = t.c(r6Var);
        iq.g gVarF2 = f(iVar);
        gVarF2.a(!arrayListC.isEmpty());
        int size = arrayListC.size();
        EmojiResReportStruct emojiResReportStruct3 = gVarF2.f271886a;
        emojiResReportStruct3.f53255f = size;
        emojiResReportStruct3.k();
        if (!arrayListC.isEmpty()) {
            ((h) ((gz.g) ((qt1.s) n0.c(qt1.s.class))).aa()).getClass();
            ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4 r4VarF = r4.f();
            synchronized (r4VarF.f183736a) {
                b0Var = r4VarF.f183746k;
            }
            if (b0Var.x0(arrayListC)) {
                EmojiConfigEvent emojiConfigEvent = new EmojiConfigEvent();
                emojiConfigEvent.f51447g.f213646a = 1;
                emojiConfigEvent.e();
                String str2 = c() + "/newemoji";
                z7 z7VarA2 = str2 != null ? z7.a(str2) : null;
                if (z7VarA2 == null) {
                    z7Var2 = new z7(null, null, e8.k("config.conf", false, false), null, null);
                } else {
                    z7Var2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, e8.k(z7VarA2.f199965f + "/config.conf", false, false), z7VarA2.f199966g, z7VarA2.f199967h);
                }
                f206127c = t.d(z7Var2.toString());
                j1.u().d().x(y2.USERINFO_EMOJI_NEW_EMOJI_INT, Integer.valueOf(f206127c));
            }
        }
        r rVar = (r) n0.c(r.class);
        s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
        ((qw.a) rVar).sa(s2Var.f214046a, s2Var.f214047b, s2Var.f214049d);
    }
}
