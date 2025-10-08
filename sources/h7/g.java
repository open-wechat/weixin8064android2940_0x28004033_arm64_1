package h7;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import com.appaac.haptic.sync.VibrationPattern;
import d7.m;

/* loaded from: classes15.dex */
public class g extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public int f259525a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f259526b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f259527c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f259528d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Looper looper, int i16, int i17) {
        super(looper);
        this.f259528d = hVar;
        this.f259526b = i16;
        this.f259527c = i17;
        this.f259525a = 0;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        h hVar = this.f259528d;
        try {
        } catch (Exception e16) {
            e16.toString();
        }
        if (hVar.f259531c != null && hVar.f259532d != null && hVar.f259533e != null) {
            switch (message.what) {
                case 100:
                    long jLongValue = ((Long) message.obj).longValue();
                    i7.a aVar = hVar.f259534f;
                    if (aVar == null) {
                        i7.d dVar = hVar.f259533e;
                        dVar.f267651a = jLongValue;
                        dVar.a(jLongValue, jLongValue);
                        break;
                    } else {
                        int currentPosition = aVar.getCurrentPosition();
                        if (currentPosition > 0 && currentPosition >= this.f259525a) {
                            i7.d dVar2 = hVar.f259533e;
                            long j16 = currentPosition;
                            dVar2.f267651a = j16;
                            dVar2.a(j16, jLongValue);
                        } else if (currentPosition < 0 || currentPosition >= this.f259525a || hVar.f259535g.f259500c <= 0) {
                            hVar.f259531c.sendMessage(Message.obtain(message));
                        } else {
                            hVar.seekTo(currentPosition);
                        }
                        this.f259525a = currentPosition;
                        break;
                    }
                    break;
                case 101:
                    Object obj = message.obj;
                    if (obj instanceof Parcel) {
                        Parcel parcel = (Parcel) obj;
                        i7.a aVar2 = hVar.f259534f;
                        if (aVar2 != null) {
                            aVar2.getCurrentPosition();
                        }
                        String str = new VibrationPattern(parcel).f25619d;
                        if (m.f208482a >= 24) {
                            String strReplace = "{\n    \"Metadata\": {\n        \"Created\": \"2020-08-10\",\n        \"Description\": \"Haptic editor design\",\n        \"Version\": 2\n    },\n    \"PatternList\": [\n       {\n        \"AbsoluteTime\": 0,\n          ReplaceMe\n       }\n    ]\n}".replace("ReplaceMe", str);
                            d7.c cVarC = d7.c.c(hVar.f259529a);
                            hVar.getClass();
                            cVarC.a(strReplace, 1, 0, this.f259526b, this.f259527c);
                        } else {
                            d7.c cVarC2 = d7.c.c(hVar.f259529a);
                            hVar.getClass();
                            cVarC2.b("{\"Metadata\": {\"Version\": 1}," + str + "}", 1, 0, this.f259526b, this.f259527c);
                        }
                        parcel.recycle();
                        break;
                    }
                    break;
                case 102:
                    a aVar3 = hVar.f259535g;
                    if (aVar3.f259500c <= 0) {
                        aVar3.f259506i = 9;
                        hVar.getClass();
                        break;
                    } else {
                        i7.a aVar4 = hVar.f259534f;
                        if (aVar4 != null && aVar4.getCurrentPosition() > m.d(hVar.f259535g.f259498a)) {
                            hVar.f259531c.sendEmptyMessageDelayed(102, 10L);
                            break;
                        } else {
                            hVar.seekTo(0);
                            break;
                        }
                    }
                    break;
            }
        }
    }
}
