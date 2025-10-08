package om0;

import android.opengl.GLES30;
import com.tencent.mm.sdk.platformtools.e3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f320710d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f320711e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f320712f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f320713g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f320714h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f320715i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, int i16, boolean z16, long j16, boolean z17, long j17) {
        super(0);
        this.f320710d = kVar;
        this.f320711e = i16;
        this.f320712f = z16;
        this.f320713g = j16;
        this.f320714h = z17;
        this.f320715i = j17;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f320710d.f320747v) {
            m2.j(this.f320710d.f320727b, "requestDraw textureId:" + this.f320711e, null);
            try {
                if (this.f320712f) {
                    long j16 = this.f320713g;
                    if (j16 != 0) {
                        GLES30.glWaitSync(j16, 0, -1L);
                        GLES30.glDeleteSync(this.f320713g);
                    }
                }
                if (this.f320714h) {
                    e3 e3Var = tm0.a.f365754a;
                    synchronized (e3Var) {
                        synchronized (e3Var) {
                            while (!e3Var.f182042a) {
                                try {
                                    e3Var.wait();
                                } catch (InterruptedException unused) {
                                }
                            }
                        }
                    }
                }
                pm0.c cVar = this.f320710d.f320726a;
                int i16 = this.f320711e;
                cVar.f328721m = i16;
                rm0.a aVar = cVar.f328715g;
                if (aVar != null) {
                    aVar.r(i16);
                }
                this.f320710d.f320726a.p();
                k kVar = this.f320710d;
                if (kVar.f320732g != null) {
                    kVar.i(this.f320715i);
                    um0.h hVar = this.f320710d.f320730e;
                    if (hVar != null) {
                        um0.i.f374260a.v(hVar.f374256a, hVar.f374257b);
                    }
                }
                di5.l lVar = this.f320710d.f320731f;
                if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                }
            } catch (Exception e16) {
                m2.n(this.f320710d.f320727b, e16, "", new Object[0]);
                di5.l lVar2 = this.f320710d.f320731f;
                if (lVar2 != null) {
                    lVar2.invoke(Boolean.FALSE);
                }
            }
        } else {
            m2.e(this.f320710d.f320727b, "requestDraw not init now", null);
        }
        return oh5.f0.f319900a;
    }
}
