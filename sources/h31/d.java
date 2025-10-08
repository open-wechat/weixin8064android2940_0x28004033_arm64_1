package h31;

import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import m31.s;
import ng.y;
import oh5.f0;

/* loaded from: classes8.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final d f258685d = new d();

    public d() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MagicBrushView it = (MagicBrushView) obj;
        o.g(it, "it");
        m2.j("MicroMsg.WAGameJsApiInsertWebRTCRendererView", "InsertVideoPlayer, info: change viewType to TextureView", null);
        if (it.getViewType() != y.TextureView) {
            it.setRendererView(new s(it.getContext()));
            it.setOpaque(false);
        }
        return f0.f319900a;
    }
}
