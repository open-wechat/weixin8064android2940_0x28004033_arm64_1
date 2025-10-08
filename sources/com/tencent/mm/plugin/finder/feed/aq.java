package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.storage.y30;
import com.tencent.mm.plugin.finder.storage.z30;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import wq4.al2;
import wq4.o41;

/* loaded from: classes2.dex */
public final class aq extends j1 {

    /* renamed from: v */
    public final o41 f100427v;

    /* renamed from: w */
    public final String f100428w;

    /* renamed from: x */
    public final String f100429x;

    /* renamed from: y */
    public final jd0 f100430y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq(MMActivity context, int i16, int i17, o41 req, String title) {
        super(context, i16, i17, false, 0, false, 56, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(title, "title");
        this.f100427v = req;
        this.f100428w = title;
        this.f100429x = "Finder.FinderRelatedFeedUIContract.FavFeedViewCallback";
        this.f100430y = new z30(context);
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
            com.tencent.mm.sdk.platformtools.m2.j(this.f100429x, "onClick " + iX + " id:" + ((BaseFinderFeed) j5Var).getFeedObject().getId() + ", pos:" + iX, null);
            Intent intent = new Intent();
            BaseFeedLoader.saveCache$default(u().f103191e, intent, iX, null, 4, null);
            intent.putExtra("KEY_TITLE", this.f100428w);
            intent.putExtra("KEY_REQUEST_PB", this.f100427v.toByteArray());
            MMActivity activity = this.f101159d;
            intent.putExtra("KEY_MORE_ACTION_TYPE", activity.getIntent().getIntExtra("KEY_MORE_ACTION_TYPE", 0));
            com.tencent.mm.plugin.finder.viewmodel.component.fz fzVar = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1;
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            com.tencent.mm.plugin.finder.viewmodel.component.fz.e(fzVar, context, intent, 0L, null, 0, 0, false, 0, 252, null);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Kg(activity, intent, 501);
            kotlin.jvm.internal.o.g(activity, "activity");
            al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3.vb((fk2.f3) mVarC, al2VarJ3, j5Var.getItemId(), this.f101166n.getRecyclerView(), 0, null, 0L, null, 120, null);
            fk2.i0.f230361a.b(al2VarJ3, j5Var, 18);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public boolean M() {
        return false;
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public jd0 l() {
        return this.f100430y;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return "";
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
        ((z30) this.f100430y).getClass();
        return new y30();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return this.f100430y.d(context);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return "";
    }
}
