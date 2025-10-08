package i9;

import com.tencent.wcdb.core.Database;
import java.io.File;
import java.util.TreeSet;

/* loaded from: classes8.dex */
public final class n {

    /* renamed from: a */
    public final int f268445a;

    /* renamed from: b */
    public final String f268446b;

    /* renamed from: c */
    public final TreeSet f268447c = new TreeSet();

    /* renamed from: d */
    public long f268448d;

    public n(int i16, String str, long j16) {
        this.f268445a = i16;
        this.f268446b = str;
        this.f268448d = j16;
    }

    public long a(long j16, long j17) {
        s sVarB = b(j16);
        boolean z16 = !sVarB.f268441g;
        long j18 = sVarB.f268440f;
        if (z16) {
            if (j18 == -1) {
                j18 = Database.DictDefaultMatchValue;
            }
            return -Math.min(j18, j17);
        }
        long j19 = j16 + j17;
        long jMax = sVarB.f268439e + j18;
        if (jMax < j19) {
            for (s sVar : this.f268447c.tailSet(sVarB, false)) {
                long j26 = sVar.f268439e;
                if (j26 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j26 + sVar.f268440f);
                if (jMax >= j19) {
                    break;
                }
            }
        }
        return Math.min(jMax - j16, j17);
    }

    public s b(long j16) {
        s sVar = new s(this.f268446b, j16, -1L, -9223372036854775807L, null);
        TreeSet treeSet = this.f268447c;
        s sVar2 = (s) treeSet.floor(sVar);
        if (sVar2 != null && sVar2.f268439e + sVar2.f268440f > j16) {
            return sVar2;
        }
        s sVar3 = (s) treeSet.ceiling(sVar);
        return sVar3 == null ? new s(this.f268446b, j16, -1L, -9223372036854775807L, null) : new s(this.f268446b, j16, sVar3.f268439e - j16, -9223372036854775807L, null);
    }

    public s c(s sVar) throws a {
        TreeSet treeSet = this.f268447c;
        j9.a.d(treeSet.remove(sVar));
        int i16 = this.f268445a;
        j9.a.d(sVar.f268441g);
        long jCurrentTimeMillis = System.currentTimeMillis();
        File fileC = s.c(sVar.f268442h.getParentFile(), i16, sVar.f268439e, jCurrentTimeMillis);
        s sVar2 = new s(sVar.f268438d, sVar.f268439e, sVar.f268440f, jCurrentTimeMillis, fileC);
        File file = sVar.f268442h;
        if (file.renameTo(fileC)) {
            treeSet.add(sVar2);
            return sVar2;
        }
        throw new a("Renaming of " + file + " to " + fileC + " failed.");
    }
}
