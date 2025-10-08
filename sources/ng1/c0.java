package ng1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import com.tencent.wcdb.core.Database;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes7.dex */
public class c0 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f311058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f311059e;

    public c0(d0 d0Var, int i16) {
        this.f311059e = d0Var;
        this.f311058d = i16;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "RecoverPCServer_recoverFromSdcard";
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        boolean z16;
        int iB;
        boolean z17 = x8.f182599a;
        System.currentTimeMillis();
        System.currentTimeMillis();
        lg1.c cVar = new lg1.c();
        cVar.a();
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        d0 d0Var = this.f311059e;
        int i16 = 0;
        for (qg1.w wVar : d0Var.f311062d) {
            try {
                iB = d0.b(d0Var, kg1.a.b() + "backupItem/" + kg1.a.c(wVar.f336866d) + wVar.f336866d, map, cVar, hashSet);
            } catch (Exception e16) {
                m2.e("MicroMsg.RecoverPCServer", "Thread.run err:" + e16.toString(), null);
                m2.n("MicroMsg.RecoverPCServer", e16, "", new Object[0]);
                m2.f("MicroMsg.RecoverPCServer", "recoverFromSdcard MMThread.run() " + e16.toString(), null);
            }
            if (iB < 0) {
                cVar.b();
                m2.s("MicroMsg.RecoverPCServer", "Thread has been canceled", null);
                return;
            } else {
                i16 += iB;
                d0Var.f(i16, this.f311058d);
                m2.j("MicroMsg.RecoverPCServer", "recover has done: %d", Integer.valueOf(i16));
            }
        }
        for (String str : map.keySet()) {
            i8 i8VarD6 = ((k8) pg1.k.g().h().g()).d6(str, " and not ( type = 10000 and isSend != 2 ) ");
            if (i8VarD6 != null) {
                int iIntValue = ((Integer) map.get(str)).intValue();
                String strV0 = i8VarD6.V0();
                m2.j("MicroMsg.BakOldTempStorageLogic", "talker:%s, addUnreadCount:%d", strV0, Integer.valueOf(iIntValue));
                p3 p3VarP = ((q3) pg1.k.g().h().d()).p(strV0);
                if (p3VarP == null || p3VarP.F0() <= i8VarD6.getCreateTime() || p3VarP.F0() == Database.DictDefaultMatchValue) {
                    if (p3VarP == null) {
                        m2.j("MicroMsg.BakOldTempStorageLogic", "updateConvFromLastMsg conversation is null.", null);
                        p3VarP = new p3(strV0);
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    p3VarP.P1(i8VarD6.J0());
                    p3VarP.b2(p3VarP.g1() + iIntValue);
                    p3VarP.n2(i8VarD6);
                    p3VarP.V1(Integer.toString(i8VarD6.getType()));
                    p3VarP.H1((i8VarD6.getCreateTime() & 72057594037927935L) | (p3VarP.O0() & 4611686018427387904L));
                    p3VarP.U1(0);
                    if (z16) {
                        ((q3) pg1.k.g().h().d()).I(p3VarP);
                    } else {
                        ((q3) pg1.k.g().h().d()).Y(p3VarP, strV0);
                    }
                } else {
                    m2.j("MicroMsg.BakOldTempStorageLogic", "updateConvFromLastMsg ignore(maybe the system time is bigger than normal)", null);
                }
            }
        }
        ((q3) pg1.k.g().h().d()).P();
        cVar.b();
        d0Var.f(100, 100);
        m2.j("MicroMsg.RecoverPCServer", "build temDB finish!", null);
        m2.b();
        pg1.k kVarG = pg1.k.g();
        b0 b0Var = new b0(this);
        kVarG.getClass();
        kVarG.c(new pg1.h(kVarG, b0Var), 10);
    }
}
