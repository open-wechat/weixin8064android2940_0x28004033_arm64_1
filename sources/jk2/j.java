package jk2;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f280571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeImageView f280572e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f280573f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Bitmap bitmap, WeImageView weImageView, m0 m0Var) {
        super(0);
        this.f280571d = bitmap;
        this.f280572e = weImageView;
        this.f280573f = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f280571d;
        if (bitmap != null) {
            WeImageView weImageView = this.f280572e;
            weImageView.setIconColor(0);
            weImageView.setColorFilter((ColorFilter) null);
            int iD = is4.a.d(weImageView.getContext(), R.color.FG_0);
            Pattern pattern = m0.f280589g;
            m0 m0Var = this.f280573f;
            m0Var.getClass();
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
            m0Var.Ka(bitmapDrawable, iD);
            weImageView.setImageDrawable(bitmapDrawable);
        }
        return oh5.f0.f319900a;
    }
}
