package hf2;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.f3;
import fk2.k2;
import pp2.f5;
import rg0.j1;
import tw4.t4;
import wq4.qy4;

/* loaded from: classes2.dex */
public final class s implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f261205d;

    public s(x xVar) {
        this.f261205d = xVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Intent intent = new Intent();
        int itemId = menuItem.getItemId();
        x xVar = this.f261205d;
        if (itemId == 1) {
            intent.putExtra("key_finder_post_router", 2);
            bv4.m mVarC = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            f3 f3Var = (f3) mVarC;
            Activity context = xVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            f3.Ma(f3Var, 1, "post_acionsheet_camera", "", jzVar != null ? jzVar.J3() : null, null, 16, null);
        } else if (itemId == 2) {
            intent.putExtra("key_finder_post_router", 3);
            intent.putExtra("key_maas_entrance", 2);
            bv4.m mVarC2 = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            f3 f3Var2 = (f3) mVarC2;
            Activity context2 = xVar.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
            f3.Ma(f3Var2, 1, "post_actionsheet_album", "", jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
        } else if (itemId == 4) {
            intent.putExtra("key_finder_post_router", 16);
        } else if (xVar.F.containsKey(Integer.valueOf(menuItem.getItemId()))) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            b32.e1.f11547a.a(xVar.getActivity(), (qy4) xVar.F.get(Integer.valueOf(menuItem.getItemId())));
        }
        intent.putExtra("key_finder_post_from", 24);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.b().j());
        sb6.append('_');
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        k2 k2Var = k2.f230402a;
        k2Var.S(string, null);
        k2Var.V(k2Var.i(xVar.getContext(), 29, false));
        intent.putExtra("key_finder_post_id", string);
        intent.putExtra("KEY_FINDER_MEMBER_VIDEO", true);
        intent.putExtra("KEY_FINDER_ACTION_BAR_TITLE", xVar.getContext().getResources().getString(R.string.ena));
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ae(xVar.getContext(), intent);
    }
}
