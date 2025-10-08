package ez0;

import android.util.Pair;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class k implements f {

    /* renamed from: a, reason: collision with root package name */
    public String f224664a;

    /* renamed from: b, reason: collision with root package name */
    public long f224665b;

    /* renamed from: c, reason: collision with root package name */
    public long f224666c;

    /* renamed from: d, reason: collision with root package name */
    public long f224667d;

    /* renamed from: e, reason: collision with root package name */
    public long[] f224668e;

    /* renamed from: f, reason: collision with root package name */
    public int f224669f;

    /* renamed from: g, reason: collision with root package name */
    public List f224670g;

    /* renamed from: h, reason: collision with root package name */
    public List f224671h;

    /* renamed from: i, reason: collision with root package name */
    public int f224672i = 0;

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065 A[Catch: Exception -> 0x009f, all -> 0x00ef, TryCatch #1 {Exception -> 0x009f, blocks: (B:15:0x0051, B:21:0x0065, B:23:0x006f, B:25:0x0075, B:30:0x0083, B:33:0x0096, B:36:0x00a1, B:37:0x00af, B:18:0x005a), top: B:65:0x0051 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0095 -> B:38:0x00b4). Please report as a decompilation issue!!! */
    @Override // ez0.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(java.lang.String r11, long r12) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ez0.k.a(java.lang.String, long):boolean");
    }

    @Override // ez0.f
    public boolean b(int i16, int i17, PInt pInt, PInt pInt2) {
        long[] jArr = this.f224668e;
        if (jArr == null) {
            return false;
        }
        if (i16 < 0) {
            i16 = 0;
        }
        int length = jArr.length;
        if (i16 >= length || i17 >= length) {
            i16 = length - 2;
            i17 = length - 1;
        }
        long j16 = jArr[i16];
        long j17 = jArr[i17];
        if (i16 == 0) {
            pInt.value = 0;
            pInt2.value = (int) j17;
        } else {
            int i18 = (int) j16;
            pInt.value = i18;
            pInt2.value = ((int) j17) - i18;
        }
        return true;
    }

    @Override // ez0.f
    public int c() {
        return this.f224669f;
    }

    @Override // ez0.f
    public int d(int i16, int i17) {
        int i18 = 0;
        if (this.f224668e == null) {
            return 0;
        }
        long j16 = i16 + i17;
        int i19 = 0;
        while (true) {
            long[] jArr = this.f224668e;
            if (i18 >= jArr.length) {
                break;
            }
            long j17 = jArr[i18];
            if (j17 == j16) {
                return i18;
            }
            if (j17 < j16) {
                i19 = i18;
            } else if (j17 > j16) {
                break;
            }
            i18++;
        }
        return i19;
    }

    @Override // ez0.f
    public boolean e(int i16, PInt pInt, PInt pInt2) {
        boolean z16;
        List list;
        boolean z17 = false;
        try {
            list = this.f224671h;
        } catch (Exception e16) {
            m2.n("MicroMsg.Mp4Parser", e16, "seekVFrame seekTime[%d]", Integer.valueOf(i16));
        }
        if (list == null) {
            return false;
        }
        int size = ((ArrayList) list).size();
        long j16 = i16 * 1000 * 1000;
        pInt2.value = 0;
        pInt.value = 0;
        int i17 = 0;
        while (true) {
            z16 = true;
            if (i17 >= size) {
                break;
            }
            Pair pair = (Pair) ((ArrayList) this.f224671h).get(i17);
            if (((Long) pair.second).longValue() > j16) {
                pInt2.value = (int) ((((Long) pair.second).longValue() / 1000) / 1000);
                z17 = true;
                break;
            }
            pInt.value = (int) ((((Long) pair.second).longValue() / 1000) / 1000);
            i17++;
        }
        if (z17) {
            z16 = z17;
        } else {
            pInt.value = (int) ((((Long) ((Pair) ((ArrayList) this.f224671h).get(size - 1)).second).longValue() / 1000) / 1000);
            pInt2.value = i16;
        }
        m2.j("MicroMsg.Mp4Parser", "seek key Frame seekTime[%d] pre[%d] next[%d]", Integer.valueOf(i16), Integer.valueOf(pInt.value), Integer.valueOf(pInt2.value));
        return z16;
    }

    @Override // ez0.f
    public int f() {
        try {
            List list = this.f224671h;
            if (list == null) {
                return 0;
            }
            if (this.f224672i == 0) {
                this.f224672i = (int) ((((Long) ((Pair) ((ArrayList) list).get(((ArrayList) list).size() - 1)).second).longValue() / 1000) / 1000);
            }
            return this.f224672i;
        } catch (Exception e16) {
            m2.n("MicroMsg.Mp4Parser", e16, "get last key frame error.", new Object[0]);
            return 0;
        }
    }

    public final void g(RandomAccessFile randomAccessFile, long j16, byte[] bArr) throws IOException {
        randomAccessFile.seek(j16);
        o oVar = (o) c.b(randomAccessFile, bArr, a.f224617k);
        if (oVar != null) {
            oVar.f224682x = this.f224667d;
            oVar.f224681w = this.f224666c;
            oVar.m(randomAccessFile);
            this.f224668e = oVar.D;
            this.f224669f = r1.length - 2;
            this.f224670g = oVar.A;
            this.f224671h = oVar.B;
        }
    }

    public void h() {
        this.f224664a = null;
        this.f224668e = null;
        this.f224669f = 0;
        long j16 = 0;
        this.f224667d = j16;
        this.f224666c = j16;
        this.f224665b = j16;
        List list = this.f224670g;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        List list2 = this.f224671h;
        if (list2 != null) {
            ((ArrayList) list2).clear();
        }
        this.f224672i = 0;
    }

    @Override // ez0.f
    public void release() {
        h();
    }
}
