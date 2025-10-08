package i52;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import b32.s1;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderProfileCardFragment;
import com.tencent.mm.plugin.finder.ui.FinderExposeUI;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class k0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f267081d;

    /* renamed from: e */
    public final /* synthetic */ FinderProfileCardFragment f267082e;

    public k0(Context context, FinderProfileCardFragment finderProfileCardFragment) {
        this.f267081d = context;
        this.f267082e = finderProfileCardFragment;
    }

    public static final void a(Intent intent, FinderProfileCardFragment finderProfileCardFragment, Context context) throws JSONException {
        intent.putExtra("finder_username", finderProfileCardFragment.f104298p);
        intent.putExtra("KEY_FINDER_SELF_FLAG", true);
        intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
        intent.putExtra("key_enter_profile_type", 1);
        intent.putExtra("KEY_CAN_USE_SELF_CLUB_USERNAME", true);
        fz.e(jz.f126821y1, context, intent, 0L, null, 0, 0, false, 0, 252, null);
        ((w6) bv4.n0.c(w6.class)).ke().R0("ProfileEntrance", new int[]{32});
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$onNormalOrAbnormal$finderAccountAreaClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        b32.g gVar = b32.h.f11556a;
        Context context = this.f267081d;
        s1 s1VarB = gVar.b(np2.c.e(context));
        if (s1VarB != null && s1VarB.P0()) {
            intent.setClass(context, FinderExposeUI.class);
            Context context2 = this.f267081d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$onNormalOrAbnormal$finderAccountAreaClickListener$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$onNormalOrAbnormal$finderAccountAreaClickListener$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            k12.b bVar = k12.b.f285577e;
            FinderProfileCardFragment finderProfileCardFragment = this.f267082e;
            q12.i iVarO2 = bVar.O2(finderProfileCardFragment.f104298p);
            oh5.f0 f0Var = null;
            if (iVarO2 != null) {
                if (iVarO2.f332223a == 1) {
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Wc(context, finderProfileCardFragment.f104298p);
                    finderProfileCardFragment.f104297o = null;
                } else {
                    a(intent, finderProfileCardFragment, context);
                }
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                a(intent, finderProfileCardFragment, context);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$onNormalOrAbnormal$finderAccountAreaClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
