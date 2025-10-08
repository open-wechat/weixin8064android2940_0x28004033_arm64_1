package l2;

import java.util.LinkedHashMap;

/* loaded from: classes12.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final q2.w f295278a;

    /* renamed from: b, reason: collision with root package name */
    public final f f295279b;

    /* renamed from: c, reason: collision with root package name */
    public final u f295280c;

    /* renamed from: d, reason: collision with root package name */
    public final q2.s f295281d;

    public x(q2.w root) {
        kotlin.jvm.internal.o.g(root, "root");
        this.f295278a = root;
        this.f295279b = new f(root.I);
        this.f295280c = new u();
        this.f295281d = new q2.s();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0127  */
    /* JADX WARN: Type inference failed for: r10v3, types: [q2.w] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(l2.v r45, l2.j0 r46, boolean r47) {
        /*
            Method dump skipped, instructions count: 641
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l2.x.a(l2.v, l2.j0, boolean):int");
    }

    public final void b() {
        ((LinkedHashMap) this.f295280c.f295257a).clear();
        k kVar = this.f295279b.f295172b;
        k1.i iVar = kVar.f295198a;
        int i16 = iVar.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVar.f285540d;
            int i17 = 0;
            do {
                ((j) objArr[i17]).d();
                i17++;
            } while (i17 < i16);
        }
        kVar.f295198a.e();
    }
}
