package v63;

import android.content.Context;
import android.os.SystemClock;
import android.view.OrientationEventListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class d extends OrientationEventListener implements f50.k {

    /* renamed from: d */
    public int f379355d;

    /* renamed from: e */
    public int f379356e;

    /* renamed from: f */
    public long f379357f;

    /* renamed from: g */
    public f50.j f379358g;

    /* renamed from: h */
    public int f379359h;

    public d(Context context) {
        super(context);
        this.f379355d = -1;
        this.f379356e = -1;
        this.f379357f = 0L;
        this.f379359h = -1;
    }

    public int a() {
        if (w.f379436a) {
            return this.f379356e;
        }
        return 0;
    }

    public int b() {
        int iA = a();
        if (iA <= 60 || iA >= 300) {
            return 0;
        }
        if (iA <= 120) {
            return 90;
        }
        return iA <= 210 ? 180 : 270;
    }

    public boolean c() {
        if (!w.f379436a) {
            return false;
        }
        m2.j("MicroMsg.DeviceOrientationListener", "isLandscape,  orientation: %s", Integer.valueOf(this.f379356e));
        int i16 = this.f379356e;
        if (i16 < 0) {
            return false;
        }
        return i16 == 90 || i16 == 270;
    }

    @Override // android.view.OrientationEventListener
    public void enable() {
        m2.j("MicroMsg.DeviceOrientationListener", "enable, config isEnableLandscapeMode: %s", Boolean.valueOf(w.f379436a));
        if (w.f379436a) {
            super.enable();
        }
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i16) {
        if (this.f379359h == -1) {
            this.f379359h = i16;
            if (i16 <= 60 || i16 >= 300) {
                if (i16 <= 30 || i16 >= 330) {
                    this.f379359h = 0;
                }
            } else if (i16 <= 150) {
                if (i16 <= 120) {
                    this.f379359h = 90;
                }
            } else if (i16 > 240) {
                this.f379359h = 270;
            } else if (i16 <= 210) {
                this.f379359h = 180;
            }
            f50.j jVar = this.f379358g;
            if (jVar != null) {
                jVar.onOrientationChange(this.f379359h);
            }
        }
        if (w.f379436a && i16 >= 0 && i16 <= 360) {
            if (Math.abs(this.f379355d - i16) < 30) {
                long j16 = this.f379357f;
                boolean z16 = x8.f182599a;
                if (SystemClock.elapsedRealtime() - j16 < 300) {
                    return;
                }
            }
            this.f379355d = i16;
            boolean z17 = x8.f182599a;
            this.f379357f = SystemClock.elapsedRealtime();
            if (i16 <= 60 || i16 >= 300) {
                if (i16 <= 30 || i16 >= 330) {
                    this.f379356e = 0;
                }
            } else if (i16 < 30 || i16 > 150) {
                if (i16 < 120 || i16 > 240) {
                    if (i16 >= 210 && i16 <= 330 && i16 >= 240 && i16 <= 300) {
                        this.f379356e = 270;
                    }
                } else if (i16 >= 150 && i16 <= 210) {
                    this.f379356e = 180;
                }
            } else if (i16 >= 60 && i16 <= 120) {
                this.f379356e = 90;
            }
            f50.j jVar2 = this.f379358g;
            if (jVar2 != null) {
                jVar2.onOrientationChange(this.f379356e);
            }
        }
    }

    public d(Context context, int i16) {
        super(context, i16);
        this.f379355d = -1;
        this.f379356e = -1;
        this.f379357f = 0L;
        this.f379359h = -1;
    }
}
