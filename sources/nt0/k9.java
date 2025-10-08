package nt0;

import com.tencent.mm.autogen.events.DeleteMsgEvent;
import com.tencent.wcdb.database.SQLiteDatabase;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public class k9 implements Runnable {

    /* renamed from: d */
    public int f314301d = 100;

    /* renamed from: e */
    public final /* synthetic */ List f314302e;

    /* renamed from: f */
    public final /* synthetic */ long f314303f;

    /* renamed from: g */
    public final /* synthetic */ Runnable f314304g;

    public k9(List list, long j16, Runnable runnable) {
        this.f314302e = list;
        this.f314303f = j16;
        this.f314304g = runnable;
    }

    /* JADX WARN: Finally extract failed */
    public final void a() {
        SQLiteDatabase sQLiteDatabaseR = rg0.j1.u().f345459f.r();
        HashMap map = new HashMap();
        for (String str : this.f314302e) {
            DeleteMsgEvent deleteMsgEvent = new DeleteMsgEvent();
            dl.z3 z3Var = deleteMsgEvent.f51433g;
            z3Var.f214698a = Long.MIN_VALUE;
            z3Var.f214700c = str;
            z3Var.f214701d = 0;
            deleteMsgEvent.e();
        }
        try {
            sQLiteDatabaseR.beginTransaction();
            for (String str2 : this.f314302e) {
                com.tencent.mm.storage.i8 i8VarU6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().u6(str2, this.f314303f);
                long createTime = i8VarU6 == null ? 0L : i8VarU6.getCreateTime();
                map.put(str2, Long.valueOf(createTime));
                ((com.tencent.mm.storage.b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ma()).t0(str2, createTime);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "summerdel deleteMsgByTalker run currentThread[%s, %d] lastMsg[%s] lastMsgCreateTime[%s]", Thread.currentThread().getName(), Long.valueOf(Thread.currentThread().getId()), i8VarU6, Long.valueOf(createTime));
            }
            sQLiteDatabaseR.setTransactionSuccessful();
            sQLiteDatabaseR.endTransaction();
            if (sQLiteDatabaseR.inTransaction()) {
                sQLiteDatabaseR.endTransaction();
            }
            com.tencent.mm.sdk.platformtools.x3.h(this.f314304g);
            ((rd5.t0) rd5.t0.f344539d).h(new j9(this, map), "AsyncDeleteMessageStage2");
        } catch (Throwable th6) {
            if (sQLiteDatabaseR.inTransaction()) {
                sQLiteDatabaseR.endTransaction();
            }
            com.tencent.mm.sdk.platformtools.x3.h(this.f314304g);
            throw th6;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a();
        } catch (c e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgInfoStorageLogic", e16, "", new Object[0]);
        }
    }
}
