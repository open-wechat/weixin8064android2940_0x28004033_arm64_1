package b64;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q f12828d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(q qVar) {
        super(0);
        this.f12828d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iE = kc.e();
        StringBuilder sb6 = new StringBuilder("select rowid, * from TextStatus where ExpireTime > ");
        String[] strArr = q.f12829f;
        sb6.append(iE);
        sb6.append(' ');
        Cursor cursorJ = this.f12828d.f12830d.j(sb6.toString(), null);
        kotlin.jvm.internal.o.f(cursorJ, "rawQuery(...)");
        while (cursorJ.moveToNext()) {
            f fVar = new f();
            fVar.convertFrom(cursorJ);
            concurrentHashMap.put(fVar.field_UserName, fVar);
        }
        cursorJ.close();
        m2.j("MicroMsg.TextStatus.TextStatusStorage", "init time " + (System.currentTimeMillis() - jCurrentTimeMillis) + " serverCurTime:" + iE + " size:" + Integer.valueOf(cursorJ.getCount()), null);
        return concurrentHashMap;
    }
}
