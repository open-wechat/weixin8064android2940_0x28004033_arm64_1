package e22;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.finder.activity.uic.FinderActivityParticipateUIC;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.profile.uic.n2;
import com.tencent.mm.plugin.finder.view.rj;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import d05.z;
import g32.u5;
import j42.v;
import kotlin.jvm.internal.o;
import rg0.j1;
import rj.l;
import wq4.po0;
import wq4.sw0;
import wq4.vr2;
import wq4.xw0;
import y45.n;

/* loaded from: classes2.dex */
public final class i extends z12.g implements u0 {

    /* renamed from: f, reason: collision with root package name */
    public final vr2 f218025f;

    /* renamed from: g, reason: collision with root package name */
    public final sw0 f218026g;

    /* renamed from: h, reason: collision with root package name */
    public i1 f218027h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(vr2 vr2Var, AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f218025f = vr2Var;
        this.f218026g = vr2Var != null ? (sw0) vr2Var.getCustom(16) : null;
    }

    @Override // z12.g
    public void c(i1 bottomSheet) {
        o.g(bottomSheet, "bottomSheet");
        bottomSheet.f198463m = new c(this);
        bottomSheet.f198475t = new d(this);
    }

    @Override // z12.g
    public View d() throws Resources.NotFoundException {
        AppCompatActivity appCompatActivity = this.f441035d;
        View viewInflate = ad.b(appCompatActivity).inflate(R.layout.adw, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.f39301ht);
        String string = appCompatActivity.getResources().getString(R.string.ci_);
        o.f(string, "getString(...)");
        String string2 = appCompatActivity.getResources().getString(R.string.f4k, string);
        o.f(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2.concat(" "));
        Drawable drawableE = gk.e(appCompatActivity, R.raw.icons_outlined_arrow, appCompatActivity.getResources().getColor(R.color.FG_1));
        drawableE.setBounds(0, 0, (int) appCompatActivity.getResources().getDimension(R.dimen.f37239xh), (int) appCompatActivity.getResources().getDimension(R.dimen.f36490c9));
        spannableString.setSpan(new n(drawableE, 1), spannableString.length() - 1, spannableString.length(), 17);
        spannableString.setSpan(new rj(string2, appCompatActivity.getResources().getColor(R.color.f36092uf), appCompatActivity.getResources().getColor(R.color.a9e), false, false, new e(this)), string2.length() - 6, string2.length(), 17);
        textView.setOnTouchListener(new w0(appCompatActivity));
        textView.setText(spannableString);
        return viewInflate;
    }

    @Override // z12.g
    public void i(Context context, View menuView, int i16, MenuItem menuItem) {
        o.g(context, "context");
        o.g(menuView, "menuView");
        o.g(menuItem, "menuItem");
        w12.g.d(w12.g.f388338a, this.f441035d, menuView, "finder_forward_share_to_chat", 0, 8, null);
    }

    @Override // z12.g
    public void k(Context context, View menuView, int i16, MenuItem menuItem) {
        o.g(context, "context");
        o.g(menuView, "menuView");
        o.g(menuItem, "menuItem");
        w12.g.d(w12.g.f388338a, this.f441035d, menuView, "finder_forward_share_to_sns", 0, 8, null);
    }

    @Override // z12.g
    public boolean m() {
        sw0 sw0Var = this.f218026g;
        boolean zK0 = x8.K0(sw0Var != null ? sw0Var.getString(2) : null);
        StringBuilder sb6 = new StringBuilder("notShare ");
        sb6.append(zK0);
        sb6.append(", ");
        sb6.append(x8.K0(sw0Var != null ? sw0Var.getString(2) : null));
        m2.j("FinderActivityShareHandler", sb6.toString(), null);
        return zK0;
    }

    @Override // z12.g
    public void n() {
        j1.d().a(5909, this);
    }

