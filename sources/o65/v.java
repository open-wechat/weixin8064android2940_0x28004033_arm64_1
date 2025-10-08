package o65;

import android.view.Surface;
import com.tencent.tav.decoder.RenderContext;

/* loaded from: classes13.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f316954d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Surface f316955e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, Surface surface) {
        super(0);
        this.f316954d = wVar;
        this.f316955e = surface;
    }

    @Override // di5.a
    public Object invoke() {
        RenderContext renderContext = this.f316954d.f316961f;
        if (renderContext != null) {
            renderContext.setSurface(this.f316955e);
        }
        return oh5.f0.f319900a;
    }
}
