package o71;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    public static final q71.a f317062a = new q71.a();

    /* renamed from: b, reason: collision with root package name */
    public static final e8.f f317063b = new e8.f();

    public static h9.j a(Context context, Map map) {
        q71.a aVar = f317062a;
        b bVar = new b(m71.e0.a(context), aVar, 8000, 8000, true);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                m2.j("MicroMsg.SameLayer.ExoMediaPlayerUtils", "buildDefaultHttpDataSourceFactory, header: %s: %s", entry.getKey(), entry.getValue());
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                h9.a0 a0Var = bVar.f260049a;
                synchronized (a0Var) {
                    a0Var.f259948b = null;
                    ((HashMap) a0Var.f259947a).put(str, str2);
                }
            }
        }
        return new h9.r(context, aVar, bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x014e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b(int r21, java.lang.String r22, int r23) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o71.z.b(int, java.lang.String, int):java.lang.String");
    }

    public static String c(e8.f fVar) {
        if (fVar == null) {
            return String.valueOf((char[]) null);
        }
        return "DecoderCounters{decoderInitCount=" + fVar.f219609a + ", decoderReleaseCount=" + fVar.f219610b + ", inputBufferCount=" + fVar.f219611c + ", renderedOutputBufferCount=" + fVar.f219612d + ", skippedOutputBufferCount=" + fVar.f219613e + ", droppedOutputBufferCount=" + fVar.f219614f + ", maxConsecutiveDroppedOutputBufferCount=" + fVar.f219615g + '}';
    }
}
