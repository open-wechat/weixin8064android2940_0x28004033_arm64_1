package tt2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.view.TouchableGalleryScrollBar;

/* loaded from: classes7.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TouchableGalleryScrollBar f366999d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(TouchableGalleryScrollBar touchableGalleryScrollBar) {
        super(0);
        this.f366999d = touchableGalleryScrollBar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(is4.a.f(this.f366999d.getContext(), R.dimen.f36526d7));
    }
}
