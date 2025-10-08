package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.List;
import wq4.q04;

/* loaded from: classes2.dex */
public final class sr extends ri {

    /* renamed from: q, reason: collision with root package name */
    public final BaseFinderFeedLoader f98851q;

    /* renamed from: r, reason: collision with root package name */
    public final String f98852r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f98853s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr(BaseFinderFeedLoader baseFinderFeedLoader, String username, boolean z16) {
        super(R.layout.f44920ak4, null, 0, null, null, 30, null);
        kotlin.jvm.internal.o.g(username, "username");
        this.f98851q = baseFinderFeedLoader;
        this.f98852r = username;
        this.f98853s = z16;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String nickName;
        String description;
        BaseFinderFeed item = (BaseFinderFeed) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        q04 q04Var = (q04) ph5.n0.V(item.getFeedObject().getMediaList());
        ImageView imageView = (ImageView) holder.n(R.id.f41077eh2);
        int integer = q04Var.getInteger(2);
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (integer == 4) {
            oe2.l1 l1Var = new oe2.l1(q04Var, f40.f119622f, null, null, 12, null);
            fj0.d dVarE = p1Var.e();
            kotlin.jvm.internal.o.d(imageView);
            dVarE.c(l1Var, imageView, p1Var.h(oe2.o1.C));
        } else {
            fj0.d dVarE2 = p1Var.e();
            oe2.l1 l1Var2 = new oe2.l1(q04Var, f40.f119622f, null, null, 12, null);
            kotlin.jvm.internal.o.d(imageView);
            dVarE2.c(l1Var2, imageView, p1Var.h(oe2.o1.C));
        }
        ((ImageView) holder.n(R.id.h86)).setVisibility(8);
        View viewN = holder.n(R.id.f41076eh1);
        if (viewN != null) {
            FinderItem feedObject = item.getFeedObject();
            String str = "";
            if (feedObject == null || (nickName = feedObject.getNickName()) == null) {
                nickName = "";
            }
            viewN.setTag(R.id.e79, nickName);
            FinderItem feedObject2 = item.getFeedObject();
            if (feedObject2 != null && (description = feedObject2.getDescription()) != null) {
                str = description;
            }
            viewN.setTag(R.id.e5o, str);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.itemView.setOnClickListener(new rr(holder, this, recyclerView));
    }
}
