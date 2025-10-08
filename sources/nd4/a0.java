package nd4;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes13.dex */
public final class a0 {

    /* renamed from: b */
    public static int f310379b;

    /* renamed from: c */
    public static int f310380c;

    /* renamed from: d */
    public static int f310381d;

    /* renamed from: e */
    public static boolean f310382e;

    /* renamed from: a */
    public static final a0 f310378a = new a0();

    /* renamed from: f */
    public static Size f310383f = b0.j();

    public final void a(boolean z16) {
        int i16;
        kd4.b bVar;
        if (z16) {
            i16 = 1;
            if (f310381d == 1) {
                return;
            } else {
                m2.j("MicroMsg.VoIPEncoderInfo", "encode trans to soft", null);
            }
        } else {
            i16 = 2;
            if (f310381d == 2) {
                return;
            } else {
                m2.j("MicroMsg.VoIPEncoderInfo", "encode trans to hard", null);
            }
        }
        f310381d = i16;
        jd4.d dVar = id4.c.f269445e;
        if (dVar != null) {
            m2.j("MicroMsg.VoIPEncoderReport", "encode mode change to soft " + z16, null);
            long j16 = yc4.v.aa().f269437q;
            String str = z16 ? "EncoderModeChangeSoft" : "EncoderModeChangeHard";
            String str2 = dVar.f279383d;
            HashMap map = dVar.f279380a;
            if (str2 != null && (bVar = (kd4.b) map.get(str2)) != null) {
                bVar.b();
            }
            kd4.b bVar2 = (kd4.b) map.get(str);
            if (bVar2 == null) {
                bVar2 = new kd4.b();
            }
            bVar2.f288537a = str;
            boolean z17 = x8.f182599a;
            bVar2.d(System.currentTimeMillis() - j16);
            map.put(str, bVar2);
            dVar.f279383d = str;
        }
    }

    public final void b(int i16, int i17) {
        if (i16 != f310379b || i17 != f310380c) {
            m2.j("MicroMsg.VoIPEncoderInfo", "set encode size:[" + i16 + ',' + i17 + ']', null);
            jd4.d dVar = id4.c.f269445e;
            if (dVar != null) {
                Size size = new Size(i16, i17);
                m2.j("MicroMsg.VoIPEncoderReport", "encoder size change to " + size.getWidth() + " * " + size.getHeight(), null);
                long j16 = yc4.v.aa().f269437q;
                StringBuilder sb6 = new StringBuilder("EncoderDrawSizeChanged_");
                sb6.append(Math.max(size.getWidth(), size.getHeight()));
                String string = sb6.toString();
                kd4.b bVar = (kd4.b) dVar.f279381b.get("EncodeBadFrame_" + Math.max(size.getWidth(), size.getHeight()));
                if (bVar != null) {
                    bVar.b();
                }
                HashMap map = dVar.f279380a;
                kd4.b bVar2 = (kd4.b) map.get(dVar.f279382c);
                if (bVar2 != null) {
                    bVar2.b();
                }
                kd4.b bVar3 = (kd4.b) map.get(string);
                if (bVar3 == null) {
                    bVar3 = new kd4.b();
                }
                bVar3.f(string);
                boolean z16 = x8.f182599a;
                bVar3.d(System.currentTimeMillis() - j16);
                bVar3.g(String.valueOf(Math.max(size.getWidth(), size.getHeight())));
                map.put(string, bVar3);
                dVar.f279382c = string;
            }
            jd4.q qVar = jd4.q.f279496a;
            jd4.q.f279497b.add(Integer.valueOf(i16));
        }
        f310379b = i16;
        f310380c = i17;
        Size size2 = f310383f;
        if (size2 != null) {
            f310379b = size2.getWidth();
            f310380c = size2.getHeight();
        }
    }
}
