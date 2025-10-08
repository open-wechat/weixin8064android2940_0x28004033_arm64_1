package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.FinderExposeUI;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class a40 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f125693d;

    public a40(t40 t40Var) {
        this.f125693d = t40Var;
    }

    public static final void a(Intent intent, t40 t40Var) throws JSONException {
        intent.putExtra("finder_username", t40Var.f127839d);
        intent.putExtra("KEY_FINDER_SELF_FLAG", true);
        intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
        intent.putExtra("key_enter_profile_type", 1);
        intent.putExtra("KEY_CAN_USE_SELF_CLUB_USERNAME", true);
        fz.e(jz.f126821y1, t40Var.getActivity(), intent, 0L, null, 0, 0, false, 0, 252, null);
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().R0("ProfileEntrance", new int[]{32});
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(t40Var.getActivity(), intent);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$normalOrAbNomalUi$finderAccountAreaClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        b32.g gVar = b32.h.f11556a;
        t40 t40Var = this.f125693d;
        b32.s1 s1VarB = gVar.b(np2.c.e(t40Var.getContext()));
        kotlin.jvm.internal.o.d(s1VarB);
        if (s1VarB.P0()) {
            intent.setClass(t40Var.getActivity(), FinderExposeUI.class);
            AppCompatActivity activity = t40Var.getActivity();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$normalOrAbNomalUi$finderAccountAreaClickListener$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$normalOrAbNomalUi$finderAccountAreaClickListener$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            q12.i iVarO2 = k12.b.f285577e.O2(t40Var.f127839d);
            oh5.f0 f0Var = null;
            if (iVarO2 != null) {
                if (iVarO2.f332223a == 1) {
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Wc(t40Var.getActivity(), t40Var.f127839d);
                    t40Var.f127840e = null;
                } else {
                    a(intent, t40Var);
                }
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                a(intent, t40Var);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$normalOrAbNomalUi$finderAccountAreaClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
