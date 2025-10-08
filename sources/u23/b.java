package u23;

import android.content.Context;
import android.os.SystemClock;
import android.view.OrientationEventListener;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class b extends OrientationEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final a f369187a;

    /* renamed from: b, reason: collision with root package name */
    public int f369188b;

    /* renamed from: c, reason: collision with root package name */
    public int f369189c;

    /* renamed from: d, reason: collision with root package name */
    public long f369190d;

    /* renamed from: e, reason: collision with root package name */
    public int f369191e;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, a callback, int i16, int i17, i iVar) {
        i16 = (i17 & 4) != 0 ? 3 : i16;
        o.g(context, "context");
        o.g(callback, "callback");
        super(context, i16);
        this.f369187a = callback;
        this.f369188b = -1;
        this.f369189c = -1;
        this.f369191e = -1;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i16) throws JSONException {
        int i17 = this.f369191e;
        a aVar = this.f369187a;
        if (i17 == -1) {
            this.f369191e = i16;
            if (i16 <= 60 || i16 >= 300) {
                if (i16 <= 30 || i16 >= 330) {
                    this.f369191e = 0;
                }
            } else if (i16 <= 150) {
                if (i16 <= 120) {
                    this.f369191e = 90;
                }
            } else if (i16 > 240) {
                this.f369191e = 270;
            } else if (i16 <= 210) {
                this.f369191e = 180;
            }
            ((t23.a) aVar).c(this.f369191e);
        }
        if (i16 < 0 || i16 > 360) {
            return;
        }
        if (Math.abs(this.f369188b - i16) < 30) {
            long j16 = this.f369190d;
            boolean z16 = x8.f182599a;
            if (SystemClock.elapsedRealtime() - j16 < 300) {
                return;
            }
        }
        this.f369188b = i16;
        boolean z17 = x8.f182599a;
        this.f369190d = SystemClock.elapsedRealtime();
        if (i16 <= 60 || i16 >= 300) {
            if (i16 <= 30 || i16 >= 330) {
                this.f369189c = 0;
            }
        } else if (i16 <= 150) {
            if (i16 <= 120) {
                this.f369189c = 90;
            }
        } else if (i16 > 240) {
            this.f369189c = 270;
        } else if (i16 <= 210) {
            this.f369189c = 180;
        }
        ((t23.a) aVar).c(this.f369189c);
    }
}
