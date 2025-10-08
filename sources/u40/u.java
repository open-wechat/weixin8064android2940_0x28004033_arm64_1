package u40;

import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;

@cv4.b
/* loaded from: classes10.dex */
public final class u extends bv4.w implements v40.w {

    /* renamed from: d, reason: collision with root package name */
    public final String f369851d = "MicroMsg.DeviceFileExtInfoFeatureService";

    public void Ba(i8 i8Var, int i16) {
        if (i8Var == null || i8Var.getMsgId() <= 0 || x8.K0(i8Var.V0())) {
            return;
        }
        k43.d dVar = k43.d.f286250a;
        long msgId = i8Var.getMsgId();
        String strV0 = i8Var.V0();
        kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
        da5.l lVarB = dVar.b(msgId, strV0, i16);
        if (lVarB != null) {
            m2.e(this.f369851d, "[setFileDeleted] file not exist, msgId:" + i8Var.getMsgId() + ", talker:" + i8Var.V0() + ", path:" + lVarB.f209671c, null);
            lVarB.f209672d = Boolean.TRUE;
            dVar.e(lVarB);
        }
    }

    public void Ca(String str, long j16, int i16) {
        if (j16 <= 0 || x8.K0(str)) {
            return;
        }
        k43.d dVar = k43.d.f286250a;
        da5.l lVarB = dVar.b(j16, str == null ? "" : str, i16);
        if (lVarB != null) {
            m2.e(this.f369851d, "[setFileSaved] file not exist, msgId:" + j16 + ", talker:" + str + ", path:" + lVarB.f209671c, null);
            lVarB.f209674f = Boolean.TRUE;
            dVar.e(lVarB);
        }
    }

    public void Fa(String str, long j16, long j17, int i16) {
        if (j16 <= 0 || x8.K0(str)) {
            return;
        }
        k43.d dVar = k43.d.f286250a;
        da5.l lVarB = dVar.b(j16, str == null ? "" : str, i16);
        if (lVarB != null) {
            m2.e(this.f369851d, "setIdForUri, msgId:" + j16 + ", talker:" + str + ", path:" + lVarB.f209671c + ", uriId: " + j17, null);
            lVarB.f209675g = Long.valueOf(j17);
            dVar.e(lVarB);
        }
    }

    public void aa(i8 i8Var, int i16) {
        if (i8Var == null || i8Var.getMsgId() <= 0 || x8.K0(i8Var.V0())) {
            return;
        }
        m2.e(this.f369851d, "do delete, msgId:" + i8Var.getMsgId() + ", talker:" + i8Var.V0(), null);
        k43.d.f286250a.a(i8Var.getMsgId(), i8Var.V0(), Integer.valueOf(i16));
    }

    public int da(i8 i8Var, int i16) {
        if (i8Var != null && i8Var.getMsgId() > 0 && !x8.K0(i8Var.V0())) {
            k43.d dVar = k43.d.f286250a;
            long msgId = i8Var.getMsgId();
            String strV0 = i8Var.V0();
            kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
            da5.l lVarB = dVar.b(msgId, strV0, i16);
            if (lVarB != null) {
                Boolean saved = lVarB.f209674f;
                kotlin.jvm.internal.o.f(saved, "saved");
                if (saved.booleanValue()) {
                    return 4;
                }
                Boolean deleted = lVarB.f209672d;
                kotlin.jvm.internal.o.f(deleted, "deleted");
                return (deleted.booleanValue() || x8.K0(lVarB.f209671c)) ? 2 : 3;
            }
        }
        return 1;
    }

    public int fa(i8 i8Var, int i16) {
        if (i8Var != null && i8Var.getMsgId() > 0 && !x8.K0(i8Var.V0())) {
            k43.d dVar = k43.d.f286250a;
            long msgId = i8Var.getMsgId();
            String strV0 = i8Var.V0();
            kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
            da5.l lVarB = dVar.b(msgId, strV0, i16);
            if (lVarB != null) {
                Boolean deleted = lVarB.f209672d;
                kotlin.jvm.internal.o.f(deleted, "deleted");
                return (deleted.booleanValue() || x8.K0(lVarB.f209671c)) ? 2 : 3;
            }
        }
        return 1;
    }

