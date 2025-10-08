package md2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f303943d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f303944e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(View view, di5.l lVar) {
        super(1);
        this.f303943d = view;
        this.f303944e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        di5.l lVar = this.f303944e;
        if (bitmap != null) {
            View view = this.f303943d;
            if (view instanceof ImageView) {
                ((ImageView) view).setImageDrawable(new BitmapDrawable(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources(), bitmap));
            } else {
                view.setBackground(new BitmapDrawable(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources(), bitmap));
            }
            if (lVar != null) {
                lVar.invoke(bitmap);
            }
        } else if (lVar != null) {
            lVar.invoke(null);
        }
        return oh5.f0.f319900a;
    }
}
