package tf2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.finder.music.FinderFollowTopicHeaderView;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.mj;
import wq4.sr2;

/* loaded from: classes2.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sr2 f364195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFollowTopicHeaderView f364196e;

    public c(sr2 sr2Var, FinderFollowTopicHeaderView finderFollowTopicHeaderView) {
        this.f364195d = sr2Var;
        this.f364196e = finderFollowTopicHeaderView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        oh5.f0 f0Var;
        mj mjVarB;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/music/FinderFollowTopicHeaderView$bindOriginFeed$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sr2 sr2Var = this.f364195d;
        FinderContact finderContact = (FinderContact) sr2Var.getCustom(0);
        fz fzVar = jz.f126821y1;
        FinderFollowTopicHeaderView finderFollowTopicHeaderView = this.f364196e;
        if (finderContact == null || (mjVarB = b32.d.b(finderContact, false)) == null) {
            f0Var = null;
        } else {
            Intent intent = new Intent();
            Context context = finderFollowTopicHeaderView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            fzVar.c(context, intent);
            intent.putExtra("Contact_User", mjVarB.getString(0));
            intent.putExtra("Contact_Scene", 213);
            intent.putExtra("biz_profile_enter_from_finder", true);
            intent.putExtra("force_get_contact", true);
            intent.putExtra("key_use_new_contact_profile", true);
            intent.putExtra("biz_profile_tab_type", 1);
            oq4.l.j(finderFollowTopicHeaderView.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            Intent intent2 = new Intent();
            FinderContact finderContact2 = (FinderContact) sr2Var.getCustom(0);
            intent2.putExtra("finder_username", finderContact2 != null ? finderContact2.getUsername() : null);
            Context context2 = finderFollowTopicHeaderView.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            fz.e(fzVar, context2, intent2, 0L, null, 0, 6, false, 0, 192, null);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context3 = view.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            j0Var.pe(context3, intent2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/music/FinderFollowTopicHeaderView$bindOriginFeed$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
