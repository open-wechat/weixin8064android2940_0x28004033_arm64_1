package h7;

import android.os.DynamicEffect;
import android.os.Handler;
import android.os.HapticPlayer;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import com.appaac.haptic.sync.VibrationPattern;
import d7.m;

/* loaded from: classes15.dex */
public class i extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public int f259536a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f259537b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f259538c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f259539d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Looper looper, int i16, int i17) {
        super(looper);
        this.f259539d = jVar;
        this.f259537b = i16;
        this.f259538c = i17;
        this.f259536a = 0;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        j jVar = this.f259539d;
        try {
        } catch (Exception e16) {
            e16.toString();
        }
        if (jVar.f259542c != null && jVar.f259543d != null && jVar.f259544e != null) {
            switch (message.what) {
                case 100:
                    long jLongValue = ((Long) message.obj).longValue();
                    i7.a aVar = jVar.f259545f;
                    if (aVar == null) {
                        i7.d dVar = jVar.f259544e;
                        dVar.f267651a = jLongValue;
                        dVar.a(jLongValue, jLongValue);
                        break;
                    } else {
                        int currentPosition = aVar.getCurrentPosition();
                        if (currentPosition > 0 && currentPosition >= this.f259536a) {
                            i7.d dVar2 = jVar.f259544e;
                            long j16 = currentPosition;
                            dVar2.f267651a = j16;
                            dVar2.a(j16, jLongValue);
                        } else if (currentPosition < 0 || currentPosition >= this.f259536a || jVar.f259546g.f259500c <= 0) {
                            jVar.f259542c.sendMessage(Message.obtain(message));
                        } else {
                            jVar.seekTo(currentPosition);
                        }
                        this.f259536a = currentPosition;
                        break;
                    }
                    break;
                case 101:
                    Object obj = message.obj;
                    if (obj instanceof Parcel) {
                        Parcel parcel = (Parcel) obj;
                        i7.a aVar2 = jVar.f259545f;
                        if (aVar2 != null) {
                            aVar2.getCurrentPosition();
                        }
                        String str = "{\"Metadata\": {\"Version\": 1}," + new VibrationPattern(parcel).f25619d + "}";
                        try {
                            if (HapticPlayer.isAvailable()) {
                                jVar.f259541b = new HapticPlayer(DynamicEffect.create(str));
                                try {
                                    HapticPlayer hapticPlayer = jVar.f259541b;
                                    jVar.getClass();
                                    hapticPlayer.start(1, 0, this.f259537b, this.f259538c);
                                } catch (NoSuchMethodError unused) {
                                    jVar.f259541b.start(1);
                                }
                            }
                        } catch (Throwable unused2) {
                        }
                        parcel.recycle();
                        break;
                    }
                    break;
                case 102:
                    a aVar3 = jVar.f259546g;
                    if (aVar3.f259500c <= 0) {
                        aVar3.f259506i = 9;
                        jVar.getClass();
                        break;
                    } else {
                        i7.a aVar4 = jVar.f259545f;
                        if (aVar4 != null && aVar4.getCurrentPosition() > m.d(jVar.f259546g.f259498a)) {
                            jVar.f259542c.sendEmptyMessageDelayed(102, 10L);
                            break;
                        } else {
                            jVar.seekTo(0);
                            break;
                        }
                    }
                    break;
            }
        }
    }
}
