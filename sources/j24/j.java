package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.GalleryRecyclerView;

/* loaded from: classes4.dex */
public final class j extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ GalleryRecyclerView f276327d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(GalleryRecyclerView galleryRecyclerView) {
        super(2);
        this.f276327d = galleryRecyclerView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        float fFloatValue = ((Number) obj2).floatValue();
        di5.p onScrollCallback = this.f276327d.getOnScrollCallback();
        if (onScrollCallback != null) {
            onScrollCallback.invoke(Integer.valueOf(iIntValue), Float.valueOf(fFloatValue));
        }
        return oh5.f0.f319900a;
    }
}
