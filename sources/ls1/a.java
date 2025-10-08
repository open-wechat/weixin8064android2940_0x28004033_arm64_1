package ls1;

import android.util.Pair;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f300221a = false;

    /* renamed from: b, reason: collision with root package name */
    public long f300222b;

    /* renamed from: c, reason: collision with root package name */
    public Pair f300223c;

    /* renamed from: d, reason: collision with root package name */
    public Pair f300224d;

    /* renamed from: e, reason: collision with root package name */
    public Pair f300225e;

    public void a() throws d {
        Pair pair;
        boolean z16 = this.f300221a;
        if (!z16 || (pair = this.f300223c) == null || this.f300224d == null || this.f300225e == null) {
            throw new RuntimeException("ApkSectionInfo paramters is not valid : " + toString());
        }
        if (!z16) {
            throw null;
        }
        if (!(((long) ((ByteBuffer) pair.first).remaining()) + ((Long) this.f300223c.second).longValue() == ((Long) this.f300224d.second).longValue() && ((long) ((ByteBuffer) this.f300224d.first).remaining()) + ((Long) this.f300224d.second).longValue() == ((Long) this.f300225e.second).longValue() && ((long) ((ByteBuffer) this.f300225e.first).remaining()) + ((Long) this.f300225e.second).longValue() == this.f300222b)) {
            throw new RuntimeException("ApkSectionInfo paramters is not valid : " + toString());
        }
        Pair pair2 = this.f300225e;
        long jD = e.d((ByteBuffer) pair2.first, ((Long) pair2.second).longValue());
        if (jD == ((Long) this.f300224d.second).longValue()) {
            return;
        }
        throw new RuntimeException("CentralDirOffset mismatch , EocdCentralDirOffset : " + jD + ", centralDirOffset : " + this.f300224d.second);
    }

    public String toString() {
        return "lowMemory : " + this.f300221a + "\n apkSize : " + this.f300222b + "\n contentEntry : null\n schemeV2Block : " + this.f300223c + "\n centralDir : " + this.f300224d + "\n eocd : " + this.f300225e;
    }
}
