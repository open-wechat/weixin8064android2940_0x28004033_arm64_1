package o62;

import android.content.Context;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.g4;
import tw4.n4;

/* loaded from: classes3.dex */
public final class m implements n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yd2.c f316837a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f316838b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f316839c;

    public m(yd2.c cVar, Context context, String str) {
        this.f316837a = cVar;
        this.f316838b = context;
        this.f316839c = str;
    }

    @Override // tw4.n4
    public final void a(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        MenuItem menuItemFindItem = g4Var.findItem(165);
        yd2.c cVar = this.f316837a;
        Context context = this.f316838b;
        if (menuItemFindItem != null) {
            m2.e(this.f316839c, "msg " + cVar.h() + " seq:" + cVar.e(), null);
        } else if (cVar.f434886g) {
            g4Var.i(166, context.getString(R.string.f47183ci5), context.getResources().getColor(R.color.f35880oc), R.raw.icons_filled_call_good, context.getResources().getColor(R.color.f35880oc));
        } else {
            g4Var.i(165, context.getString(R.string.ci6), context.getResources().getColor(R.color.a18), R.raw.icons_filled_call_good, context.getResources().getColor(R.color.a18));
        }
        u uVar = u.f316865a;
        if (u.a(uVar, context, cVar) && g4Var.findItem(154) == null) {
            g4Var.i(154, context.getString(R.string.f47373d61), context.getResources().getColor(R.color.a18), R.raw.icons_filled_reply, context.getResources().getColor(R.color.a18));
        }
        if (g4Var.findItem(155) == null) {
            g4Var.i(155, context.getString(R.string.f47578dx2), context.getResources().getColor(R.color.a18), R.raw.icons_filled_copy, context.getResources().getColor(R.color.a18));
        }
        if (u.a(uVar, context, cVar)) {
            e eVar = e.f316820a;
            if (e.f316822c.contains(Integer.valueOf(cVar.h())) && g4Var.findItem(156) == null) {
                g4Var.i(156, context.getString(R.string.f47587dy4), context.getResources().getColor(R.color.a18), R.raw.icons_filled_report_problem, context.getResources().getColor(R.color.a18));
            }
        }
    }
}
