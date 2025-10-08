package y12;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a {
    public a(i iVar) {
    }

    public static b a(a aVar, long j16, String str, String str2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = 0;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            str2 = null;
        }
        String key = aVar.b(j16, str, str2);
        o.g(key, "key");
        jq1.d dVarA = jq1.c.f282100b.a().a(key);
        b bVar = dVarA instanceof b ? (b) dVarA : null;
        StringBuilder sb6 = new StringBuilder("[getCache] key:");
        sb6.append(key);
        sb6.append(" cache:");
        sb6.append(bVar != null);
        m2.j("FinderGetTopicInfoCache", sb6.toString(), null);
        return bVar;
    }

    public final String b(long j16, String str, String str2) {
        if (str == null || str.length() == 0) {
            str = v.t(j16);
        }
        String str3 = "6277_" + str;
        if (str2 == null || str2.length() == 0) {
            return str3;
        }
        return str3 + '_' + str2;
    }
}
