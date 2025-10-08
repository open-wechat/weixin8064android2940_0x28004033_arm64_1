package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.more_template.MoreTemplateFakeView;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;

/* loaded from: classes6.dex */
public final class k8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MoreTemplateFakeView f426486d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(MoreTemplateFakeView moreTemplateFakeView) {
        super(1);
        this.f426486d = moreTemplateFakeView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f426486d.setImportMediaItem((GalleryItem$MediaItem) obj);
        return oh5.f0.f319900a;
    }
}
