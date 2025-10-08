package w45;

import android.database.Cursor;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import gl.d4;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes7.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f388942d;

    /* renamed from: e */
    public final /* synthetic */ u f388943e;

    public q(u uVar, boolean z16) {
        this.f388943e = uVar;
        this.f388942d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f388943e;
        String[] strArr = uVar.f388951o;
        if (strArr != null && strArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : uVar.f388951o) {
                if (uVar.w(str)) {
                    arrayList.add(str);
                }
            }
            if (arrayList.size() > 0) {
                uVar.s(((o3) n8.b().r()).W((String[]) arrayList.toArray(new String[arrayList.size()]), uVar.f388953q, null, uVar.f388958v));
                return;
            } else {
                uVar.s(((o3) n8.b().r()).D());
                return;
            }
        }
        if (uVar.f388952p == null) {
            uVar.s(((o3) n8.b().r()).D());
            return;
        }
        if (!uVar.f388953q.equals("@all.chatroom.contact")) {
            uVar.s(n8.b().A().b(uVar.f388952p, uVar.f388953q, null, uVar.f388958v, false, false, true));
            return;
        }
        Cursor cursorB = this.f388942d ? n8.b().A().b(uVar.f388952p, "@micromsg.with.all.biz.qq.com.openim", null, uVar.f388958v, false, false, false) : n8.b().A().b(uVar.f388952p, "@micromsg.with.all.biz.qq.com", null, uVar.f388958v, false, false, false);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        while (cursorB.moveToNext()) {
            String string = cursorB.getString(cursorB.getColumnIndex(d4.COL_USERNAME));
            if (d3.E4(string)) {
                arrayList3.add(string);
            } else {
                arrayList2.add(string);
            }
        }
        if (!cursorB.isClosed()) {
            cursorB.close();
        }
        uVar.s((arrayList2.size() == 0 && arrayList3.size() == 0) ? ((o3) n8.b().r()).D() : n8.b().A().a(uVar.f388952p, arrayList2, null, arrayList3, uVar.f388958v));
    }
}
