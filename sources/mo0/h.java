package mo0;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* loaded from: classes12.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final f f306037a;

    /* renamed from: b, reason: collision with root package name */
    public float f306038b;

    /* renamed from: c, reason: collision with root package name */
    public float f306039c;

    /* renamed from: d, reason: collision with root package name */
    public float f306040d;

    /* renamed from: e, reason: collision with root package name */
    public float f306041e;

    /* renamed from: f, reason: collision with root package name */
    public float f306042f;

    /* renamed from: g, reason: collision with root package name */
    public float f306043g;

    /* renamed from: h, reason: collision with root package name */
    public float f306044h;

    /* renamed from: i, reason: collision with root package name */
    public float f306045i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f306046j;

    /* renamed from: k, reason: collision with root package name */
    public float f306047k;

    /* renamed from: l, reason: collision with root package name */
    public final int f306048l;

    /* renamed from: m, reason: collision with root package name */
    public float f306049m;

    /* renamed from: n, reason: collision with root package name */
    public float f306050n;

    /* renamed from: o, reason: collision with root package name */
    public final int f306051o;

    public h(Context context, f fVar) {
        this.f306037a = fVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.f306051o = scaledTouchSlop * scaledTouchSlop;
        this.f306048l = viewConfiguration.getScaledTouchSlop() * 2;
    }

    public float a() {
        float f16 = this.f306043g;
        if (f16 > 0.0f) {
            return this.f306042f / f16;
        }
        return 1.0f;
    }

    public boolean b(MotionEvent motionEvent) {
        float f16;
        float f17;
        float degrees;
        float f18;
        float f19;
        motionEvent.getEventTime();
        int actionMasked = motionEvent.getActionMasked();
        int pointerCount = motionEvent.getPointerCount();
        boolean z16 = actionMasked == 1 || actionMasked == 3;
        boolean z17 = actionMasked == 0;
        f fVar = this.f306037a;
        if (z17 || z16) {
            if (this.f306046j) {
                fVar.d(this);
                this.f306046j = false;
            }
            if (z16) {
                return true;
            }
        }
        boolean z18 = actionMasked == 0 || actionMasked == 6 || actionMasked == 5;
        boolean z19 = actionMasked == 6;
        int actionIndex = z19 ? motionEvent.getActionIndex() : -1;
        int i16 = z19 ? pointerCount - 1 : pointerCount;
        float x16 = 0.0f;
        float y16 = 0.0f;
        for (int i17 = 0; i17 < pointerCount; i17++) {
            if (actionIndex != i17) {
                x16 += motionEvent.getX(i17);
                y16 += motionEvent.getY(i17);
            }
        }
        float f26 = i16;
        float f27 = x16 / f26;
        float f28 = y16 / f26;
        float fAbs = 0.0f;
        float fAbs2 = 0.0f;
        for (int i18 = 0; i18 < pointerCount; i18++) {
            if (actionIndex != i18) {
                fAbs += Math.abs(motionEvent.getX(i18) - f27);
                fAbs2 += Math.abs(motionEvent.getY(i18) - f28);
            }
        }
        float fHypot = (float) Math.hypot((fAbs / f26) * 2.0f, (fAbs2 / f26) * 2.0f);
        int i19 = 0;
        loop2: while (true) {
            if (i19 >= pointerCount) {
                f16 = fHypot;
                f17 = f27;
                degrees = 0.0f;
                break;
            }
            if (actionIndex != i19) {
                for (int i26 = i19 + 1; i26 < pointerCount; i26++) {
                    if (actionIndex != i26) {
                        f16 = fHypot;
                        f17 = f27;
                        degrees = (float) (0.0f + ((Math.toDegrees(Math.atan2(motionEvent.getY(i19) - motionEvent.getY(i26), motionEvent.getX(i19) - motionEvent.getX(i26))) + 360.0d) % 360.0d));
                        break loop2;
                    }
                }
            }
            i19++;
            fHypot = fHypot;
            f27 = f27;
        }
        boolean z26 = this.f306046j;
        if (z26 && z18) {
            fVar.d(this);
            this.f306046j = false;
        }
        if (z18) {
            f18 = f16;
            this.f306042f = f18;
            this.f306043g = f18;
            this.f306047k = f18;
            f19 = f17;
            this.f306038b = f19;
            this.f306040d = f19;
            this.f306049m = f19;
            this.f306039c = f28;
            this.f306041e = f28;
            this.f306050n = f28;
            this.f306044h = degrees;
            this.f306045i = degrees;
        } else {
            f18 = f16;
            f19 = f17;
        }
        if (!this.f306046j && (z26 || Math.abs(f18 - this.f306047k) > this.f306048l || Math.pow(this.f306038b - this.f306049m, 2.0d) + Math.pow(this.f306039c - this.f306050n, 2.0d) > this.f306051o)) {
            this.f306042f = f18;
            this.f306043g = f18;
            this.f306038b = f19;
            this.f306040d = f19;
            this.f306039c = f28;
            this.f306041e = f28;
            this.f306044h = degrees;
            this.f306045i = degrees;
            this.f306046j = fVar.a(this);
        }
        if (actionMasked != 2) {
            return true;
        }
        this.f306042f = f18;
        this.f306038b = f19;
        this.f306039c = f28;
        this.f306044h = degrees;
        if (this.f306046j) {
            if (a() != 1.0f) {
                fVar.getClass();
            }
            if (this.f306044h - this.f306045i != 0.0f) {
                fVar.getClass();
            }
            if (a() != 1.0f || this.f306044h - this.f306045i != 0.0f) {
                fVar.b(this);
            }
            if (this.f306038b - this.f306040d != 0.0f || this.f306039c - this.f306041e != 0.0f) {
                fVar.c(this);
            }
        }
        this.f306043g = this.f306042f;
        this.f306040d = this.f306038b;
        this.f306041e = this.f306039c;
        this.f306045i = this.f306044h;
        return true;
    }
}
