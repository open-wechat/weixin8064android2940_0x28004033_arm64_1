package ra1;

import android.view.MenuItem;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import tw4.j4;

/* loaded from: classes3.dex */
public final class k0 implements j4 {

    /* renamed from: a, reason: collision with root package name */
    public static final k0 f343754a = new k0();

    @Override // tw4.j4
    public final void a(ImageView imageView, ImageView imageView2, MenuItem menuItem) {
        imageView.setBackgroundResource(R.drawable.f37611cx);
        imageView.setImageResource(R.raw.app_brand_open_material_badge_icon);
        int iB = is4.a.b(a3.f181960a, 3);
        imageView.setPadding(iB, iB, iB, iB);
    }
}
