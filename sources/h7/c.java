package h7;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import com.appaac.haptic.sync.VibrationPattern;
import d7.l;
import d7.m;

/* loaded from: classes15.dex */
public class c extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public int f259512a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f259513b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f259514c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f259515d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Looper looper, int i16, int i17) {
        super(looper);
        this.f259515d = dVar;
        this.f259513b = i16;
        this.f259514c = i17;
        this.f259512a = 0;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i16;
        int i17;
        d dVar = this.f259515d;
        try {
        } catch (Exception e16) {
            e16.toString();
        }
        if (dVar.f259519d != null && dVar.f259520e != null && dVar.f259521f != null) {
            switch (message.what) {
                case 100:
                    long jLongValue = ((Long) message.obj).longValue();
                    i7.a aVar = dVar.f259522g;
                    if (aVar == null) {
                        i7.d dVar2 = dVar.f259521f;
                        dVar2.f267651a = jLongValue;
                        dVar2.a(jLongValue, jLongValue);
                        return;
                    }
                    int currentPosition = aVar.getCurrentPosition();
                    if (currentPosition > 0 && currentPosition >= this.f259512a) {
                        i7.d dVar3 = dVar.f259521f;
                        long j16 = currentPosition;
                        dVar3.f267651a = j16;
                        dVar3.a(j16, jLongValue);
                    } else if (currentPosition < 0 || currentPosition >= this.f259512a || dVar.f259523h.f259500c <= 0) {
                        dVar.f259519d.sendMessage(Message.obtain(message));
                    } else {
                        dVar.seekTo(currentPosition);
                    }
                    this.f259512a = currentPosition;
                    return;
                case 101:
                    Object obj = message.obj;
                    if (obj instanceof Parcel) {
                        Parcel parcel = (Parcel) obj;
                        i7.a aVar2 = dVar.f259522g;
                        if (aVar2 != null) {
                            aVar2.getCurrentPosition();
                        }
                        String str = "{\"Metadata\": {\"Version\": 1}," + new VibrationPattern(parcel).f25619d + "}";
                        d dVar4 = this.f259515d;
                        l lVar = dVar4.f259524i;
                        if (lVar != null) {
                            synchronized (lVar) {
                                i17 = lVar.f208477c;
                            }
                            i16 = i17;
                        } else {
                            i16 = this.f259513b;
                        }
                        dVar4.d(str, 1, 0, i16, this.f259514c);
                        parcel.recycle();
                        return;
                    }
                    return;
                case 102:
                    a aVar3 = dVar.f259523h;
                    if (aVar3.f259500c <= 0) {
                        aVar3.f259506i = 9;
                        return;
                    }
                    i7.a aVar4 = dVar.f259522g;
                    if (aVar4 == null || aVar4.getCurrentPosition() <= m.d(dVar.f259523h.f259498a)) {
                        dVar.seekTo(0);
                        return;
                    } else {
                        dVar.f259519d.sendEmptyMessageDelayed(102, 10L);
                        return;
                    }
                default:
                    return;
            }
            e16.toString();
        }
    }
}
