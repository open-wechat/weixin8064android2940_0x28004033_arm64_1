package s74;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;

/* loaded from: classes3.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f353612d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f353613e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Bitmap bitmap, View view) {
        super(0);
        this.f353612d = bitmap;
        this.f353613e = view;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f353613e;
        Bitmap bitmap = this.f353612d;
        if (bitmap == null || bitmap.isRecycled()) {
            if (view != null) {
                view.setBackground(null);
            }
        } else if (view != null) {
            view.setBackground(new BitmapDrawable(view.getResources(), bitmap));
        }
        return oh5.f0.f319900a;
    }
}