    @Override // z12.g
    public void o() {
        j1.d().s(5909, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        String username;
        FinderContact finderContact;
        if ((n1Var instanceof u5) && ((u5) n1Var).f235743g == 1) {
            AppCompatActivity activity = this.f441035d;
            if (i16 == 0 && i17 == 0) {
                l lVar = n2.f117144s;
                l lVar2 = n2.f117144s;
                sw0 sw0Var = this.f218026g;
                if (sw0Var == null || (finderContact = (FinderContact) sw0Var.getCustom(1)) == null || (username = finderContact.getUsername()) == null) {
                    username = "";
                }
                lVar2.remove(username);
                if (activity.isFinishing()) {
                    return;
                }
                activity.finish();
                return;
            }
            if (i17 == -4059) {
                o.g(activity, "activity");
                FinderActivityParticipateUIC finderActivityParticipateUIC = (FinderActivityParticipateUIC) z.f207384a.a(activity).a(FinderActivityParticipateUIC.class);
                WeImageView weImageView = finderActivityParticipateUIC.f96326i;
                if (weImageView != null) {
                    weImageView.setVisibility(8);
                }
                TextView textView = finderActivityParticipateUIC.f96327m;
                if (textView == null) {
                    return;
                }
                textView.setText(finderActivityParticipateUIC.J3());
            }
        }
    }

    @Override // z12.g
    public void p() {
        r7 r7Var = r7.f97042a;
        AppCompatActivity appCompatActivity = this.f441035d;
        o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) appCompatActivity;
        sw0 sw0Var = this.f218026g;
        String string = sw0Var != null ? sw0Var.getString(2) : null;
        long integer = sw0Var != null ? sw0Var.getInteger(4) : 0L;
        String string2 = sw0Var != null ? sw0Var.getString(5) : null;
        if (string2 == null) {
            string2 = "";
        }
        r7.K(r7Var, mMActivity, string, 7, integer, string2, w(), null, 9, "", x(), null, null, 3072, null);
    }

    @Override // z12.g
    public void r() {
        r7 r7Var = r7.f97042a;
        AppCompatActivity appCompatActivity = this.f441035d;
        o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) appCompatActivity;
        sw0 sw0Var = this.f218026g;
        String string = sw0Var != null ? sw0Var.getString(2) : null;
        long integer = sw0Var != null ? sw0Var.getInteger(4) : 0L;
        String string2 = sw0Var != null ? sw0Var.getString(5) : null;
        if (string2 == null) {
            string2 = "";
        }
        r7.L(r7Var, mMActivity, string, 7, integer, string2, w(), null, 9, "", x(), null, null, 3072, null);
    }

    @Override // z12.g
    public boolean u() {
        xw0 xw0Var;
        boolean z16 = false;
        sw0 sw0Var = this.f218026g;
        if (sw0Var != null && (xw0Var = (xw0) sw0Var.getCustom(18)) != null && !xw0Var.getBoolean(6)) {
            z16 = true;
        }
        return true ^ z16;
    }

    public final String w() {
        AppCompatActivity activity = this.f441035d;
        o.g(activity, "activity");
        int i16 = ((FinderActivityParticipateUIC) z.f207384a.a(activity).a(FinderActivityParticipateUIC.class)).f96332r;
        sw0 sw0Var = this.f218026g;
        return v.a(sw0Var != null ? (xw0) sw0Var.getCustom(18) : null, activity, i16);
    }

    public final po0 x() {
        String string;
        String nickname;
        CharSequence text;
        xw0 xw0Var;
        FinderContact finderContact;
        po0 po0Var = new po0();
        sw0 sw0Var = this.f218026g;
        po0Var.set(0, ah0.v.t(sw0Var != null ? sw0Var.getLong(0) : 0L));
        if (sw0Var == null || (string = sw0Var.getString(2)) == null) {
            string = "";
        }
        po0Var.set(1, string);
        if (sw0Var == null || (finderContact = (FinderContact) sw0Var.getCustom(1)) == null || (nickname = finderContact.getNickname()) == null) {
            nickname = "";
        }
        po0Var.set(2, nickname);
        po0Var.set(4, Long.valueOf(sw0Var != null ? sw0Var.getLong(17) : 0L));
        if (sw0Var == null || (xw0Var = (xw0) sw0Var.getCustom(18)) == null || (text = xw0Var.getString(8)) == null) {
            text = a3.f181960a.getText(R.string.cmu);
        }
        String str = (String) text;
        po0Var.set(5, str != null ? str : "");
        return po0Var;
    }
}
