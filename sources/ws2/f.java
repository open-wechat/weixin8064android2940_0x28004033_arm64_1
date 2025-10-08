package ws2;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import rs2.s1;

/* loaded from: classes9.dex */
public class f extends com.tencent.mm.plugin.fts.ui.a {
    @Override // is2.k
    public int getType() {
        return 48;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.e l(int i16, long j16, is2.i iVar) {
        if (i16 >= iVar.f272334f.size() || i16 < 0) {
            return null;
        }
        fs2.w wVar = (fs2.w) iVar.f272334f.get(i16);
        fs2.e eVar = new fs2.e();
        if (wVar.f233145e.equals("create_chatroom\u200b")) {
            eVar.f233048c = 20;
            eVar.f233052g = String.valueOf(wVar.hashCode());
        } else {
            if (wVar.f233142b != 131075) {
                return null;
            }
            eVar.f233048c = 4;
            eVar.f233052g = String.valueOf(wVar.hashCode());
        }
        return eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0040  */
    @Override // com.tencent.mm.plugin.fts.ui.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public js2.g o(int r5, is2.i r6) {
        /*
            r4 = this;
            int r0 = r6.f272329a
            int r0 = r5 - r0
            int r0 = r0 + (-1)
            java.util.List r1 = r6.f272334f
            int r1 = r1.size()
            if (r0 >= r1) goto L40
            if (r0 < 0) goto L40
            java.util.List r1 = r6.f272334f
            java.lang.Object r1 = r1.get(r0)
            fs2.w r1 = (fs2.w) r1
            java.lang.String r2 = r1.f233145e
            java.lang.String r3 = "create_chatroom\u200b"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L2c
            rs2.x r1 = new rs2.x
            r1.<init>(r5)
            fs2.q r5 = r6.f272335g
            r1.f283907e = r5
            goto L41
        L2c:
            int r2 = r1.f233142b
            r3 = 131075(0x20003, float:1.83675E-40)
            if (r2 != r3) goto L40
            js2.g r5 = r4.p(r3, r5, r1, r6)
            int r2 = r1.f233142b
            int r1 = r1.f233143c
            r5.l(r2, r1)
            r1 = r5
            goto L41
        L40:
            r1 = 0
        L41:
            if (r1 == 0) goto L54
            int r5 = r0 + 1
            r1.f283912j = r5
            java.util.List r5 = r6.f272334f
            int r5 = r5.size()
            int r5 = r5 + (-1)
            if (r0 != r5) goto L54
            r5 = 0
            r1.f283906d = r5
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ws2.f.o(int, is2.i):js2.g");
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public js2.g p(int i16, int i17, fs2.w wVar, is2.i iVar) {
        s1 s1Var = new s1(i17);
        s1Var.f349152q = wVar;
        s1Var.f283907e = iVar.f272335g;
        s1Var.l(wVar.f233142b, wVar.f233143c);
        return s1Var;
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public fs2.c q(q3 q3Var, HashSet hashSet) {
        fs2.t tVar = new fs2.t();
        tVar.f233110b = 96;
        tVar.f233117i = 3;
        tVar.f233111c = this.f129688h;
        tVar.f233118j = hashSet;
        tVar.f233120l = hs2.a.f264698d;
        tVar.f233121m = this;
        tVar.f233122n = q3Var;
        return ((d0) ((es2.z) n0.c(es2.z.class))).ob(2, tVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.a
    public void s(fs2.u uVar, HashSet hashSet) {
        if (k(uVar.f233130e)) {
            is2.i iVar = new is2.i();
            List list = uVar.f233130e;
            iVar.f272334f = list;
            iVar.f272333e = -3;
            iVar.f272335g = uVar.f233129d;
            if (list.size() > 3) {
                if (((fs2.w) iVar.f272334f.get(3)).f233145e.equals("create_chatroom\u200b")) {
                    iVar.f272332d = iVar.f272334f.size() > 4;
                    iVar.f272334f = new ArrayList(iVar.f272334f.subList(0, 4));
                } else {
                    iVar.f272332d = true;
                    iVar.f272334f = new ArrayList(iVar.f272334f.subList(0, 3));
                }
            }
            this.f129690m.add(iVar);
        }
    }
}
