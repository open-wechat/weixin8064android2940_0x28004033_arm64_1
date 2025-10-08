package lp3;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.k8;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class s0 implements es2.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashSet f299145d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f299146e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f299147f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x0 f299148g;

    public s0(x0 x0Var, HashSet hashSet, long j16, long j17) {
        this.f299148g = x0Var;
        this.f299145d = hashSet;
        this.f299146e = j16;
        this.f299147f = j17;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        List<fs2.w> list = uVar.f233130e;
        HashSet hashSet = this.f299145d;
        x0 x0Var = this.f299148g;
        if (list != null) {
            for (fs2.w wVar : list) {
                hashSet.remove(wVar.f233145e);
                x0Var.f299181h.add(wVar.f233145e);
            }
        }
        Iterator it = hashSet.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            long j16 = this.f299146e;
            if (!zHasNext) {
                m2.j("MicroMsg.UnfamiliarContactEngine", "[getHalfYearNotChatInfo] query:%s cost:%sms", Long.valueOf(j16), Long.valueOf(System.currentTimeMillis() - this.f299147f));
                x0Var.f299177d.countDown();
                return;
            }
            String str = (String) it.next();
            k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
            Cursor cursorA = k8VarKa.f183579r.a("SELECT COUNT(*) FROM " + k8VarKa.ya(str) + " WHERE" + k8VarKa.Ba(str) + "AND type = 50 AND createTime >= " + j16 + " AND createTime <= " + System.currentTimeMillis() + " LIMIT 1", null, 2);
            int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
            cursorA.close();
            if (i16 > 0) {
                m2.j("MicroMsg.UnfamiliarContactEngine", "[getHalfYearNotChatInfo] talker:%s voipCount:%s", str, Integer.valueOf(i16));
            } else {
                Cursor cursorFa = ((u1) ((i3) j1.s(i3.class))).Ka().fa(str, this.f299146e, System.currentTimeMillis(), true, 1);
                if (cursorFa.getCount() > 0) {
                    Cursor cursorFa2 = ((u1) ((i3) j1.s(i3.class))).Ka().fa(str, this.f299146e, System.currentTimeMillis(), false, 1);
                    if (cursorFa2.getCount() <= 0) {
                        x0Var.f299181h.add(str);
                    }
                    cursorFa2.close();
                } else {
                    x0Var.f299181h.add(str);
                }
                cursorFa.close();
            }
        }
    }
}
