package com.tencent.mm.plugin.finder.search;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.events.FeedContactChangeEvent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import dl.da;
import java.util.Iterator;
import wq4.wl2;

/* loaded from: classes2.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FeedContactChangeEvent f118529d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderMixSearchPresenter f118530e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(FeedContactChangeEvent feedContactChangeEvent, FinderMixSearchPresenter finderMixSearchPresenter) {
        super(0);
        this.f118529d = feedContactChangeEvent;
        this.f118530e = finderMixSearchPresenter;
    }

    @Override // di5.a
    public Object invoke() {
        k3 k3Var;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        FeedContactChangeEvent feedContactChangeEvent = this.f118529d;
        if (!x8.K0(feedContactChangeEvent.f51593g.f212585a)) {
            FinderMixSearchPresenter finderMixSearchPresenter = this.f118530e;
            String str = finderMixSearchPresenter.f118126d;
            da daVar = feedContactChangeEvent.f51593g;
            String str2 = daVar.f212585a;
            Iterator it = finderMixSearchPresenter.f118132m.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                String str3 = daVar.f212585a;
                FinderContact finderContact = (FinderContact) ((wl2) next).getCustom(0);
                if (kotlin.jvm.internal.o.b(str3, finderContact != null ? finderContact.getUsername() : null) && (k3Var = finderMixSearchPresenter.f118141v) != null && (recyclerView = ((s3) k3Var).f118417r) != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.notifyItemChanged(i17);
                }
                i16 = i17;
            }
        }
        return oh5.f0.f319900a;
    }
}
