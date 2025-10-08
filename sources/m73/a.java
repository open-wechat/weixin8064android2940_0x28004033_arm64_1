package m73;

import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import sn0.p;

/* loaded from: classes7.dex */
public class a extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f303019e = {l0.getCreateSQLs(b.f303023x, "MsgQuote")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f303020f = {"CREATE INDEX IF NOT EXISTS quotedMsgSvrIdIndex ON MsgQuote ( quotedMsgSvrId )", "CREATE INDEX IF NOT EXISTS quotedMsgLocalIdTalkerIndex ON MsgQuote ( msgId,quotedMsgTalker ) "};

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f303021g = {"DROP INDEX IF EXISTS quotedMsgLocalIdIndex", "CREATE INDEX IF NOT EXISTS quotedMsgSvrIdIndex ON MsgQuote ( quotedMsgSvrId )", "CREATE INDEX IF NOT EXISTS quotedMsgSvrIdTalkerIndex ON MsgQuote ( quotedMsgSvrId,quotedMsgTalker ) ", "CREATE INDEX IF NOT EXISTS quotedMsgLocalIdTalkerIndex ON MsgQuote ( msgId,quotedMsgTalker ) "};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f303022d;

    public a(i0 i0Var, String[] strArr) {
        super(i0Var, b.f303023x, "MsgQuote", strArr);
        this.f303022d = i0Var;
    }

    public b G0(String str, long j16) {
        if (j16 <= 0) {
            m2.e("MicroMsg.msgquote.MsgQuoteStorage", "quotedMsgId:%s", Long.valueOf(j16));
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (p.T0.a("MsgQuote")) {
            Cursor cursorL = this.f303022d.l("MsgQuote", b.f303023x.f264827c, "quotedMsgId=? and quotedMsgTalker=?", new String[]{j16 + "", str}, null, null, null);
            if (cursorL == null) {
                return null;
            }
            while (cursorL.moveToNext()) {
                b bVar = new b();
                bVar.convertFrom(cursorL);
                bVar.field_quotedMsgTalker = str;
                arrayList.add(bVar);
            }
            cursorL.close();
        } else {
            Cursor cursorL2 = this.f303022d.l("MsgQuote", b.f303023x.f264827c, "quotedMsgId=?", new String[]{j16 + ""}, null, null, null);
            if (cursorL2 == null) {
                return null;
            }
            while (cursorL2.moveToNext()) {
                b bVar2 = new b();
                bVar2.convertFrom(cursorL2);
                arrayList.add(bVar2);
            }
            cursorL2.close();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (b) arrayList.get(0);
    }

    public b O0(String str, long j16) {
        if (j16 <= 0) {
            m2.e("MicroMsg.msgquote.MsgQuoteStorage", "quotedMsgSvrId:%s", Long.valueOf(j16));
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (p.T0.a("MsgQuote")) {
            Cursor cursorL = this.f303022d.l("MsgQuote", b.f303023x.f264827c, "quotedMsgSvrId=? and quotedMsgTalker=?", new String[]{j16 + "", str}, null, null, null);
            if (cursorL == null) {
                return null;
            }
            while (cursorL.moveToNext()) {
                b bVar = new b();
                bVar.convertFrom(cursorL);
                bVar.field_quotedMsgTalker = str;
                arrayList.add(bVar);
            }
            cursorL.close();
        } else {
            Cursor cursorL2 = this.f303022d.l("MsgQuote", b.f303023x.f264827c, "quotedMsgSvrId=?", new String[]{j16 + ""}, null, null, null);
            if (cursorL2 == null) {
                return null;
            }
            while (cursorL2.moveToNext()) {
                b bVar2 = new b();
                bVar2.convertFrom(cursorL2);
                arrayList.add(bVar2);
            }
            cursorL2.close();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (b) arrayList.get(0);
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public boolean insert(b bVar) {
        if (bVar == null) {
            return false;
        }
        if (TextUtils.isEmpty(bVar.field_quotedMsgTalker)) {
            bVar.field_quotedMsgTalker = "";
        }
        p.a6(bVar.field_quotedMsgId, bVar.field_quotedMsgTalker);
        p.a6(bVar.field_msgId, bVar.field_quotedMsgTalker);
        bVar.field_status = 0;
        return super.insert(bVar);
    }

    public boolean S0(b bVar) {
        if (bVar == null) {
            return false;
        }
        if (TextUtils.isEmpty(bVar.field_quotedMsgTalker)) {
            bVar.field_quotedMsgTalker = "";
        }
        p.a6(bVar.field_quotedMsgId, bVar.field_quotedMsgTalker);
        p.a6(bVar.field_msgId, bVar.field_quotedMsgTalker);
        return super.insert(bVar);
    }

    public boolean d1(b bVar) {
        if (bVar == null) {
            return false;
        }
        if (TextUtils.isEmpty(bVar.field_quotedMsgTalker)) {
            bVar.field_quotedMsgTalker = "";
        }
        p.a6(bVar.field_quotedMsgId, bVar.field_quotedMsgTalker);
        p.a6(bVar.field_msgId, bVar.field_quotedMsgTalker);
        return update(bVar.systemRowid, bVar);
    }

    public b x0(String str, long j16) {
        if (j16 <= 0) {
            m2.e("MicroMsg.msgquote.MsgQuoteStorage", "getMsgQuteByMsgId:%s", Long.valueOf(j16));
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (p.T0.a("MsgQuote")) {
            Cursor cursorL = this.f303022d.l("MsgQuote", b.f303023x.f264827c, "msgId=? and quotedMsgTalker=?", new String[]{j16 + "", str}, null, null, null);
            if (cursorL == null) {
                return null;
            }
            while (cursorL.moveToNext()) {
                b bVar = new b();
                bVar.convertFrom(cursorL);
                bVar.field_quotedMsgTalker = str;
                arrayList.add(bVar);
            }
            cursorL.close();
        } else {
            Cursor cursorL2 = this.f303022d.l("MsgQuote", b.f303023x.f264827c, "msgId=?", new String[]{j16 + ""}, null, null, null);
            if (cursorL2 == null) {
                return null;
            }
            while (cursorL2.moveToNext()) {
                b bVar2 = new b();
                bVar2.convertFrom(cursorL2);
                arrayList.add(bVar2);
            }
            cursorL2.close();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (b) arrayList.get(0);
    }
}
