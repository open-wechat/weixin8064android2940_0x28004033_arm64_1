package y44;

import e54.x;
import ht4.l0;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class d implements wm.b {

    /* renamed from: a, reason: collision with root package name */
    public int f429751a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f429752b = oh5.h.a(c.f429750d);

    public d(int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
    }

    @Override // wm.b
    public List a(int i16) {
        l0 l0VarC = c();
        o.e(l0VarC, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.conversation.storage.TextStatusGreetingItemStorage");
        List listY9 = ((c54.b) l0VarC).y9(i16, 60);
        d(listY9);
        return listY9;
    }

    @Override // wm.b
    public List b() {
        l0 l0VarC = c();
        o.e(l0VarC, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.conversation.storage.TextStatusGreetingItemStorage");
        List listY9 = ((c54.b) l0VarC).y9(0, 15);
        d(listY9);
        return listY9;
    }

    @Override // wm.b
    public l0 c() {
        return x.f218689d.p();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.util.List r7) {
        /*
            r6 = this;
            java.util.Iterator r7 = r7.iterator()
        L4:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r7.next()
            y44.e r0 = (y44.e) r0
            int r1 = r6.f429751a
            r2 = 2
            r3 = 0
            if (r1 != r2) goto L19
            r0.M = r3
            goto L4
        L19:
            oh5.g r1 = r6.f429752b
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r4 = r0.field_createTime
            int r1 = r1 - r4
            int r1 = java.lang.Math.abs(r1)
            r4 = 259200(0x3f480, float:3.63217E-40)
            r5 = 1
            if (r1 >= r4) goto L3d
            int r1 = r6.f429751a
            if (r1 == 0) goto L39
            goto L43
        L39:
            r6.f429751a = r5
            r2 = r5
            goto L47
        L3d:
            int r1 = r6.f429751a
            if (r1 == 0) goto L45
            if (r1 == r5) goto L45
        L43:
            r2 = r3
            goto L47
        L45:
            r6.f429751a = r2
        L47:
            r0.M = r2
            goto L4
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y44.d.d(java.util.List):void");
    }
}
