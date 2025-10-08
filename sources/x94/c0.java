package x94;

import android.content.Context;
import android.os.SystemClock;
import android.view.OrientationEventListener;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class c0 extends OrientationEventListener {

    /* renamed from: a, reason: collision with root package name */
    public int f421622a;

    /* renamed from: b, reason: collision with root package name */
    public int f421623b;

    /* renamed from: c, reason: collision with root package name */
    public long f421624c;

    /* renamed from: d, reason: collision with root package name */
    public long f421625d;

    /* renamed from: e, reason: collision with root package name */
    public b0 f421626e;

    public c0(Context context) {
        super(context);
        this.f421622a = -1;
        this.f421623b = -1;
        this.f421624c = 0L;
        this.f421625d = 0L;
    }

    @Override // android.view.OrientationEventListener
    public void enable() {
        super.enable();
        boolean z16 = x8.f182599a;
        this.f421625d = SystemClock.elapsedRealtime();
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i16) {
        long j16 = this.f421625d;
        boolean z16 = x8.f182599a;
        if (SystemClock.elapsedRealtime() - j16 >= 2000 && Math.abs(this.f421622a - i16) >= 60) {
            if (SystemClock.elapsedRealtime() - this.f421624c >= 1000) {
                this.f421622a = i16;
                this.f421624c = SystemClock.elapsedRealtime();
                if (i16 <= 60 || i16 >= 300) {
                    if (i16 <= 30 || i16 >= 330) {
                        this.f421623b = 0;
                    }
                } else if (i16 < 30 || i16 > 150) {
                    if (i16 < 120 || i16 > 240) {
                        if (i16 >= 210 && i16 <= 330 && i16 >= 240 && i16 <= 300) {
                            this.f421623b = 270;
                        }
                    } else if (i16 >= 150 && i16 <= 210) {
                        this.f421623b = 180;
                    }
                } else if (i16 >= 60 && i16 <= 120) {
                    this.f421623b = 90;
                }
                b0 b0Var = this.f421626e;
                if (b0Var != null) {
                    ((x) b0Var).f421756a.V6(this.f421623b);
                }
            }
        }
    }
}
