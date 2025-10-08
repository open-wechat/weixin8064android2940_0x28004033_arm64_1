package tt2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.view.TouchableGalleryScrollBar;

/* loaded from: classes7.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TouchableGalleryScrollBar f366997d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(TouchableGalleryScrollBar touchableGalleryScrollBar) {
        super(0);
        this.f366997d = touchableGalleryScrollBar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(is4.a.f(this.f366997d.getContext(), R.dimen.f36526d7));
    }
}
