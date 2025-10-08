package e22;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import oq4.l;
import tw4.t4;
import wq4.sw0;

/* loaded from: classes2.dex */
public final class d implements t4 {

    /* renamed from: d */
    public final /* synthetic */ i f218020d;

    public d(i iVar) {
        this.f218020d = iVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        i iVar = this.f218020d;
        if (itemId != 20004) {
            if (itemId != 20005) {
                return;
            }
            AppCompatActivity context = iVar.f441035d;
            sw0 sw0Var = iVar.f218026g;
            long j16 = sw0Var != null ? sw0Var.getLong(0) : 0L;
            o.g(context, "context");
            String str = String.format("https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=%d&topic_id=%s", Arrays.copyOf(new Object[]{68, v.t(j16)}, 2));
            o.f(str, "format(...)");
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        if (iVar.f218027h == null) {
            AppCompatActivity appCompatActivity = iVar.f441035d;
            i1 i1Var = new i1((Context) appCompatActivity, 1, true);
            i1Var.q(appCompatActivity.getResources().getString(R.string.cib), 17, appCompatActivity.getResources().getDimensionPixelSize(R.dimen.ja));
            i1Var.f198461i = new f(iVar);
            i1Var.f198469q = new g(iVar);
            i1Var.f198453d = new h(iVar);
            iVar.f218027h = i1Var;
        }
        i1 i1Var2 = iVar.f218027h;
        if (i1Var2 == null || i1Var2.i()) {
            return;
        }
        i1Var2.u();
    }
}
