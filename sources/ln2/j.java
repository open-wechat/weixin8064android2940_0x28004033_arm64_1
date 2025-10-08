package ln2;

import com.tencent.mm.plugin.finder.video.sticker.StickerEffectView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes10.dex */
public final class j extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ k f298851d;

    /* renamed from: e */
    public final /* synthetic */ StickerEffectView f298852e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, StickerEffectView stickerEffectView) {
        super(1);
        this.f298851d = kVar;
        this.f298852e = stickerEffectView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.a loadMoreCallback;
        if (((Number) obj).intValue() >= this.f298851d.f298855c.getItemCount() - 4 && (loadMoreCallback = this.f298852e.getLoadMoreCallback()) != null) {
            loadMoreCallback.invoke();
        }
        return f0.f319900a;
    }
}
