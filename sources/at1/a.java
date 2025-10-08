package at1;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.m;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import gl.k2;
import java.util.HashSet;
import java.util.LinkedList;
import lt4.d0;
import lt4.g0;
import lt4.i;
import lt4.i0;
import oh5.f0;
import ug0.o;

@cv4.b
/* loaded from: classes9.dex */
public final class a extends o implements mx.e {
    public lx.b Ca(String str, int i16, String str2, byte[] bArr) {
        m mVarC = n0.c(a.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        o oVar = (o) mVarC;
        if (!ug0.g.class.isAssignableFrom(bt1.b.class)) {
            throw new IllegalArgumentException(oVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(oVar.getViewModel(), new ug0.e(oVar)).a(bt1.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        bt1.b bVar = (bt1.b) ((ug0.g) c1VarA);
        if (str == null) {
            str = "";
        }
        return bVar.I3(str, 10000 + i16, str2, bArr);
    }

    public boolean Fa(String md52, long j16, String savePath, int i16) {
        kotlin.jvm.internal.o.g(md52, "md5");
        kotlin.jvm.internal.o.g(savePath, "savePath");
        m mVarC = n0.c(a.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        o oVar = (o) mVarC;
        if (!ug0.g.class.isAssignableFrom(bt1.b.class)) {
            throw new IllegalArgumentException(oVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(oVar.getViewModel(), new ug0.e(oVar)).a(bt1.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        i0 i0Var = k2.f250501n;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        i iVarD = k2.f250503p.j(md52).d(k2.f250504q.i(Long.valueOf(j16)));
        d0 d0VarG = k2.f250501n.g(linkedList);
        d0VarG.f300465d = iVarD;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        g0 g0VarA = d0VarG.a();
        dt1.a aVar = dt1.b.f215957m;
        lx.a aVar2 = (lx.a) g0VarA.o(aVar.a().L2(), lx.a.class);
        ct1.a aVar3 = ct1.a.f205874a;
        f0 f0Var = null;
        if (aVar2 != null) {
            if (w6.k(aVar2.getPath()) && w6.l(aVar2.getPath()) > 0 && w6.l(aVar2.getPath()) == aVar2.G0()) {
                if (aVar2.getPath().equals(savePath)) {
                    m2.s("MicroMsg.DupCheck.DupCheckStoragePLC", "get hit cache id:" + aVar2.F0() + ", but same path!!!", null);
                    aVar3.a(5, j16, aVar2.D0());
                    return true;
                }
                boolean z16 = w6.d(aVar2.getPath(), savePath, true) >= 0;
                if (z16) {
                    aVar3.a(3, j16, aVar2.D0());
                } else {
                    aVar3.a(4, j16, aVar2.D0());
                }
                m2.j("MicroMsg.DupCheck.DupCheckStoragePLC", "get hit cache id:" + aVar2.F0() + ", copy link to " + savePath + ", result: " + z16, null);
                return z16;
            }
            m2.j("MicroMsg.DupCheck.DupCheckStoragePLC", "get hit cache id:" + aVar2.F0() + ", but origin file deleted!!!", null);
            m2.j("MicroMsg.DupCheck.DupCheckStoragePLC", "remove the empty line, res:" + k2.y0(aVar2, false).a(aVar.a().L2()), null);
            aVar3.a(2, j16, aVar2.D0());
            f0Var = f0.f319900a;
        }
        if (f0Var != null) {
            return false;
        }
        aVar3.a(1, j16, i16);
        return false;
    }

    public lx.b Ia(String str, int i16, String str2, byte[] bArr) {
        m mVarC = n0.c(a.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        o oVar = (o) mVarC;
        if (!ug0.g.class.isAssignableFrom(bt1.b.class)) {
            throw new IllegalArgumentException(oVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(oVar.getViewModel(), new ug0.e(oVar)).a(bt1.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        bt1.b bVar = (bt1.b) ((ug0.g) c1VarA);
        if (str == null) {
            str = "";
        }
        return bVar.I3(str, 0 + i16, str2, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lx.b Ka(java.lang.String r19, int r20, java.lang.String r21, long r22, byte[] r24) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: at1.a.Ka(java.lang.String, int, java.lang.String, long, byte[]):lx.b");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0271  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lx.b Ma(java.lang.String r33, java.lang.String r34, java.lang.String r35, int r36, int r37, java.lang.String r38) {
        /*
            Method dump skipped, instructions count: 653
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: at1.a.Ma(java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String):lx.b");
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(bt1.b.class);
    }
}
