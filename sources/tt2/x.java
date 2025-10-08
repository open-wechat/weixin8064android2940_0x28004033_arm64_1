package tt2;

import com.tencent.mm.plugin.gallery.view.TouchableGalleryScrollBar;

/* loaded from: classes7.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TouchableGalleryScrollBar f367000d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(TouchableGalleryScrollBar touchableGalleryScrollBar) {
        super(0);
        this.f367000d = touchableGalleryScrollBar;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f367000d.getIndicatorBitmap();
    }
}
