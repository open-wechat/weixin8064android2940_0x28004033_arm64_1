package gf2;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import b32.h;
import b32.s1;
import com.tencent.mm.plugin.finder.assist.s6;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import oq4.l;
import z12.g;

/* loaded from: classes2.dex */
public class e extends g {

    /* renamed from: f, reason: collision with root package name */
    public final String f237977f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity, String finderAuthorUsername) {
        super(activity);
        o.g(activity, "activity");
        o.g(finderAuthorUsername, "finderAuthorUsername");
        this.f237977f = finderAuthorUsername;
    }

    @Override // z12.g
    public void b(i1 bottomSheet) {
        o.g(bottomSheet, "bottomSheet");
        super.b(bottomSheet);
        bottomSheet.f198461i = new b(this, bottomSheet);
        bottomSheet.f198469q = new c(this);
    }

    @Override // z12.g
    public void f() {
        AppCompatActivity context = this.f441035d;
        o.g(context, "context");
        String username = this.f237977f;
        o.g(username, "username");
        String str = String.format("https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=%d&user_ID=%s", Arrays.copyOf(new Object[]{87, username}, 2));
        o.f(str, "format(...)");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // z12.g
    public boolean l() {
        return o.b(this.f237977f, np2.c.e(this.f441035d));
    }

    @Override // z12.g
    public void p() {
        s1 s1VarB = h.f11556a.b(this.f237977f);
        if (s1VarB == null) {
            return;
        }
        AppCompatActivity appCompatActivity = this.f441035d;
        MMActivity mMActivity = appCompatActivity instanceof MMActivity ? (MMActivity) appCompatActivity : null;
        if (mMActivity == null || xp2.d.f425846a.a(oa.a.SHARE)) {
            return;
        }
        kotlinx.coroutines.l.d(h2.f293122d, null, null, new s6(s1VarB, mMActivity, null), 3, null);
    }

    @Override // z12.g
    public void s() {
        if (this.f441036e == null) {
            i1 i1Var = new i1((Context) this.f441035d, 1, true);
            b(i1Var);
            c(i1Var);
            i1Var.f198453d = new d(this);
            this.f441036e = i1Var;
        }
        i1 i1Var2 = this.f441036e;
        if (i1Var2 != null) {
            i1Var2.u();
        }
    }

    public boolean w() {
        return false;
    }

    public boolean x() {
        return false;
    }

    public void y() {
    }

    public void z() {
    }
}
