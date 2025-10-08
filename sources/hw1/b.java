package hw1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;
import qy1.d;
import wq4.ii0;

/* loaded from: classes8.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    public static b f265394b;

    /* renamed from: a, reason: collision with root package name */
    public String f265395a = null;

    public r4 a() {
        int iM = d.g().m();
        if (iM == 0) {
            m2.e("MicroMsg.ExptIdMMKV", "uin err [%d]", Integer.valueOf(iM));
            return null;
        }
        String str = iM + "_WxExptIdmmkv";
        if (!x8.D0(this.f265395a, str)) {
            m2.j("MicroMsg.ExptIdMMKV", "%s get mmkv change uin old[%s] new[%s]", hashCode() + "", this.f265395a, str);
            this.f265395a = str;
        }
        return r4.H(this.f265395a);
    }

    public List b() {
        String[] strArrB;
        LinkedList linkedList = new LinkedList();
        r4 r4VarA = a();
        if (r4VarA != null && (strArrB = r4VarA.b()) != null && strArrB.length > 0) {
            m2.j("MicroMsg.ExptIdMMKV", "mmkv keys length is [%d] ", Integer.valueOf(strArrB.length));
            for (int i16 = 0; i16 < strArrB.length; i16++) {
                ii0 ii0Var = new ii0();
                qy1.a aVarG = qy1.b.f().g(x8.O(strArrB[i16], 0));
                if (aVarG != null) {
                    ii0Var.f401602d = aVarG.f340896d;
                    ii0Var.f401603e = aVarG.f340897e;
                    ii0Var.f401604f = aVarG.f340898f;
                    ii0Var.f401605g = r4VarA.m(strArrB[i16]);
                    linkedList.add(ii0Var);
                }
            }
        }
        return linkedList;
    }
}
