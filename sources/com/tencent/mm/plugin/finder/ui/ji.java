package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class ji implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121732d;

    public ji(FinderShareFeedRelUI finderShareFeedRelUI) {
        this.f121732d = finderShareFeedRelUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI$initOnCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderShareFeedRelUI finderShareFeedRelUI = this.f121732d;
        FinderShareFeedRelUI.l7(finderShareFeedRelUI, 2);
        Intent intent = new Intent();
        intent.putExtra("key_user_prepare_scene", 20);
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("TLPersonalCenter");
        intent.putExtra("RED_DOT_EXIST_ON_ENTER", (raVarI0 != null ? raVarI0.P0("TLPersonalCenter") : null) != null);
        intent.putExtra("key_ref_feed_id", finderShareFeedRelUI.U);
        AppCompatActivity context = finderShareFeedRelUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        intent.putExtra("key_ref_comment_scene", ((jz) d05.z.f207384a.a(context).a(jz.class)).f126830m);
        fz fzVar = jz.f126821y1;
        AppCompatActivity context2 = finderShareFeedRelUI.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        fz.e(fzVar, context2, intent, 0L, null, 0, 0, false, 0, 252, null);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        AppCompatActivity context3 = finderShareFeedRelUI.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        j0Var.Ce(context3, intent);
        finderShareFeedRelUI.overridePendingTransition(com.tencent.mm.ui.nc.f196245a, com.tencent.mm.ui.nc.f196246b);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI$initOnCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
