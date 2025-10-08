package h22;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import cl2.k;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import dl2.t;
import j42.f0;
import j42.o0;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import oq4.l;
import wq4.bb2;
import wq4.jb2;
import wq4.po0;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class i extends z12.g {

    /* renamed from: f */
    public final vr2 f258451f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(vr2 vr2Var, AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f258451f = vr2Var;
    }

    public final po0 A() {
        jb2 jb2Var;
        po0 po0Var = new po0();
        vr2 vr2Var = this.f258451f;
        po0Var.set(0, v.t((vr2Var == null || (jb2Var = (jb2) vr2Var.getCustom(19)) == null) ? 0L : jb2Var.getLong(0)));
        po0Var.set(1, x());
        po0Var.set(5, z() ? a3.f181960a.getText(R.string.lw2).toString() : a3.f181960a.getText(R.string.eqg).toString());
        return po0Var;
    }

    @Override // z12.g
    public void f() {
        String string;
        jb2 jb2Var;
        bb2 bb2Var;
        jb2 jb2Var2;
        vr2 vr2Var = this.f258451f;
        long j16 = (vr2Var == null || (jb2Var2 = (jb2) vr2Var.getCustom(19)) == null) ? 0L : jb2Var2.getLong(0);
        boolean z16 = z();
        AppCompatActivity context = this.f441035d;
        if (z16) {
            c52.b bVar = c52.b.f19625a;
            o.g(context, "activity");
            FinderItem finderItemH = k.f24702a.h(f0.b(context));
            BaseFinderFeed baseFinderFeedP = finderItemH != null ? t.f214868a.p(finderItemH) : null;
            c52.b.d(bVar, context, baseFinderFeedP != null ? baseFinderFeedP.getItemId() : 0L, 0L, 10009, j16, false, null, 100, null);
            return;
        }
        if (vr2Var == null || (jb2Var = (jb2) vr2Var.getCustom(19)) == null || (bb2Var = (bb2) jb2Var.getCustom(3)) == null || (string = bb2Var.getString(12)) == null) {
            string = "";
        }
        o.g(context, "context");
        String str = String.format("https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=%d&song_id=%s=&topic_id=%s", Arrays.copyOf(new Object[]{83, string, v.t(j16)}, 3));
        o.f(str, "format(...)");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // z12.g
    public void i(Context context, View menuView, int i16, MenuItem menuItem) {
        o.g(context, "context");
        o.g(menuView, "menuView");
        o.g(menuItem, "menuItem");
        y(menuView, "finder_forward_share_to_chat");
    }

    @Override // z12.g
    public void k(Context context, View menuView, int i16, MenuItem menuItem) {
        o.g(context, "context");
        o.g(menuView, "menuView");
        o.g(menuItem, "menuItem");
        y(menuView, "finder_forward_share_to_sns");
    }

    @Override // z12.g
    public boolean m() {
        jb2 jb2Var;
        vr2 vr2Var = this.f258451f;
        String string = (vr2Var == null || (jb2Var = (jb2) vr2Var.getCustom(19)) == null) ? null : jb2Var.getString(1);
        return string == null || string.length() == 0;
    }

    @Override // z12.g
    public void p() {
        jb2 jb2Var;
        r7 r7Var = r7.f97042a;
        AppCompatActivity appCompatActivity = this.f441035d;
        o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) appCompatActivity;
        String strX = x();
        vr2 vr2Var = this.f258451f;
        r7.K(r7Var, mMActivity, strX, 15, (vr2Var == null || (jb2Var = (jb2) vr2Var.getCustom(19)) == null) ? 0L : jb2Var.getInteger(4), f0.a(vr2Var != null ? (jb2) vr2Var.getCustom(19) : null, appCompatActivity), w(), null, 9, "", A(), Boolean.valueOf(z()), null, 2048, null);
    }

    @Override // z12.g
    public void r() {
        jb2 jb2Var;
        r7 r7Var = r7.f97042a;
        AppCompatActivity appCompatActivity = this.f441035d;
        o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) appCompatActivity;
        String strX = x();
        vr2 vr2Var = this.f258451f;
        r7.L(r7Var, mMActivity, strX, 15, (vr2Var == null || (jb2Var = (jb2) vr2Var.getCustom(19)) == null) ? 0L : jb2Var.getInteger(4), f0.a(vr2Var != null ? (jb2) vr2Var.getCustom(19) : null, appCompatActivity), w(), null, 9, "", A(), Boolean.valueOf(z()), null, 2048, null);
    }

    public final String w() {
        jb2 jb2Var;
        String str;
        vr2 vr2Var = this.f258451f;
        if (vr2Var == null || (jb2Var = (jb2) vr2Var.getCustom(19)) == null) {
            return "";
        }
        String strG = w2.g(2, jb2Var.getInteger(4));
        int integer = jb2Var.getInteger(5);
        Pattern pattern = v.f3296a;
        String strI = w2.i(integer);
        long integer2 = jb2Var.getInteger(4);
        AppCompatActivity appCompatActivity = this.f441035d;
        if (integer2 > 0) {
            str = "" + appCompatActivity.getResources().getString(R.string.eqm, strG);
        } else {
            str = "";
        }
        if (jb2Var.getInteger(4) > 0 && jb2Var.getInteger(5) > 0) {
            str = str + " \u00b7 ";
        }
        if (jb2Var.getInteger(5) > 0) {
            str = str + appCompatActivity.getResources().getString(R.string.eq5, strI);
        }
        return str == null ? "" : str;
    }

    public final String x() {
        vr2 vr2Var = this.f258451f;
        return f0.c(vr2Var != null ? (jb2) vr2Var.getCustom(19) : null, this.f441035d, null);
    }

    public final void y(View view, String str) {
        o0.e(view, str, 0, 0, false, false, null, new h(this.f441035d.getIntent().getLongExtra("key_ref_feed_id", 0L)), 62, null);
    }

    public final boolean z() {
        vr2 vr2Var = this.f258451f;
        jb2 jb2Var = vr2Var != null ? (jb2) vr2Var.getCustom(19) : null;
        return jb2Var != null && jb2Var.getInteger(14) == 1;
    }
}
