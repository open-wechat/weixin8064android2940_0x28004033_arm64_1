package b32;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import oe2.z3;
import pp2.la;

/* loaded from: classes2.dex */
public final class g1 implements la {

    /* renamed from: a */
    public static final g1 f11555a = new g1();

    public void b(ImageView view, FinderAuthInfo finderAuthInfo, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        Drawable drawable = view.getDrawable();
        if (drawable != null) {
            drawable.setColorFilter(null);
        }
        int authIconType = finderAuthInfo != null ? finderAuthInfo.getAuthIconType() : 0;
        String authIconUrl = finderAuthInfo != null ? finderAuthInfo.getAuthIconUrl() : null;
        m2.j("FinderUserApi", "[setAuthIcon] authType:" + authIconType + " authIconUrl:" + authIconUrl, null);
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (authIconType == 1) {
            view.setVisibility(0);
            if (!(authIconUrl == null || authIconUrl.length() == 0)) {
                p1Var.e().c(new z3(authIconUrl, f40.f119621e), view, p1Var.h(oe2.o1.C));
                return;
            } else if (i16 == 0) {
                view.setImageResource(R.raw.icons_filled_star_identify_sold);
                return;
            } else {
                view.setImageDrawable(gk.e(view.getContext(), R.raw.icons_filled_star_identify, is4.a.d(view.getContext(), R.color.a0m)));
                return;
            }
        }
        if (authIconType != 2) {
            view.setVisibility(8);
            return;
        }
        view.setVisibility(0);
        if (!(authIconUrl == null || authIconUrl.length() == 0)) {
            p1Var.e().c(new z3(authIconUrl, f40.f119621e), view, p1Var.h(oe2.o1.C));
        } else if (i16 == 0) {
            view.setImageResource(R.raw.icons_filled_star_identify_enterprise_sold);
        } else {
            view.setImageResource(R.raw.icons_filled_star_identify_enterprise);
        }
    }

    public void c(TextView nickNameView, int i16, ImageView authIconView, int i17, String str) {
        kotlin.jvm.internal.o.g(nickNameView, "nickNameView");
        kotlin.jvm.internal.o.g(authIconView, "authIconView");
        FinderAuthInfo finderAuthInfo = new FinderAuthInfo();
        finderAuthInfo.setAuthIconType(i17);
        finderAuthInfo.setAuthIconUrl(str);
        la.a(this, authIconView, finderAuthInfo, 0, 4, null);
        ViewGroup.LayoutParams layoutParams = nickNameView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (i17 == 1 || i17 == 2) {
            marginLayoutParams.setMarginEnd(i16);
        } else {
            marginLayoutParams.setMarginEnd(0);
        }
        nickNameView.setLayoutParams(marginLayoutParams);
    }
}
