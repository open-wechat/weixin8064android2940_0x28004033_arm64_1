package pc2;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f326530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeImageView f326531e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Bitmap bitmap, WeImageView weImageView) {
        super(0);
        this.f326530d = bitmap;
        this.f326531e = weImageView;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f326530d;
        if (bitmap != null) {
            Bitmap bitmapO0 = x.o0(bitmap, false, 8.0f);
            WeImageView weImageView = this.f326531e;
            weImageView.setImageBitmap(bitmapO0);
            weImageView.setVisibility(0);
        }
        return f0.f319900a;
    }
}
