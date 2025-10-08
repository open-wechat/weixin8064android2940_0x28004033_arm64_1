package jq0;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PointF;
import ao0.h0;
import ao0.j0;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.List;
import ph5.b0;
import ph5.c0;

/* loaded from: classes6.dex */
public final class k extends s {

    /* renamed from: b, reason: collision with root package name */
    public final Context f282060b;

    /* renamed from: c, reason: collision with root package name */
    public final r f282061c;

    /* renamed from: d, reason: collision with root package name */
    public final Paint f282062d;

    /* renamed from: e, reason: collision with root package name */
    public final int f282063e;

    /* renamed from: f, reason: collision with root package name */
    public long f282064f;

    /* renamed from: g, reason: collision with root package name */
    public final PointF f282065g;

    /* renamed from: h, reason: collision with root package name */
    public final h0 f282066h;

    /* renamed from: i, reason: collision with root package name */
    public final ao0.s f282067i;

    /* renamed from: j, reason: collision with root package name */
    public final List f282068j;

    /* renamed from: k, reason: collision with root package name */
    public final List f282069k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, r drawerAction) {
        super(drawerAction);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(drawerAction, "drawerAction");
        this.f282060b = context;
        this.f282061c = drawerAction;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(js4.m.a(context).getColor(R.color.f35342m, null));
        paint.setStrokeWidth(js4.m.a(context).getDimension(R.dimen.f36457bh));
        this.f282062d = paint;
        this.f282063e = js4.m.a(context).getDimensionPixelSize(R.dimen.f36535df);
        this.f282065g = new PointF();
        this.f282066h = new h0(0.1f, 1.0f, 1.0f);
        this.f282067i = new ao0.s(30.0f, 0.0f);
        this.f282068j = b0.c(new h(new ao0.s(30.0f, 0.0f), 0.5f));
        this.f282069k = c0.i(new h(new ao0.s(30.0f, 0.0f), 0.33f), new h(new ao0.s(30.0f, 0.0f), 0.5f), new h(new ao0.s(30.0f, 0.0f), 0.67f));
    }

    @Override // jq0.s
    public void a() {
        e();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1 A[ORIG_RETURN, RETURN] */
    @Override // jq0.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.graphics.Canvas r13, int r14, int r15) {
        /*
            r12 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.o.g(r13, r0)
            java.util.List r0 = r12.f282068j
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L15
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L15
        L13:
            r1 = r3
            goto L2c
        L15:
            java.util.Iterator r1 = r0.iterator()
        L19:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L13
            java.lang.Object r4 = r1.next()
            jq0.h r4 = (jq0.h) r4
            ao0.r r4 = r4.f282056a
            boolean r4 = r4.f8227e
            if (r4 == 0) goto L19
            r1 = r2
        L2c:
            java.util.List r4 = r12.f282069k
            if (r1 != 0) goto L54
            boolean r1 = r4 instanceof java.util.Collection
            if (r1 == 0) goto L3c
            boolean r1 = r4.isEmpty()
            if (r1 == 0) goto L3c
        L3a:
            r2 = r3
            goto L52
        L3c:
            java.util.Iterator r1 = r4.iterator()
        L40:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L3a
            java.lang.Object r5 = r1.next()
            jq0.h r5 = (jq0.h) r5
            ao0.r r5 = r5.f282056a
            boolean r5 = r5.f8227e
            if (r5 == 0) goto L40
        L52:
            if (r2 == 0) goto Lb1
        L54:
            float r14 = (float) r14
            float r15 = (float) r15
            java.util.Iterator r0 = r0.iterator()
        L5a:
            boolean r1 = r0.hasNext()
            int r2 = r12.f282063e
            android.graphics.Paint r3 = r12.f282062d
            r11 = 0
            if (r1 == 0) goto L86
            java.lang.Object r1 = r0.next()
            jq0.h r1 = (jq0.h) r1
            ao0.r r5 = r1.f282056a
            boolean r5 = r5.f8227e
            if (r5 == 0) goto L5a
            float r1 = r1.f282057b
            float r1 = r1 * r14
            float r2 = (float) r2
            float r9 = r11 + r2
            r7 = 0
            r5 = r13
            r6 = r1
            r8 = r1
            r10 = r3
            r5.drawLine(r6, r7, r8, r9, r10)
            float r7 = r15 - r2
            r9 = r15
            r5.drawLine(r6, r7, r8, r9, r10)
            goto L5a
        L86:
            java.util.Iterator r0 = r4.iterator()
        L8a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lb1
            java.lang.Object r1 = r0.next()
            jq0.h r1 = (jq0.h) r1
            ao0.r r4 = r1.f282056a
            boolean r4 = r4.f8227e
            if (r4 == 0) goto L8a
            float r1 = r1.f282057b
            float r1 = r1 * r15
            float r4 = (float) r2
            float r8 = r11 + r4
            r6 = 0
            r5 = r13
            r7 = r1
            r9 = r1
            r10 = r3
            r5.drawLine(r6, r7, r8, r9, r10)
            float r6 = r14 - r4
            r8 = r14
            r5.drawLine(r6, r7, r8, r9, r10)
            goto L8a
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jq0.k.b(android.graphics.Canvas, int, int):void");
    }

    public final float d(List list, float f16, float f17, float f18) {
        Iterator it = list.iterator();
        float f19 = f18;
        while (it.hasNext()) {
            h hVar = (h) it.next();
            ao0.r rVar = hVar.f282056a;
            boolean z16 = rVar.f8228f;
            float fA = j0.a(f17, f16 * hVar.f282057b, f18, 30.0f, rVar, new i(this));
            boolean z17 = hVar.f282056a.f8228f;
            if (z17 || z17 != z16) {
                f19 = fA;
            }
        }
        return f19;
    }

    public final void e() {
        this.f282067i.d();
        this.f282066h.d();
        Iterator it = this.f282069k.iterator();
        while (it.hasNext()) {
            ((h) it.next()).f282056a.d();
        }
        Iterator it5 = this.f282068j.iterator();
        while (it5.hasNext()) {
            ((h) it5.next()).f282056a.d();
        }
        ((l) this.f282061c).a();
    }

    public final void f() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f282064f >= 200) {
            this.f282064f = jCurrentTimeMillis;
            ((l) this.f282061c).f282070a.f282072a.performHapticFeedback(0, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(float r17) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jq0.k.g(float):void");
    }
}
