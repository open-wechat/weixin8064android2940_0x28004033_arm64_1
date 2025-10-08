package om0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f320664d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Surface f320665e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f320666f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f320667g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f320668h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(k kVar, Surface surface, int i16, int i17, di5.l lVar) {
        super(0);
        this.f320664d = kVar;
        this.f320665e = surface;
        this.f320666f = i16;
        this.f320667g = i17;
        this.f320668h = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        SurfaceTexture surfaceTexture;
        try {
            this.f320664d.getClass();
            this.f320664d.f320730e = um0.g.l(um0.i.f374260a, this.f320665e, null, this.f320666f, this.f320667g, null, 18, null);
            this.f320664d.f320726a.k(true);
            k kVar = this.f320664d;
            pm0.c cVar = kVar.f320726a;
            synchronized (cVar) {
                surfaceTexture = cVar.f328717i;
            }
            kVar.f320733h = surfaceTexture;
            k kVar2 = this.f320664d;
            SurfaceTexture surfaceTexture2 = kVar2.f320733h;
            if (surfaceTexture2 != null) {
                surfaceTexture2.setOnFrameAvailableListener(new j(kVar2));
            }
            this.f320664d.f320747v = true;
            di5.l lVar = this.f320668h;
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        } catch (Exception e16) {
            m2.n(this.f320664d.f320727b, e16, "initWithSurface failed", new Object[0]);
            di5.l lVar2 = this.f320668h;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.FALSE);
            }
        }
        return oh5.f0.f319900a;
    }
}
