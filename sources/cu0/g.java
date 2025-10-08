package cu0;

import android.database.Cursor;
import bu0.b1;
import bu0.e2;
import bu0.x2;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import ht4.t0;
import ht4.x0;
import ht4.y0;
import nt0.b2;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class g extends ht4.l0 implements x0 {

    /* renamed from: f */
    public static final String[] f206033f = {ht4.l0.getCreateSQLs(b.W, "BizChatConversation")};

    /* renamed from: d */
    public final ht4.i0 f206034d;

    /* renamed from: e */
    public final t0 f206035e;

    public g(ht4.i0 i0Var) {
        boolean z16;
        super(i0Var, b.W, "BizChatConversation", null);
        this.f206035e = new d(this);
        this.f206034d = i0Var;
        ((rd5.t0) rd5.t0.f344539d).j(new c(this, i0Var), 30000L);
        Cursor cursorA = i0Var.a("PRAGMA table_info( BizChatConversation)", null, 2);
        while (true) {
            if (!cursorA.moveToNext()) {
                z16 = false;
                break;
            }
            int columnIndex = cursorA.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            if (columnIndex >= 0 && "flag".equalsIgnoreCase(cursorA.getString(columnIndex))) {
                z16 = true;
                break;
            }
        }
        cursorA.close();
        if (!z16) {
            i0Var.i("BizChatConversation", "update BizChatConversation set flag = lastMsgTime");
        }
        ((u1) ((i3) j1.s(i3.class))).fa().a(this);
    }

    public static long e1(b bVar, int i16, long j16) {
        if (bVar == null) {
            return 0L;
        }
        if (j16 == 0) {
            boolean z16 = x8.f182599a;
            j16 = System.currentTimeMillis();
        }
        return i16 != 2 ? i16 != 3 ? i16 != 4 ? g1(bVar, j16) : g1(bVar, j16) & 4611686018427387904L : g1(bVar, j16) & (-4611686018427387905L) : g1(bVar, j16) | 4611686018427387904L;
    }

    public static long g1(b bVar, long j16) {
        return (j16 & 72057594037927935L) | (bVar.field_flag & (-72057594037927936L));
    }

    public boolean G0(String str) {
        String str2 = "delete from BizChatConversation where brandUserName = '" + str + "' ";
        boolean zI = this.f206034d.i("BizChatConversation", str2);
        m2.j("MicroMsg.BizConversationStorage", "deleteByBrandUserName sql %s,%s", str2, Boolean.valueOf(zI));
        if (zI) {
            b bVar = new b();
            e eVar = new e();
            eVar.f206024a = -1L;
            eVar.f206025b = bVar;
            t0 t0Var = this.f206035e;
            t0Var.d(eVar);
            t0Var.c();
        }
        return zI;
    }

    public boolean G1(long j16) {
        b bVarR0 = R0(j16);
        boolean zI = this.f206034d.i("BizChatConversation", "update BizChatConversation set flag = " + e1(bVarR0, 3, bVarR0.field_lastMsgTime) + " where bizChatId = " + bVarR0.field_bizChatId);
        if (zI) {
            b bVarR02 = R0(bVarR0.field_bizChatId);
            e eVar = new e();
            eVar.f206024a = bVarR02.field_bizChatId;
            eVar.f206025b = bVarR02;
            t0 t0Var = this.f206035e;
            t0Var.d(eVar);
            t0Var.c();
        }
        return zI;
    }

    public boolean J1(b bVar) {
        if (bVar == null) {
            m2.s("MicroMsg.BizConversationStorage", "update wrong argument", null);
            return false;
        }
        boolean zReplace = super.replace(bVar);
        m2.j("MicroMsg.BizConversationStorage", "BizChatConversationStorage update res:%s", Boolean.valueOf(zReplace));
        if (zReplace) {
            r.r(x2.ya().G0(bVar.field_bizChatId));
            e eVar = new e();
            eVar.f206024a = bVar.field_bizChatId;
            eVar.f206025b = bVar;
            t0 t0Var = this.f206035e;
            t0Var.d(eVar);
            t0Var.c();
        }
        return zReplace;
    }

    public boolean K1(long j16) {
        b bVarR0 = R0(j16);
        if (bVarR0.field_unReadCount == 0 && bVarR0.field_bizChatId == j16) {
            return true;
        }
        bVarR0.field_unReadCount = 0;
        bVarR0.field_atCount = 0;
        bVarR0.field_atAll = 0;
        J1(bVarR0);
        return true;
    }

    public boolean O0(long j16) {
        b bVarR0 = R0(j16);
        boolean zDelete = super.delete(bVarR0, "bizChatId");
        if (zDelete) {
            e eVar = new e();
            eVar.f206024a = bVarR0.field_bizChatId;
            eVar.f206025b = bVarR0;
            t0 t0Var = this.f206035e;
            t0Var.d(eVar);
            t0Var.c();
        }
        return zDelete;
    }

    public b R0(long j16) {
        b bVar = new b();
        bVar.field_bizChatId = j16;
        super.get(bVar, new String[0]);
        return bVar;
    }

    public Cursor S0(String str) {
        return this.f206034d.j("select * from BizChatConversation where brandUserName = '" + str + "' order by flag desc , lastMsgTime desc", null);
    }

    public int d1(String str) {
        Cursor cursorA = this.f206034d.a("select count(*) from BizChatConversation where brandUserName = '" + str + "' ", null, 2);
        if (cursorA != null) {
            i = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
            cursorA.close();
        }
        return i;
    }

    public void finalize() {
        ((u1) ((i3) j1.s(i3.class))).fa().e(this);
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        m2.j("MicroMsg.BizConversationStorage", "onNotifyChange", null);
        if (obj == null || !(obj instanceof String)) {
            return;
        }
        String str = (String) obj;
        if (!bu0.z.f(str) || b2.H(str)) {
            return;
        }
        r.b(str, true, null);
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: m1 */
    public boolean insert(b bVar) {
        if (bVar == null) {
            m2.s("MicroMsg.BizConversationStorage", "insert wrong argument", null);
            return false;
        }
        boolean zInsert = super.insert(bVar);
        m2.j("MicroMsg.BizConversationStorage", "BizChatConversationStorage insert res:%s", Boolean.valueOf(zInsert));
        if (zInsert) {
            e eVar = new e();
            eVar.f206024a = bVar.field_bizChatId;
            eVar.f206025b = bVar;
            t0 t0Var = this.f206035e;
            t0Var.d(eVar);
            t0Var.c();
        }
        return zInsert;
    }

    public boolean r1(b bVar) {
        if (bVar != null) {
            return e1(bVar, 4, 0L) != 0;
        }
        m2.e("MicroMsg.BizConversationStorage", "isPlacedTop failed, conversation null", null);
        return false;
    }

    public boolean v1(long j16) {
        R0(j16);
        b bVarR0 = R0(j16);
        boolean zI = this.f206034d.i("BizChatConversation", "update BizChatConversation set flag = " + e1(bVarR0, 2, bVarR0.field_lastMsgTime) + " where bizChatId = " + bVarR0.field_bizChatId);
        if (zI) {
            b bVarR02 = R0(bVarR0.field_bizChatId);
            e eVar = new e();
            eVar.f206024a = bVarR02.field_bizChatId;
            eVar.f206025b = bVarR02;
            t0 t0Var = this.f206035e;
            t0Var.d(eVar);
            t0Var.c();
        }
        return zI;
    }

    public void x0(b bVar, int i16, int i17) {
        int i18 = bVar.field_msgCount;
        if (i18 == 0) {
            if (!x8.K0(bVar.field_brandUserName)) {
                bVar.field_msgCount = ((b1) ((e2) bv4.n0.c(e2.class))).fa(null).o(bVar.field_brandUserName, bVar.field_bizChatId);
            }
            m2.j("MicroMsg.BizConversationStorage", "getMsgCount from message table", null);
        } else if (i16 > 0) {
            int i19 = i18 - i16;
            bVar.field_msgCount = i19;
            if (i19 < 0) {
                m2.e("MicroMsg.BizConversationStorage", "msg < 0 ,some path must be ignore!", null);
                bVar.field_msgCount = 0;
            }
        } else if (i17 > 0) {
            bVar.field_msgCount = i18 + i17;
        }
        m2.j("MicroMsg.BizConversationStorage", "countMsg %d talker :%s deleteCount:%d insertCount:%d", Integer.valueOf(bVar.field_msgCount), Long.valueOf(bVar.field_bizChatId), Integer.valueOf(i16), Integer.valueOf(i17));
    }
}
