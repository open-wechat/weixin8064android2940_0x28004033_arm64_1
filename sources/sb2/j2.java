package sb2;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.gk;

/* loaded from: classes3.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f354505d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(p2 p2Var) {
        super(0);
        this.f354505d = p2Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Drawable drawable = a3.f181960a.getResources().getDrawable(R.raw.arrow_right_regular);
        gk.f(drawable, a3.f181960a.getResources().getColor(R.color.f35393an));
        p2 p2Var = this.f354505d;
        drawable.setBounds(0, 0, ((Number) ((oh5.n) p2Var.f354559i).getValue()).intValue(), ((Number) ((oh5.n) p2Var.f354560j).getValue()).intValue());
        return drawable;
    }
}
