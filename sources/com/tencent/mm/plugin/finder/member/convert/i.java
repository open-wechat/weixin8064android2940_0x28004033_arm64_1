package com.tencent.mm.plugin.finder.member.convert;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderMultiPhotoLayout;
import com.tencent.mm.ui.MMImageView;
import d05.u;
import java.util.List;
import oe2.l1;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import ph5.c0;
import pp2.f5;
import wq4.q04;

/* loaded from: classes2.dex */
public final class i extends nf2.q {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(com.tencent.mm.plugin.finder.member.question.c cVar, AppCompatActivity appCompatActivity, String authorFinderUsername, boolean z16, int i16) {
        super(cVar, appCompatActivity, authorFinderUsername, z16, i16);
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
    }

    @Override // nf2.q
    public void s(BaseFinderFeed item, s0 holder) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderMultiPhotoLayout finderMultiPhotoLayout = (FinderMultiPhotoLayout) holder.n(R.id.f42264r83);
        int i16 = 0;
        finderMultiPhotoLayout.setVisibility(0);
        finderMultiPhotoLayout.b(item.getFeedObject().getMediaList().size());
        List<View> childList = finderMultiPhotoLayout.getChildList();
        h hVar = new h(this, holder, item);
        for (Object obj : item.getFeedObject().getMediaList()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            q04 q04Var = (q04) obj;
            View view = childList.get(i16);
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.MMImageView");
            MMImageView mMImageView = (MMImageView) view;
            List<View> list = childList;
            ((gj0.b) new m1((ij0.e) ((oh5.n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new l1(q04Var, f40.f119622f, null, null, 12, null))).c(mMImageView);
            boolean z16 = this.f310879h;
            if (!z16) {
                mMImageView.setOnLongClickListener(hVar);
            }
            mMImageView.setOnClickListener(new g(q04Var, item, holder));
            if (!z16) {
                holder.n(R.id.pzw).setOnLongClickListener(hVar);
            }
            i16 = i17;
            childList = list;
        }
    }
}
