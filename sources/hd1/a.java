package hd1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;
import gd1.q;
import kotlin.jvm.internal.o;
import m71.d0;

/* loaded from: classes8.dex */
public final class a extends AbstractVideoTextureView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView
    public m71.e b() {
        gd1.f fVar = q.N;
        Context context = getContext();
        o.f(context, "getContext(...)");
        q qVarB = gd1.f.b(fVar, context, null, false, null, 14, null);
        return qVarB != null ? qVarB : new d0();
    }
}
