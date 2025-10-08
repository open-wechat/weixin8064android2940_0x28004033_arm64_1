package com.tencent.mm.plugin.finder.search;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.events.FeedContactChangeEvent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import dl.da;
import java.util.Iterator;
import wq4.wl2;

/* loaded from: classes2.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FeedContactChangeEvent f118400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderContactSearchUI f118401e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(FeedContactChangeEvent feedContactChangeEvent, FinderContactSearchUI finderContactSearchUI) {
        super(0);
        this.f118400d = feedContactChangeEvent;
        this.f118401e = finderContactSearchUI;
    }

    @Override // di5.a
    public Object invoke() {
        FeedContactChangeEvent feedContactChangeEvent = this.f118400d;
        if (!x8.K0(feedContactChangeEvent.f51593g.f212585a)) {
            FinderContactSearchUI finderContactSearchUI = this.f118401e;
            String str = finderContactSearchUI.f118074q;
            da daVar = feedContactChangeEvent.f51593g;
            String str2 = daVar.f212585a;
            Iterator it = finderContactSearchUI.f118080w.iterator();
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
                if (kotlin.jvm.internal.o.b(str3, finderContact != null ? finderContact.getUsername() : null)) {
                    RecyclerView recyclerView = finderContactSearchUI.F;
                    if (recyclerView == null) {
                        kotlin.jvm.internal.o.o("recyclerView");
                        throw null;
                    }
                    androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        adapter.notifyItemChanged(i16);
                    }
                }
                i16 = i17;
            }
        }
        return oh5.f0.f319900a;
    }
}
