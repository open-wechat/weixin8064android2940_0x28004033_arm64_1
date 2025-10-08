package lk;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class h {

    /* renamed from: g */
    public static h f298513g;

    /* renamed from: a */
    public final ArrayList f298514a = new ArrayList();

    /* renamed from: b */
    public final Object f298515b = new Object();

    /* renamed from: c */
    public final long f298516c = 10000000;

    /* renamed from: d */
    public int f298517d = 0;

    /* renamed from: e */
    public int f298518e = 0;

    /* renamed from: f */
    public int f298519f = 0;

    public static h a() {
        if (f298513g == null) {
            synchronized (i.class) {
                if (f298513g == null) {
                    f298513g = new h();
                }
            }
        }
        return f298513g;
    }

    public kk.e b() {
        synchronized (this.f298515b) {
            if (this.f298514a.size() > 0) {
                ArrayList arrayList = this.f298514a;
                return (kk.e) arrayList.remove(arrayList.size() - 1);
            }
            int i16 = this.f298517d;
            if (i16 >= this.f298516c) {
                int i17 = this.f298519f + 1;
                this.f298519f = i17;
                if (i17 % 100 == 0) {
                    Object[] objArr = {Integer.valueOf(i16)};
                    int i18 = uk.b.f373543a;
                    m2.e("MicroMsg.Mix.AudioPcmDataTrackFixedSizePool", "size >= FIX_SIZE, size:%d", objArr);
                }
                return null;
            }
            int i19 = this.f298518e + 1;
            this.f298518e = i19;
            this.f298517d = i19 * 3536;
            Object[] objArr2 = {Integer.valueOf(i19)};
            int i26 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioPcmDataTrackFixedSizePool", "pool tract count:%d", objArr2);
            if (this.f298519f > 0) {
                this.f298519f = 0;
            }
            kk.e eVar = new kk.e();
            eVar.f290826g = true;
            return eVar;
        }
    }

    public void c(kk.e eVar) {
        if (eVar == null || eVar.f290825f == null || !eVar.f290826g) {
            return;
        }
        eVar.a();
        synchronized (this.f298515b) {
            this.f298514a.add(0, eVar);
        }
    }
}
