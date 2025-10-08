package u32;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import pp2.f5;
import pp2.la;

/* loaded from: classes2.dex */
public final class l0 {

    /* renamed from: a */
    public static final l0 f369383a = new l0();

    public final int a(Context context, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(context, "context");
        return z16 ? z17 ? context.getResources().getColor(R.color.BW_90, null) : context.getResources().getColor(R.color.Red_100, null) : z17 ? context.getResources().getColor(R.color.BW_90, null) : context.getResources().getColor(R.color.BW_0_Alpha_0_5, null);
    }

    public final void b(Context context, sf2.y0 item, ImageView authView) {
        FinderAuthInfo finderAuthInfo;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(authView, "authView");
        FinderContact author_contact = item.f355659d.D0().getAuthor_contact();
        FinderAuthInfo authInfo = author_contact != null ? author_contact.getAuthInfo() : null;
        if (authInfo == null && kotlin.jvm.internal.o.b(item.f355659d.e1(), np2.c.e(context))) {
            b32.s1 s1VarB = b32.h.f11556a.b(item.f355659d.e1());
            finderAuthInfo = s1VarB != null ? s1VarB.field_authInfo : null;
        } else {
            finderAuthInfo = authInfo;
        }
        ((f5) bv4.n0.c(f5.class)).getClass();
        la.a(b32.g1.f11555a, authView, finderAuthInfo, 0, 4, null);
        if (authView.getVisibility() == 0 || !item.f355659d.i1()) {
            return;
        }
        authView.setVisibility(0);
        authView.setImageDrawable(gk.e(context, R.raw.icons_outlined_finder_icon, is4.a.d(context, R.color.a7)));
    }

    public final void c(Context context, WeImageView awesomeIv, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(awesomeIv, "awesomeIv");
        int iA = a(context, z16, z17);
        awesomeIv.setImageResource(z16 ? R.raw.icons_filled_good : R.raw.icons_outlined_star_new);
        awesomeIv.setIconColor(iA);
    }

    public final void d(Context context, TextView awesomeTv, boolean z16, int i16, boolean z17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(awesomeTv, "awesomeTv");
        if (i16 > 0) {
            awesomeTv.setVisibility(0);
            awesomeTv.setText(com.tencent.mm.plugin.finder.assist.w2.d(i16));
        } else {
            awesomeTv.setVisibility(8);
            awesomeTv.setText("");
        }
        if (z17) {
            awesomeTv.setTextColor(context.getResources().getColor(R.color.BW_90, null));
        } else if (z16) {
            awesomeTv.setTextColor(context.getResources().getColor(R.color.Red_100, null));
        } else {
            awesomeTv.setTextColor(context.getResources().getColor(R.color.FG_1, null));
        }
    }
}
