package jk2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import pp2.r5;

/* loaded from: classes2.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeImageView f280584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f280585e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r5 f280586f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(WeImageView weImageView, m0 m0Var, r5 r5Var) {
        super(2);
        this.f280584d = weImageView;
        this.f280585e = m0Var;
        this.f280586f = r5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String url = (String) obj;
        Bitmap bitmap = (Bitmap) obj2;
        kotlin.jvm.internal.o.g(url, "url");
        WeImageView weImageView = this.f280584d;
        if (bitmap != null) {
            weImageView.setAlpha(0.8f);
            weImageView.setImageDrawable(new BitmapDrawable(weImageView.getResources(), bitmap));
        } else {
            weImageView.setAlpha(1.0f);
            this.f280585e.sb(weImageView, this.f280586f);
        }
        return oh5.f0.f319900a;
    }
}
