package qv;

import com.tencent.mm.sdk.platformtools.z2;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import xi1.b0;

/* loaded from: classes6.dex */
public final class a {
    public a(i iVar) {
    }

    public final String a(String str) {
        b0 b0VarA = xi1.a.f423967a.a(str);
        if (b0VarA == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(b0VarA.f423980c);
        sb6.append(b0VarA.f423978a);
        sb6.append(b0VarA.f423979b);
        String strA = z2.a(sb6.toString());
        o.f(strA, "getMD5String(...)");
        return strA;
    }
}
