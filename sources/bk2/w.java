package bk2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f16803d;

    public w(b0 b0Var) {
        this.f16803d = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/plugin/ReplayMiniViewPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b0 b0Var = this.f16803d;
        b0Var.getClass();
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(b0Var.R0().getContext())) {
            b0Var.s1();
        } else {
            m2.j(b0Var.f16669p, "miniWindow, permission denied", null);
            ((dk2.j) b0Var.P0(dk2.j.class)).M3(true);
            h70.i iVar = (h70.i) bv4.n0.c(h70.i.class);
            ViewGroup viewGroup = b0Var.f3734d;
            Context context = viewGroup.getContext();
            String string = viewGroup.getContext().getResources().getString(R.string.eat);
            y yVar = (y) ((oh5.n) b0Var.f16670q).getValue();
            String strA = po4.a.a();
            ((g70.f) iVar).getClass();
            RequestFloatWindowPermissionDialog.I6(context, 21, string, yVar, false, true, strA);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayMiniViewPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
