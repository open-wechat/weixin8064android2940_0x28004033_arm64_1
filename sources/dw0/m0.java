package dw0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vn.v1;

/* loaded from: classes13.dex */
public class m0 implements jt.z0 {

    /* renamed from: h */
    public static int f216677h = 100;

    /* renamed from: d */
    public wk.w f216681d;

    /* renamed from: e */
    public bl.g f216682e;

    /* renamed from: a */
    public String f216678a = null;

    /* renamed from: b */
    public int f216679b = 0;

    /* renamed from: c */
    public int f216680c = 0;

    /* renamed from: f */
    public final Object f216683f = new Object();

    /* renamed from: g */
    public final wk.v f216684g = new l0(this);

    @Override // wk.d
    public int a() {
        return this.f216681d.D;
    }

    @Override // wk.d
    public void b(com.tencent.mm.modelbase.e1 e1Var) {
    }

    public final void c() {
        synchronized (this.f216683f) {
            wk.w wVar = this.f216681d;
            if (wVar != null) {
                wVar.l();
                this.f216681d = null;
            }
            bl.g gVar = this.f216682e;
            if (gVar != null) {
                gVar.d();
                this.f216682e = null;
            }
        }
    }

    @Override // wk.d
    public int d() {
        int i16 = this.f216679b;
        this.f216679b = 0;
        if (i16 > f216677h) {
            f216677h = i16;
        }
        return (i16 * 100) / f216677h;
    }

    @Override // wk.d
    public int getStatus() {
        return this.f216680c;
    }

    @Override // wk.d
    public boolean startRecord(String str) {
        if (!x8.K0(this.f216678a)) {
            m2.e("MicroMsg.SpeexRecorder", "Duplicate Call startRecord , maybe Stop Fail Before", null);
            return false;
        }
        m2.j("MicroMsg.SpeexRecorder", "[startRecord] fileName:%s", str);
        this.f216680c = 1;
        this.f216679b = 0;
        synchronized (this.f216683f) {
            wk.w wVar = new wk.w(16000, 1, 0);
            this.f216681d = wVar;
            wVar.f392685m = -19;
            int i16 = v1.f384945m.f384863i;
            if (i16 > 0) {
                wVar.h(i16, true);
            } else {
                wVar.h(5, false);
            }
            this.f216681d.i(false);
            this.f216681d.f392697y = this.f216684g;
            bl.g gVar = new bl.g();
            this.f216682e = gVar;
            if (!gVar.b(str)) {
                m2.e("MicroMsg.SpeexRecorder", "init speex writer failed", null);
                c();
                this.f216680c = -1;
                return false;
            }
            if (this.f216681d.k()) {
                this.f216678a = str;
                return true;
            }
            m2.e("MicroMsg.SpeexRecorder", "start record failed", null);
            c();
            this.f216680c = -1;
            return false;
        }
    }

    @Override // wk.d
    public boolean stopRecord() {
        this.f216678a = null;
        this.f216680c = 0;
        c();
        return true;
    }
}
