package i7;

import android.os.Handler;
import android.os.Message;
import android.os.Parcel;
import com.appaac.haptic.sync.VibrationPattern;

/* loaded from: classes15.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public long f267651a = -1;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f267652b;

    /* renamed from: c, reason: collision with root package name */
    public final b f267653c;

    /* renamed from: d, reason: collision with root package name */
    public long f267654d;

    public d(Handler handler, String str, h7.a aVar) {
        this.f267652b = handler;
        this.f267653c = new b(str, aVar);
    }

    public void a(long j16, long j17) {
        synchronized (this) {
            c(j16, j17);
        }
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            r11 = this;
            i7.b r0 = r11.f267653c
            long r1 = r0.b()     // Catch: java.lang.Exception -> Lc9
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r6 = 0
            android.os.Handler r7 = r11.f267652b
            if (r5 == 0) goto L25
            long r3 = r11.f267651a     // Catch: java.lang.Exception -> Lc9
            long r3 = r1 - r3
            r8 = 20
            long r3 = r3 - r8
            java.lang.Long r0 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> Lc9
            r1 = 100
            android.os.Message r0 = r7.obtainMessage(r1, r6, r6, r0)     // Catch: java.lang.Exception -> Lc9
            r7.sendMessageDelayed(r0, r3)     // Catch: java.lang.Exception -> Lc9
            goto Lc9
        L25:
            long r1 = r11.f267654d     // Catch: java.lang.Exception -> Lc9
            long r8 = r0.b()     // Catch: java.lang.Exception -> Lc9
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            g7.a r4 = r0.f267650f     // Catch: java.lang.Exception -> Lc9
            r5 = 1
            if (r3 != 0) goto L4a
            boolean r3 = h7.a.a(r4)     // Catch: java.lang.Exception -> Lc9
            if (r3 == 0) goto L4a
            boolean r3 = h7.a.a(r4)     // Catch: java.lang.Exception -> Lc9
            if (r3 == 0) goto L45
            java.util.ArrayList r3 = r4.f236436b     // Catch: java.lang.Exception -> Lc9
            int r3 = r3.size()     // Catch: java.lang.Exception -> Lc9
            goto L46
        L45:
            r3 = -1
        L46:
            if (r5 != r3) goto L4a
            r3 = r5
            goto L4b
        L4a:
            r3 = r6
        L4b:
            java.lang.String r8 = r0.f267648d     // Catch: java.lang.Exception -> Lc9
            int r9 = d7.m.i(r8)     // Catch: java.lang.Exception -> Lc9
            if (r5 != r9) goto L62
            f7.a r0 = d7.m.e(r8)     // Catch: java.lang.Exception -> Lc9
            boolean r3 = h7.a.a(r0)     // Catch: java.lang.Exception -> Lc9
            if (r3 == 0) goto Lc2
            int r6 = r0.getDuration()     // Catch: java.lang.Exception -> Lc9
            goto Lc2
        L62:
            r10 = 2
            if (r10 != r9) goto Lc2
            if (r3 == 0) goto L79
            boolean r3 = h7.a.a(r4)     // Catch: java.lang.Exception -> Lc9
            if (r3 == 0) goto L72
            java.util.ArrayList r3 = r4.f236436b     // Catch: java.lang.Exception -> Lc9
            r3.size()     // Catch: java.lang.Exception -> Lc9
        L72:
            r0.b()     // Catch: java.lang.Exception -> Lc9
            d7.m.b(r4)     // Catch: java.lang.Exception -> Lc9
            goto L7d
        L79:
            g7.a r4 = d7.m.f(r8)     // Catch: java.lang.Exception -> Lc9
        L7d:
            boolean r0 = h7.a.a(r4)     // Catch: java.lang.Exception -> Lc9
            if (r0 == 0) goto Lc2
            java.util.ArrayList r0 = r4.f236436b     // Catch: java.lang.Exception -> Lc2
            int r3 = r0.size()     // Catch: java.lang.Exception -> Lc2
            int r3 = r3 - r5
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Exception -> Lc2
            g7.c r0 = (g7.c) r0     // Catch: java.lang.Exception -> Lc2
            java.util.ArrayList r0 = r0.f236438b     // Catch: java.lang.Exception -> Lc2
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> Lc2
            r3 = r6
        L97:
            boolean r4 = r0.hasNext()     // Catch: java.lang.Exception -> Lc2
            if (r4 == 0) goto Lc1
            java.lang.Object r4 = r0.next()     // Catch: java.lang.Exception -> Lc2
            e7.e r4 = (e7.e) r4     // Catch: java.lang.Exception -> Lc2
            e7.b r5 = r4.f219476a     // Catch: java.lang.Exception -> Lc2
            java.lang.String r5 = r5.f219468a     // Catch: java.lang.Exception -> Lc2
            java.lang.String r8 = "continuous"
            boolean r5 = r5.equals(r8)     // Catch: java.lang.Exception -> Lc2
            if (r5 == 0) goto Lb7
            e7.b r4 = r4.f219476a     // Catch: java.lang.Exception -> Lc2
            int r5 = r4.f219469b     // Catch: java.lang.Exception -> Lc2
            int r4 = r4.f219470c     // Catch: java.lang.Exception -> Lc2
            int r5 = r5 + r4
            goto Lbd
        Lb7:
            e7.b r4 = r4.f219476a     // Catch: java.lang.Exception -> Lc2
            int r4 = r4.f219469b     // Catch: java.lang.Exception -> Lc2
            int r5 = r4 + 22
        Lbd:
            if (r5 <= r3) goto L97
            r3 = r5
            goto L97
        Lc1:
            r6 = r3
        Lc2:
            long r3 = (long) r6
            long r1 = r1 + r3
            r0 = 102(0x66, float:1.43E-43)
            r7.sendEmptyMessageDelayed(r0, r1)     // Catch: java.lang.Exception -> Lc9
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i7.d.b():void");
    }

    public void c(long j16, long j17) {
        Handler handler = this.f267652b;
        try {
            VibrationPattern vibrationPatternA = this.f267653c.a(j17);
            if (vibrationPatternA == null || vibrationPatternA.f25619d.isEmpty()) {
                return;
            }
            Parcel parcelObtain = Parcel.obtain();
            vibrationPatternA.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            Message messageObtainMessage = handler.obtainMessage(101, 0, 0, parcelObtain);
            if (j17 <= j16) {
                handler.sendMessage(messageObtainMessage);
                this.f267654d = 0L;
            } else {
                long j18 = j17 - j16;
                long j19 = j18 > 20 ? j18 - 20 : 0L;
                this.f267654d = j19;
                handler.sendMessageDelayed(messageObtainMessage, j19);
            }
        } catch (Exception e16) {
            e16.getMessage();
        }
    }
}
