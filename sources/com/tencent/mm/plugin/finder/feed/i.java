package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.ui.FinderAllPostFeedTimeLineUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class i extends j1 {

    /* renamed from: v */
    public final int f101094v;

    /* renamed from: w */
    public final com.tencent.mm.protobuf.g f101095w;

    /* renamed from: x */
    public final String f101096x;

    /* renamed from: y */
    public final jd0 f101097y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MMActivity context, int i16, int i17, int i18, com.tencent.mm.protobuf.g gVar) {
        super(context, i16, i17, false, 0, false, 56, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f101094v = i18;
        this.f101095w = gVar;
        this.f101096x = "AllPostFeedViewCallback";
        this.f101097y = new com.tencent.mm.plugin.finder.storage.o();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void D(androidx.recyclerview.widget.c2 adapter, View view, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX < 0 || iX >= u().f103191e.getSize()) {
            return;
        }
        sf2.j5 j5Var = (sf2.j5) u().f103191e.getDataListJustForAdapter().get(iX);
        if (j5Var instanceof BaseFinderFeed) {
            StringBuilder sb6 = new StringBuilder("onClick ");
            sb6.append(iX);
            sb6.append(" id:");
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
            sb6.append(baseFinderFeed.getFeedObject().getId());
            sb6.append(", pos:");
            sb6.append(iX);
            com.tencent.mm.sdk.platformtools.m2.j(this.f101096x, sb6.toString(), null);
            Intent intent = new Intent();
            intent.putExtra("KEY_POST_TIPS_SCENE", this.f101094v);
            com.tencent.mm.protobuf.g gVar = this.f101095w;
            intent.putExtra("KEY_POST_TIPS_BY_PASS", gVar != null ? gVar.g() : null);
            BaseFeedLoader.saveCache$default(u().f103191e, intent, iX, null, 4, null);
            com.tencent.mm.plugin.finder.viewmodel.component.fz fzVar = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1;
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            com.tencent.mm.plugin.finder.viewmodel.component.fz.e(fzVar, context, intent, 0L, null, 0, 0, false, 0, 252, null);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context2 = view.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            j0Var.getClass();
            Intent intent2 = context2 instanceof Activity ? null : intent;
            if (intent2 != null) {
                intent2.addFlags(268435456);
            }
            intent.setClass(context2, FinderAllPostFeedTimeLineUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderAllPostFeedTimeLineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderAllPostFeedTimeLineUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            Context context3 = view.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF = fzVar.f(context3);
            if (jzVarF != null) {
                al2 al2VarJ3 = jzVarF.J3();
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                fk2.f3.vb((fk2.f3) mVarC, al2VarJ3, baseFinderFeed.getFeedObject().getId(), this.f101166n.getRecyclerView(), 0, null, iX, null, 88, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public jd0 l() {
        return this.f101097y;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        return this.f101159d.findViewById(R.id.dg3);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View r() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public androidx.recyclerview.widget.m2 s() {
        ((xc0) this.f101097y).getClass();
        return new wc0();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return this.f101097y.d(context);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }
}
