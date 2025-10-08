package m8;

import android.util.SparseArray;
import java.io.EOFException;

/* loaded from: classes15.dex */
public final class v implements g8.e {

    /* renamed from: d, reason: collision with root package name */
    public boolean f303288d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f303289e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f303290f;

    /* renamed from: g, reason: collision with root package name */
    public g8.g f303291g;

    /* renamed from: a, reason: collision with root package name */
    public final j9.a0 f303285a = new j9.a0(0);

    /* renamed from: c, reason: collision with root package name */
    public final j9.p f303287c = new j9.p(4096);

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f303286b = new SparseArray();

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    @Override // g8.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(g8.f r17, g8.k r18) throws java.lang.InterruptedException, java.io.EOFException {
        /*
            Method dump skipped, instructions count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m8.v.a(g8.f, g8.k):int");
    }

    @Override // g8.e
    public void d(g8.g gVar) {
        this.f303291g = gVar;
        gVar.n(new g8.l(-9223372036854775807L));
    }

    @Override // g8.e
    public boolean e(g8.f fVar) throws InterruptedException, EOFException {
        byte[] bArr = new byte[14];
        ((g8.b) fVar).b(bArr, 0, 14, false);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        g8.b bVar = (g8.b) fVar;
        bVar.a(bArr[13] & 7, false);
        bVar.b(bArr, 0, 3, false);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // g8.e
    public void release() {
    }

    @Override // g8.e
    public void seek(long j16, long j17) {
        this.f303285a.f278572c = -9223372036854775807L;
        int i16 = 0;
        while (true) {
            SparseArray sparseArray = this.f303286b;
            if (i16 >= sparseArray.size()) {
                return;
            }
            u uVar = (u) sparseArray.valueAt(i16);
            uVar.f303283f = false;
            uVar.f303278a.b();
            i16++;
        }
    }
}
