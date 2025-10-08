package sr0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f358158d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(Context context) {
        super(0);
        this.f358158d = context;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Drawable drawable = js4.m.a(this.f358158d).getDrawable(R.drawable.cng, null);
        drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        return drawable;
    }
}
