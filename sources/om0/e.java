package om0;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f320696d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f320697e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f320698f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f320699g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bitmap f320700h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(k kVar, boolean z16, long j16, Bitmap bitmap, Bitmap bitmap2) {
        super(0);
        this.f320696d = kVar;
        this.f320697e = z16;
        this.f320698f = j16;
        this.f320699g = bitmap;
        this.f320700h = bitmap2;
    }

    @Override // di5.a
    public Object invoke() {
        if (!this.f320696d.f320747v) {
            m2.e(this.f320696d.f320727b, "requestDraw not init now", null);
        } else if (!this.f320697e || this.f320696d.f320734i) {
            try {
                String str = this.f320696d.f320727b;
                boolean z16 = x8.f182599a;
                SystemClock.elapsedRealtime();
                pm0.c cVar = this.f320696d.f320726a;
                if (cVar instanceof pm0.d) {
                    kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.media.render.MixRenderer");
                    ((pm0.d) cVar).v(this.f320699g, this.f320700h);
                }
                String str2 = this.f320696d.f320727b;
                SystemClock.elapsedRealtime();
                SystemClock.elapsedRealtime();
                k kVar = this.f320696d;
                if (kVar.f320732g != null) {
                    kVar.i(this.f320698f);
                    um0.h hVar = this.f320696d.f320730e;
                    if (hVar != null) {
                        um0.i.f374260a.v(hVar.f374256a, hVar.f374257b);
                    }
                    String str3 = this.f320696d.f320727b;
                    SystemClock.elapsedRealtime();
                }
                di5.l lVar = this.f320696d.f320731f;
                if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                }
            } catch (Exception e16) {
                m2.n(this.f320696d.f320727b, e16, "", new Object[0]);
                di5.l lVar2 = this.f320696d.f320731f;
                if (lVar2 != null) {
                    lVar2.invoke(Boolean.FALSE);
                }
            }
        } else {
            m2.j(this.f320696d.f320727b, "waitFistFrameAvailable and not firstFrameAvailable now, ignore", null);
            di5.l lVar3 = this.f320696d.f320731f;
            if (lVar3 != null) {
                lVar3.invoke(Boolean.TRUE);
            }
        }
        return oh5.f0.f319900a;
    }
}
