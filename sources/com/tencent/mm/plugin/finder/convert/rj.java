package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.List;
import wq4.q04;

/* loaded from: classes2.dex */
public final class rj extends qj {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj(com.tencent.mm.plugin.finder.view.m9 controller) {
        super(controller, R.layout.aja);
        kotlin.jvm.internal.o.g(controller, "controller");
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        BaseFinderFeed item = (BaseFinderFeed) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.n(holder, item, i16, i17, z16, list);
        ((TextView) holder.n(R.id.kbq)).setText(item.getFeedObject().getNickNameSpan());
        b32.s1 contact = item.getContact();
        String avatarUrl = contact != null ? contact.getAvatarUrl() : null;
        if (avatarUrl == null || avatarUrl.length() == 0) {
            FinderContact contact2 = item.getFeedObject().getFeedObject().getContact();
            avatarUrl = contact2 != null ? contact2.getHeadUrl() : null;
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        oe2.w wVar = new oe2.w(avatarUrl, null, 2, null);
        View viewN = holder.n(R.id.a_4);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        dVarA.c(wVar, (ImageView) viewN, p1Var.h(oe2.o1.f319029h));
        fj0.d dVarE = p1Var.e();
        q04 first = item.getFeedObject().getMediaList().getFirst();
        kotlin.jvm.internal.o.f(first, "getFirst(...)");
        gj0.c cVarA = dVarE.a(new oe2.l1(first, f40.f119622f, null, null, 12, null));
        cVarA.h(p1Var.h(oe2.o1.f319026e));
        View viewN2 = holder.n(R.id.f43475o70);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        cVarA.c((ImageView) viewN2);
    }

    @Override // com.tencent.mm.plugin.finder.convert.qj, c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        holder.itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, (int) (is4.a.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 164.0f) * 2.0f)));
    }
}