    public String ga(i8 i8Var, int i16) {
        if (i8Var != null && i8Var.getMsgId() > 0 && !x8.K0(i8Var.V0())) {
            k43.d dVar = k43.d.f286250a;
            long msgId = i8Var.getMsgId();
            String strV0 = i8Var.V0();
            kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
            da5.l lVarB = dVar.b(msgId, strV0, i16);
            if (lVarB == null || x8.K0(lVarB.f209671c) || dVar.f(lVarB) != 0) {
                return null;
            }
            return lVarB.f209671c;
        }
        return null;
    }

    public oh5.l ma(i8 i8Var, int i16, PInt ret) {
        kotlin.jvm.internal.o.g(ret, "ret");
        if (i8Var != null) {
            if (i8Var.getMsgId() <= 0 || x8.K0(i8Var.V0())) {
                return new oh5.l(null, null);
            }
            k43.d dVar = k43.d.f286250a;
            long msgId = i8Var.getMsgId();
            String strV0 = i8Var.V0();
            kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
            da5.l lVarB = dVar.b(msgId, strV0, i16);
            if (lVarB != null) {
                if (x8.K0(lVarB.f209671c)) {
                    return new oh5.l(null, null);
                }
                int iF = dVar.f(lVarB);
                ret.value = iF;
                return (iF == 0 || iF == 1) ? new oh5.l(lVarB.f209671c, lVarB.f209675g) : new oh5.l(null, null);
            }
        }
        return new oh5.l(null, null);
    }

    public void sa(i8 i8Var, int i16, String str) {
        if (i8Var != null) {
            if (i8Var.getMsgId() <= 0 || x8.K0(i8Var.V0())) {
                m2.e(this.f369851d, "insertOrUpdate error, " + i8Var.getMsgId() + ", " + i8Var.V0() + ", filePath:" + str, null);
                return;
            }
            k43.d dVar = k43.d.f286250a;
            long msgId = i8Var.getMsgId();
            String strV0 = i8Var.V0();
            kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
            da5.l lVarB = dVar.b(msgId, strV0, i16);
            if (lVarB == null) {
                lVarB = new da5.l();
            }
            lVarB.f209669a = dVar.g(i8Var.getMsgId(), i8Var.V0(), Integer.valueOf(i16));
            lVarB.f209670b = i16;
            lVarB.f209671c = str;
            Boolean bool = Boolean.FALSE;
            lVarB.f209672d = bool;
            lVarB.f209674f = bool;
            dVar.e(lVarB);
        }
    }

    public void ya(i8 i8Var, int i16, String str, Long l16) {
        if (i8Var != null) {
            if (i8Var.getMsgId() <= 0 || x8.K0(i8Var.V0())) {
                m2.e(this.f369851d, "insertOrUpdate error, " + i8Var.getMsgId() + ", " + i8Var.V0() + ", filePath:" + str + ", uriId: " + l16, null);
                return;
            }
            k43.d dVar = k43.d.f286250a;
            long msgId = i8Var.getMsgId();
            String strV0 = i8Var.V0();
            kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
            da5.l lVarB = dVar.b(msgId, strV0, i16);
            if (lVarB == null) {
                lVarB = new da5.l();
            }
            lVarB.f209669a = dVar.g(i8Var.getMsgId(), i8Var.V0(), Integer.valueOf(i16));
            lVarB.f209670b = i16;
            lVarB.f209671c = str;
            Boolean bool = Boolean.FALSE;
            lVarB.f209672d = bool;
            lVarB.f209674f = bool;
            lVarB.f209675g = l16;
            dVar.e(lVarB);
        }
    }
}
