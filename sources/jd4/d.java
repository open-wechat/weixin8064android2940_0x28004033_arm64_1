package jd4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.NoSuchElementException;
import ph5.z;
import yc4.v;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: c, reason: collision with root package name */
    public String f279382c;

    /* renamed from: d, reason: collision with root package name */
    public String f279383d;

    /* renamed from: e, reason: collision with root package name */
    public int f279384e;

    /* renamed from: f, reason: collision with root package name */
    public int f279385f;

    /* renamed from: i, reason: collision with root package name */
    public long f279388i;

    /* renamed from: j, reason: collision with root package name */
    public long f279389j;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f279380a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f279381b = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final int[] f279386g = new int[2];

    /* renamed from: h, reason: collision with root package name */
    public final long[] f279387h = new long[2];

    public final void a() {
        m2.j("MicroMsg.VoIPEncoderReport", "timeoutEncodeNoFrame happened", null);
        long j16 = v.aa().f269437q;
        HashMap map = this.f279381b;
        kd4.b bVar = (kd4.b) map.get("EncoderSourceTimeoutNotFrame");
        if (bVar == null) {
            bVar = new kd4.b();
        }
        bVar.f288537a = "EncoderSourceTimeoutNotFrame";
        boolean z16 = x8.f182599a;
        bVar.d(System.currentTimeMillis() - j16);
        map.put("EncoderSourceTimeoutNotFrame", bVar);
    }

    public final void b(long j16) {
        m2.j("MicroMsg.VoIPEncoderReport", "timeoutEncodeNoFrame resume cost " + j16, null);
        kd4.b bVar = (kd4.b) this.f279381b.get("EncoderSourceTimeoutNotFrame");
        if (bVar == null) {
            return;
        }
        bVar.e(j16);
        bVar.f288540d = j16;
        bVar.f288538b++;
    }

    public final String c() {
        lf0.g gVar = new lf0.g();
        int[] iArr = this.f279386g;
        if (iArr != null) {
            gVar.o("max", z.I(iArr));
            gVar.o("min", z.Z(iArr));
            gVar.o("avg", this.f279384e);
        }
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String d() {
        lf0.g gVar = new lf0.g();
        long[] jArr = this.f279387h;
        if (jArr != null) {
            if (jArr.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            gVar.p("max", jArr[0]);
            if (jArr.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            gVar.p("min", jArr[jArr.length - 1]);
            gVar.p("avg", this.f279389j);
        }
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
