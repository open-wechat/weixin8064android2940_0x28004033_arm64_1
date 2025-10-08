package tt2;

import android.graphics.Paint;
import com.tencent.mm.plugin.gallery.view.TouchableGalleryScrollBar;

/* loaded from: classes7.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TouchableGalleryScrollBar f366988d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(TouchableGalleryScrollBar touchableGalleryScrollBar) {
        super(0);
        this.f366988d = touchableGalleryScrollBar;
    }

    @Override // di5.a
    public Object invoke() {
        Paint paint = new Paint(6);
        paint.setColor(this.f366988d.f130275r);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }
}
