package fz4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.w8;
import java.util.List;
import nt0.n8;

/* loaded from: classes7.dex */
public class i implements n {

    /* renamed from: a, reason: collision with root package name */
    public final String f234432a;

    /* renamed from: b, reason: collision with root package name */
    public Cursor f234433b;

    /* renamed from: c, reason: collision with root package name */
    public final int f234434c;

    /* renamed from: d, reason: collision with root package name */
    public final int f234435d;

    /* renamed from: e, reason: collision with root package name */
    public final long f234436e;

    /* renamed from: f, reason: collision with root package name */
    public final long f234437f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f234438g;

    public i(String str, int i16, int i17) {
        this.f234432a = str;
        this.f234434c = i16;
        this.f234435d = i17;
    }

    @Override // fz4.n
    public int a() {
        return this.f234435d;
    }

    @Override // fz4.n
    public void b(hy4.n nVar) {
        String str;
        boolean z16 = this.f234438g;
        String str2 = "";
        Cursor cursor = null;
        String str3 = this.f234432a;
        if (z16) {
            w8 w8Var = (w8) n8.b().w();
            w8Var.getClass();
            try {
                StringBuilder sb6 = new StringBuilder("SELECT * FROM ( SELECT * FROM message AS MESSAGE INNER JOIN NotifyMessageRecord AS NOTIFY_RECORD ON MESSAGE.msgId = NOTIFY_RECORD.msgId WHERE NOTIFY_RECORD.talker = '");
                x8.n(str3);
                sb6.append(str3);
                sb6.append("'");
                long j16 = this.f234436e;
                if (j16 > 0) {
                    str = " AND MESSAGE.createTime >= " + j16;
                } else {
                    str = "";
                }
                sb6.append(str);
                long j17 = this.f234437f;
                if (j17 > 0) {
                    str2 = " AND MESSAGE.createTime <= " + j17;
                }
                sb6.append(str2);
                sb6.append(" ORDER BY MESSAGE.createTime DESC ) ORDER BY createTime ASC");
                Cursor cursorJ = w8Var.f183874d.j(sb6.toString(), null);
                if (cursorJ != null) {
                    cursorJ.moveToFirst();
                    cursor = cursorJ;
                }
            } catch (Exception e16) {
                m2.s("MicroMsg.NotifyMessageRecordStorage", "dz[getCursor] exception %s", e16.toString());
            }
            this.f234433b = cursor;
        } else {
            un0.e eVarW = n8.b().w();
            int i16 = this.f234434c;
            w8 w8Var2 = (w8) eVarW;
            w8Var2.getClass();
            try {
                StringBuilder sb7 = new StringBuilder("SELECT * FROM ( SELECT * FROM message AS MESSAGE INNER JOIN NotifyMessageRecord AS NOTIFY_RECORD ON MESSAGE.msgId = NOTIFY_RECORD.msgId WHERE NOTIFY_RECORD.talker = '");
                x8.n(str3);
                sb7.append(str3);
                sb7.append("'");
                sb7.append("");
                sb7.append(" ORDER BY MESSAGE.createTime DESC LIMIT ");
                sb7.append(i16);
                sb7.append(") ORDER BY createTime ASC");
                Cursor cursorJ2 = w8Var2.f183874d.j(sb7.toString(), null);
                if (cursorJ2 != null) {
                    cursorJ2.moveToFirst();
                    cursor = cursorJ2;
                }
            } catch (Exception e17) {
                m2.s("MicroMsg.NotifyMessageRecordStorage", "dz[getCursor] exception %s", e17.toString());
            }
            this.f234433b = cursor;
        }
        nVar.next();
    }

    @Override // fz4.n
    public void c(List list, m mVar) {
        try {
            this.f234433b.moveToFirst();
            while (!this.f234433b.isAfterLast()) {
                i8 i8Var = new i8();
                i8Var.convertFrom(this.f234433b);
                list.add(i8Var);
                this.f234433b.moveToNext();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ChattingLoader.ChattingSingleNotifyMsgDataSource", e16, "", new Object[0]);
        }
        ((hy4.e) mVar).a();
    }

    @Override // fz4.n
    public void close() {
        this.f234433b.close();
    }

    @Override // fz4.n
    public long d() {
        return 0L;
    }

    public i(String str, long j16, long j17, boolean z16) {
        this.f234432a = str;
        this.f234436e = j16;
        this.f234437f = j17;
        this.f234438g = z16;
    }
}
