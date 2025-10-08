package sv0;

import com.tencent.mm.plugin.imgenc.MMIMAGEENCJNI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public long f359307a = 0;

    /* renamed from: b, reason: collision with root package name */
    public long f359308b;

    public a(long j16) {
        this.f359308b = 0L;
        String strValueOf = String.valueOf(j16);
        m2.j("MicroMsg.EncEngine", "init  key  enckey " + strValueOf + "  hashcode " + hashCode(), null);
        this.f359308b = MMIMAGEENCJNI.open(strValueOf);
        try {
            m2.j("MicroMsg.EncEngine", "mNativePtr " + this.f359308b + " " + hashCode(), null);
        } catch (Exception e16) {
            m2.e("MicroMsg.EncEngine", "exception " + e16.getMessage(), null);
        }
    }
}
