package oz1;

import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f323213d;

    /* renamed from: e */
    public final /* synthetic */ int f323214e;

    /* renamed from: f */
    public final /* synthetic */ int f323215f;

    /* renamed from: g */
    public final /* synthetic */ boolean f323216g;

    /* renamed from: h */
    public final /* synthetic */ int f323217h;

    /* renamed from: i */
    public final /* synthetic */ int f323218i;

    /* renamed from: m */
    public final /* synthetic */ int f323219m;

    /* renamed from: n */
    public final /* synthetic */ Runnable f323220n;

    /* renamed from: o */
    public final /* synthetic */ s f323221o;

    public h(s sVar, int i16, int i17, int i18, boolean z16, int i19, int i26, int i27, Runnable runnable) {
        this.f323221o = sVar;
        this.f323213d = i16;
        this.f323214e = i17;
        this.f323215f = i18;
        this.f323216g = z16;
        this.f323217h = i19;
        this.f323218i = i26;
        this.f323219m = i27;
        this.f323220n = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar;
        int i16 = this.f323213d;
        if (i16 == 90 || i16 == 270) {
            this.f323221o.j("MicroMsg.FaceVideoRecorder", "hy: need make width and height upside down", new Object[0]);
            s sVar2 = this.f323221o;
            sVar2.f323255j = this.f323214e;
            sVar2.f323256k = this.f323215f;
        } else {
            s sVar3 = this.f323221o;
            sVar3.f323255j = this.f323215f;
            sVar3.f323256k = this.f323214e;
        }
        synchronized (this.f323221o.f323247b) {
            sVar = this.f323221o;
            sVar.f323250e = this.f323213d;
            sVar.f323251f = this.f323216g;
            sVar.f323252g = this.f323217h;
        }
        s.a(sVar);
        s.b(this.f323221o);
        s.c(this.f323221o);
        x3.h(new g(this));
    }
}
