package pj2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import c75.x;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.profile.view.FinderFollowMoreView;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import kotlin.jvm.internal.o;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class c implements x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFollowMoreView f327790d;

    public c(FinderFollowMoreView finderFollowMoreView) {
        this.f327790d = finderFollowMoreView;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        s0 holder = (s0) h3Var;
        o.g(adapter, "adapter");
        o.g(view, "view");
        o.g(holder, "holder");
        Intent intent = new Intent();
        intent.putExtra("key_entrance_type", 26);
        fz fzVar = jz.f126821y1;
        Context context = this.f327790d.getContext();
        o.f(context, "getContext(...)");
        fzVar.c(context, intent);
        Object obj = holder.f20435i;
        o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.viewmodel.component.FinderAccountRecommendListItem");
        intent.putExtra("finder_username", ((com.tencent.mm.plugin.finder.viewmodel.component.x) obj).f128233d.getUsername());
        intent.putExtra("KEY_FROM_TIMELINE", false);
        j0 j0Var = (j0) n0.c(j0.class);
        Context context2 = holder.f20431e;
        o.f(context2, "getContext(...)");
        j0Var.pe(context2, intent);
    }
}
