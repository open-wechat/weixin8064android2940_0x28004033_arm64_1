package com.tencent.mm.plugin.finder.live.plugin;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.live.gift.widget.FinderRandomAnimTextView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class am extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ dm f105999d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am(dm dmVar) {
        super(0);
        this.f105999d = dmVar;
    }

    @Override // di5.a
    public Object invoke() {
        dm dmVar = this.f105999d;
        dmVar.f106422x.cancel();
        em emVar = dmVar.f106412n;
        FinderLiveGiftTextView finderLiveGiftTextView = emVar.f106545g;
        if (finderLiveGiftTextView != null) {
            finderLiveGiftTextView.setTag(0);
        }
        MMPAGView mMPAGView = emVar.f106544f;
        if (mMPAGView != null) {
            mMPAGView.n();
        }
        FinderRandomAnimTextView finderRandomAnimTextView = emVar.f106546h;
        if (finderRandomAnimTextView != null) {
            RecyclerView.LayoutManager layoutManager = finderRandomAnimTextView.getLayoutManager();
            if (layoutManager != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(layoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/FinderRandomAnimTextView", "reset", "()V", "Undefined", "scrollToPosition", "(I)V");
                layoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(layoutManager, "com/tencent/mm/plugin/finder/live/gift/widget/FinderRandomAnimTextView", "reset", "()V", "Undefined", "scrollToPosition", "(I)V");
            }
            finderRandomAnimTextView.U1.clear();
            finderRandomAnimTextView.V1.notifyDataSetChanged();
        }
        return oh5.f0.f319900a;
    }
}
