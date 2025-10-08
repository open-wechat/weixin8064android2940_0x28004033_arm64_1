package vl1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.wcdb.database.SQLiteDatabaseCorruptException;
import java.util.List;
import java.util.concurrent.Callable;
import ph5.p0;

/* loaded from: classes10.dex */
public final class p implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wl1.c f384264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f384265e;

    public p(wl1.c cVar, i8 i8Var) {
        this.f384264d = cVar;
        this.f384265e = i8Var;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        p0 p0Var = p0.f327427d;
        i8 i8Var = this.f384265e;
        try {
            xu4.f.p();
            List listB = this.f384264d.b(i8Var);
            Long lValueOf = Long.valueOf(i8Var.getMsgId());
            if (listB == null) {
                listB = p0Var;
            }
            return new oh5.l(lValueOf, listB);
        } catch (SQLiteDatabaseCorruptException unused) {
            m2.e("MicroMsg.CalcWxNewService", "getIndicesByMsgInfo DB Corrupt", null);
            return new oh5.l(Long.valueOf(i8Var.getMsgId()), p0Var);
        }
    }
}
