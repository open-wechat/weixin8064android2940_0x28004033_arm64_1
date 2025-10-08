package r72;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.gk;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import y45.n;

/* loaded from: classes.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c f342946d = new c();

    public c() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Drawable drawableE = gk.e(a3.f181960a, R.raw.icons_filled_channel, Color.parseColor("#B2B2B2"));
        o.f(drawableE, "getColorDrawable(...)");
        int dimensionPixelSize = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36506cn);
        drawableE.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        return new n(drawableE, 1);
    }
}
