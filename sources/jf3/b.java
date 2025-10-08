package jf3;

import android.content.ContentValues;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import gl.l1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lt4.d0;
import lt4.h0;
import lt4.i0;
import lt4.v;
import nt0.kc;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Ljf3/b;", "Lcom/tencent/mm/sdk/storage/mvvm/MvvmStorage;", "Ljf3/a;", "Ljt4/b;", "dbProvider", "<init>", "(Ljt4/b;)V", "plugin-priority_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class b extends MvvmStorage<a> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(jt4.b dbProvider) {
        super(dbProvider);
        o.g(dbProvider, "dbProvider");
    }

    @Override // com.tencent.mm.sdk.storage.mvvm.MvvmStorage, ht4.a1
    /* renamed from: B3 */
    public String getF366429h() {
        return "MicroMsg.C2CPreDownloadStorage";
    }

    public final void L3(String msgItemId) {
        o.g(msgItemId, "msgItemId");
        i0 i0Var = l1.f250686u;
        i0Var.getClass();
        h0 h0VarJ = l1.f250687v.j(msgItemId);
        if (i0Var instanceof v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        m2.j("MicroMsg.C2CPreDownloadStorage", "deleteByMsgId >> msgItemId:" + msgItemId + ", result:" + new lt4.f(i0Var.c(), h0VarJ.c(), h0VarJ.e()).f(this.f182664g.L2()), null);
    }

    public final a M3(String msgItemId) {
        o.g(msgItemId, "msgItemId");
        h0 h0VarJ = l1.f250687v.j(msgItemId);
        d0 d0VarI = l1.f250686u.i();
        d0VarI.f300464c = "MicroMsg.C2CPreDownloadStorage";
        d0VarI.f300465d = h0VarJ;
        return (a) d0VarI.a().o(this.f182664g.L2(), a.class);
    }

    public final void N3(String msgItemId) {
        o.g(msgItemId, "msgItemId");
        ContentValues contentValues = new ContentValues();
        contentValues.put("MsgItemId", msgItemId);
        a aVar = (a) G3(contentValues, kotlin.jvm.internal.i0.a(a.class));
        if (aVar == null || aVar.y0() != 0) {
            return;
        }
        aVar.R0(kc.c());
        MvvmStorage.K3(this, aVar, false, false, 6, null);
    }

    public final void O3(String msgItemId, long j16) {
        o.g(msgItemId, "msgItemId");
        ContentValues contentValues = new ContentValues();
        contentValues.put("MsgItemId", msgItemId);
        a aVar = (a) G3(contentValues, kotlin.jvm.internal.i0.a(a.class));
        if (aVar != null) {
            aVar.c1(aVar.Q0() - j16);
            aVar.h1(aVar.I0() <= 0 ? 3 : 1);
            MvvmStorage.K3(this, aVar, false, false, 6, null);
        }
    }

    public final void P3(String msgItemId, int i16) {
        o.g(msgItemId, "msgItemId");
        ContentValues contentValues = new ContentValues();
        contentValues.put("MsgItemId", msgItemId);
        a aVar = (a) G3(contentValues, kotlin.jvm.internal.i0.a(a.class));
        if (aVar == null || aVar.P0() == 3) {
            return;
        }
        aVar.h1(i16);
        if (i16 == 3 || i16 == 5) {
            aVar.c1(0L);
        }
        MvvmStorage.K3(this, aVar, false, false, 6, null);
    }
}
