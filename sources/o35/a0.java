package o35;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.HashSet;

/* loaded from: classes4.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public float f316365a;

    /* renamed from: b, reason: collision with root package name */
    public float f316366b;

    /* renamed from: c, reason: collision with root package name */
    public final int f316367c;

    /* renamed from: d, reason: collision with root package name */
    public final int f316368d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f316369e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f316370f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f316371g;

    /* renamed from: h, reason: collision with root package name */
    public int f316372h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f316373i;

    /* renamed from: j, reason: collision with root package name */
    public final Runnable f316374j;

    /* renamed from: k, reason: collision with root package name */
    public final HashSet f316375k;

    public a0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f316373i = true;
        this.f316374j = new z(this);
        this.f316375k = new HashSet();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f316367c = ViewConfiguration.getLongPressTimeout() + 100;
        this.f316368d = viewConfiguration.getScaledTouchSlop();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.o.g(r6, r0)
            r6.getAction()
            r6.getX()
            r6.getY()
            int r0 = r5.f316372h
            int r1 = r6.getActionMasked()
            r2 = 1
            if (r1 == r2) goto L24
            r3 = 2
            if (r1 == r3) goto L1e
            r3 = 3
            if (r1 == r3) goto L24
            goto L26
        L1e:
            boolean r0 = r5.f316371g
            r2 = r2 ^ r0
            int r0 = r5.f316372h
            goto L26
        L24:
            r0 = 15
        L26:
            boolean r1 = r5.f316369e
            if (r1 != 0) goto L54
            if (r2 == 0) goto L54
            java.util.HashSet r2 = r5.f316375k
            java.util.Iterator r2 = r2.iterator()
        L32:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L54
            java.lang.Object r3 = r2.next()
            o35.y r3 = (o35.y) r3
            if (r1 == 0) goto L41
            goto L54
        L41:
            boolean r4 = r5.f316370f
            if (r4 == 0) goto L4c
            int r4 = r3.b()
            r4 = r4 & r0
            if (r4 == 0) goto L32
        L4c:
            boolean r4 = r5.f316370f
            boolean r3 = r3.a(r6, r4, r0)
            r1 = r1 | r3
            goto L32
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o35.a0.a(android.view.MotionEvent):boolean");
    }

    public final void b(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        int actionMasked = event.getActionMasked();
        Runnable runnable = this.f316374j;
        if (actionMasked == 0) {
            this.f316366b = event.getX();
            this.f316365a = event.getY();
            this.f316369e = false;
            this.f316370f = false;
            this.f316371g = false;
            this.f316372h = 0;
            x3.i(runnable, this.f316367c);
            return;
        }
        int i16 = 1;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float x16 = event.getX();
                float y16 = event.getY();
                float f16 = this.f316366b;
                float f17 = x16 - f16;
                float f18 = y16 - this.f316365a;
                if (!this.f316370f) {
                    float fAbs = Math.abs(x16 - f16);
                    int i17 = this.f316368d;
                    this.f316370f = fAbs > ((float) i17) || Math.abs(y16 - this.f316365a) > ((float) i17);
                }
                if (this.f316370f) {
                    x3.l(runnable);
                    if (this.f316372h == 0) {
                        if (Math.abs(f18) <= Math.abs(f17)) {
                            i16 = f17 < 0.0f ? 4 : 8;
                        } else if (f18 >= 0.0f) {
                            i16 = 2;
                        }
                        this.f316372h = i16;
                        return;
                    }
                    return;
                }
                return;
            }
            if (actionMasked != 3) {
                return;
            }
        }
        x3.l(runnable);
        this.f316372h = 0;
        this.f316371g = true;
    }
}
