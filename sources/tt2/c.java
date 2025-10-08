package tt2;

import android.content.Context;
import com.tencent.mm.plugin.gallery.view.AlbumScrollBarContainer;
import com.tencent.mm.plugin.gallery.view.TouchableGalleryScrollBar;

/* loaded from: classes7.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AlbumScrollBarContainer f366978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AlbumScrollBarContainer albumScrollBarContainer) {
        super(0);
        this.f366978d = albumScrollBarContainer;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f366978d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new TouchableGalleryScrollBar(context, null);
    }
}
