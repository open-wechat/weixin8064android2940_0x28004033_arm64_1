package sq0;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import uq0.j;
import uq0.k;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Context f357924a;

    /* renamed from: b, reason: collision with root package name */
    public final b f357925b;

    /* renamed from: c, reason: collision with root package name */
    public final k f357926c;

    /* renamed from: d, reason: collision with root package name */
    public volatile c f357927d;

    public e(Context context, b exportListener) {
        o.g(context, "context");
        o.g(exportListener, "exportListener");
        this.f357924a = context;
        this.f357925b = exportListener;
        k kVar = new k(context);
        kVar.b().setOnClickListener(new j(kVar, new d(this)));
        this.f357926c = kVar;
        this.f357927d = c.f357914d;
    }

    public final void a(c cVar) {
        if (this.f357927d == cVar) {
            return;
        }
        m2.j("ExportManager", "exportState: " + this.f357927d + " -> " + cVar, null);
        this.f357927d = cVar;
        k kVar = this.f357926c;
        if (!kVar.f374768i || kVar.f374769m) {
            return;
        }
        b("state change");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(java.lang.String r5) {
        /*
            r4 = this;
            sq0.b r5 = r4.f357925b
            rq0.i2 r5 = (rq0.i2) r5
            rq0.c5 r0 = r5.f348021a
            rq0.p1 r0 = r0.f347832w
            rq0.p1 r1 = rq0.p1.f348239m
            r2 = 0
            r3 = 1
            if (r0 != r1) goto L21
            rq0.c5 r5 = r5.f348021a
            kotlinx.coroutines.q2 r5 = r5.f347835y
            if (r5 == 0) goto L1c
            boolean r5 = r5.a()
            if (r5 != r3) goto L1c
            r5 = r3
            goto L1d
        L1c:
            r5 = r2
        L1d:
            if (r5 == 0) goto L21
            r5 = r3
            goto L22
        L21:
            r5 = r2
        L22:
            sq0.c r0 = r4.f357927d
            java.util.Objects.toString(r0)
            if (r5 == 0) goto L4f
            sq0.c r5 = r4.f357927d
            sq0.c r0 = sq0.c.f357917g
            if (r5 == r0) goto L3b
            sq0.c r5 = r4.f357927d
            sq0.c r0 = sq0.c.f357915e
            if (r5 == r0) goto L3b
            sq0.c r5 = r4.f357927d
            sq0.c r0 = sq0.c.f357918h
            if (r5 != r0) goto L4f
        L3b:
            sq0.c r5 = sq0.c.f357919i
            r4.a(r5)
            sq0.b r5 = r4.f357925b
            rq0.i2 r5 = (rq0.i2) r5
            rq0.c5 r5 = r5.f348021a
            kotlinx.coroutines.q2 r5 = r5.f347835y
            if (r5 == 0) goto L4e
            r0 = 0
            kotlinx.coroutines.o2.a(r5, r0, r3, r0)
        L4e:
            return r3
        L4f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: sq0.e.b(java.lang.String):boolean");
    }
}
