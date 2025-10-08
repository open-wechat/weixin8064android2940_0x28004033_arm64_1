package cb4;

import android.view.Surface;
import com.tencent.tav.decoder.RenderContext;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f21833d;

    /* renamed from: e */
    public final /* synthetic */ Surface f21834e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l lVar, Surface surface) {
        super(0);
        this.f21833d = lVar;
        this.f21834e = surface;
    }

    @Override // di5.a
    public Object invoke() {
        l lVar = this.f21833d;
        lVar.f21844c = new RenderContext(lVar.f21845d, lVar.f21846e, this.f21834e);
        d dVar = new d();
        lVar.f21852k = dVar;
        int i16 = lVar.f21845d;
        int i17 = lVar.f21846e;
        dVar.f21811a = i16;
        dVar.f21812b = i17;
        return f0.f319900a;
    }
}
