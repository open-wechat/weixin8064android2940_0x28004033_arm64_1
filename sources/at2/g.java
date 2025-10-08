package at2;

import com.tencent.mm.sdk.platformtools.m2;
import e80.f1;
import e80.h1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.p0;

/* loaded from: classes10.dex */
public final class g extends e0.b {

    /* renamed from: a, reason: collision with root package name */
    public final int f9114a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9115b;

    public g(int i16, int i17) {
        this.f9114a = i16;
        this.f9115b = i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    @Override // e0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.content.Intent a(android.content.Context r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: at2.g.a(android.content.Context, java.lang.Object):android.content.Intent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f1 A[PHI: r6
  0x00f1: PHI (r6v9 java.lang.String) = (r6v5 java.lang.String), (r6v14 java.lang.String) binds: [B:44:0x00ea, B:47:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    /* JADX WARN: Type inference failed for: r13v0, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.ArrayList] */
    @Override // e0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(int r36, android.content.Intent r37) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: at2.g.c(int, android.content.Intent):java.lang.Object");
    }

    public final List d(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            m2.j("MicroMsg.GalleryFeatureService", "no image selected", null);
            return p0.f327427d;
        }
        m2.j("MicroMsg.GalleryFeatureService", "handleImages size=" + arrayList.size(), null);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new f1(h1.f219669e, (String) it.next(), null, 0L, null, null, 0L, false, 0, 0L, null, 2044, null));
        }
        return arrayList2;
    }
}
