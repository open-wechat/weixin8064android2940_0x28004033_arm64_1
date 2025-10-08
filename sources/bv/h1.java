package bv;

import android.content.res.Resources;
import android.database.Cursor;
import bu0.x2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.n1;

/* loaded from: classes7.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f18187d;

    public h1(i1 i1Var, Object obj) {
        this.f18187d = obj;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        if ((this.f18187d instanceof n1) && cv.w0.f206343a.j()) {
            cv.f0.f206210a.a();
            com.tencent.mm.storage.y0 y0Var = null;
            Cursor cursorA = x2.Sa().f183627d.a("SELECT * FROM BizTimeLineSingleMsgInfo order by createTime DESC limit 1", null, 0);
            if (cursorA.moveToFirst()) {
                y0Var = new com.tencent.mm.storage.y0();
                y0Var.convertFrom(cursorA);
            }
            cursorA.close();
            if (y0Var != null) {
                long j16 = y0Var.field_msgId;
                com.tencent.mm.storage.i1.f183471a = j16;
                a3.d().edit().putLong("biz_time_line_last_notify_msg_id", j16).apply();
            }
        }
    }
}
