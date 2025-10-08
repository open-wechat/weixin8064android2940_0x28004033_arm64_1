package p32;

import bv4.n0;
import kotlin.jvm.internal.o;
import wq4.o61;

/* loaded from: classes6.dex */
public final class c extends a {

    /* renamed from: e, reason: collision with root package name */
    public final String f324081e;

    /* renamed from: f, reason: collision with root package name */
    public o61 f324082f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Object obj, int i16, String exptKey, di5.a onConfigChanged) {
        super(obj, "SVR", onConfigChanged);
        o.g(exptKey, "exptKey");
        o.g(onConfigChanged, "onConfigChanged");
        this.f324081e = exptKey;
        a();
        ((k00.f) ((l00.e) n0.c(l00.e.class))).aa(new b(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    @Override // p32.a, p32.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            r4 = this;
            wq4.o61 r0 = r4.f324082f
            if (r0 == 0) goto L43
            r1 = 30
            java.util.LinkedList r0 = r0.getList(r1)
            if (r0 == 0) goto L43
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r0.next()
            r2 = r1
            wq4.rt0 r2 = (wq4.rt0) r2
            r3 = 0
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = r4.f324081e
            boolean r2 = kotlin.jvm.internal.o.b(r2, r3)
            if (r2 == 0) goto L10
            goto L2c
        L2b:
            r1 = 0
        L2c:
            wq4.rt0 r1 = (wq4.rt0) r1
            if (r1 == 0) goto L43
            r0 = 1
            com.tencent.mm.protobuf.g r0 = r1.getByteString(r0)
            if (r0 == 0) goto L43
            byte[] r0 = r0.f181696a
            if (r0 == 0) goto L43
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = wk5.c.f393260a
            r1.<init>(r0, r2)
            goto L45
        L43:
            java.lang.String r1 = ""
        L45:
            java.lang.Object r0 = r4.f324076a
            boolean r2 = r0 instanceof java.lang.Integer
            if (r2 == 0) goto L5a
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = com.tencent.mm.sdk.platformtools.x8.O(r1, r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            goto La2
        L5a:
            boolean r2 = r0 instanceof java.lang.Long
            if (r2 == 0) goto L6d
            java.lang.Number r0 = (java.lang.Number) r0
            long r2 = r0.longValue()
            long r0 = com.tencent.mm.sdk.platformtools.x8.U(r1, r2)
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            goto La2
        L6d:
            boolean r2 = r0 instanceof java.lang.Boolean
            if (r2 == 0) goto L80
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.y(r1, r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            goto La2
        L80:
            boolean r2 = r0 instanceof java.lang.String
            if (r2 == 0) goto L8e
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r2 == 0) goto La2
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            goto La2
        L8e:
            boolean r2 = r0 instanceof java.lang.Float
            if (r2 == 0) goto La1
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = com.tencent.mm.sdk.platformtools.x8.K(r1, r0)
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            goto La2
        La1:
            r1 = r0
        La2:
            r4.f324079d = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p32.c.a():void");
    }

    @Override // p32.a
    public Object c() {
        Object obj = this.f324079d;
        return obj == null ? this.f324076a : obj;
    }
}
