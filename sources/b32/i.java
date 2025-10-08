package b32;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.QImageView;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f11559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f11560e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(View view, Bitmap bitmap) {
        super(0);
        this.f11559d = view;
        this.f11560e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f11559d;
        boolean z16 = view instanceof QImageView;
        Bitmap bitmap = this.f11560e;
        if (z16) {
            ((QImageView) view).setImageBitmap(bitmap);
        } else if (view instanceof MMImageView) {
            ((MMImageView) view).setImageBitmap(bitmap);
        }
        return oh5.f0.f319900a;
    }
}
