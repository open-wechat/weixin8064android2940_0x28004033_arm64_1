package om0;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EGLContext f320672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f320673e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f320674f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f320675g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f320676h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(EGLContext eGLContext, k kVar, int i16, int i17, di5.l lVar) {
        super(0);
        this.f320672d = eGLContext;
        this.f320673e = kVar;
        this.f320674f = i16;
        this.f320675g = i17;
        this.f320676h = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        SurfaceTexture surfaceTexture;
        try {
            if (this.f320672d == null) {
                this.f320673e.getClass();
                this.f320673e.f320730e = um0.g.l(um0.i.f374260a, null, null, this.f320674f, this.f320675g, null, 16, null);
                this.f320673e.f320726a.k(true);
                k kVar = this.f320673e;
                pm0.c cVar = kVar.f320726a;
                synchronized (cVar) {
                    surfaceTexture = cVar.f328717i;
                }
                kVar.f320733h = surfaceTexture;
            } else {
                this.f320673e.getClass();
                this.f320673e.f320730e = um0.i.f374260a.a(this.f320672d, null, this.f320674f, this.f320675g);
                this.f320673e.f320726a.k(false);
            }
            m2.j(this.f320673e.f320727b, this.f320673e.hashCode() + " initWithSize finish", null);
            this.f320673e.f320747v = true;
            di5.l lVar = this.f320676h;
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        } catch (Exception e16) {
            m2.n(this.f320673e.f320727b, e16, "initWithSize error!", new Object[0]);
            di5.l lVar2 = this.f320676h;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.FALSE);
            }
        }
        return oh5.f0.f319900a;
    }
}
