package xp0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.ReplaceStyleView;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class j extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ ReplaceStyleView f425785d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ReplaceStyleView replaceStyleView) {
        super(2);
        this.f425785d = replaceStyleView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        vp0.a data = (vp0.a) obj2;
        o.g(data, "data");
        h hVar = this.f425785d.selectedStickerStyleCallback;
        if (hVar != null) {
            hVar.k1(data);
        }
        return f0.f319900a;
    }
}
