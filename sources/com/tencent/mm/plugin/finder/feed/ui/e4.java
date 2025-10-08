package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class e4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f104199d;

    /* renamed from: e */
    public final /* synthetic */ FinderGallerySearchUI f104200e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.f0 f104201f;

    /* renamed from: g */
    public final /* synthetic */ boolean f104202g;

    public e4(int i16, FinderGallerySearchUI finderGallerySearchUI, kotlin.jvm.internal.f0 f0Var, boolean z16) {
        this.f104199d = i16;
        this.f104200e = finderGallerySearchUI;
        this.f104201f = f0Var;
        this.f104202g = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.f0 f0Var = this.f104201f;
        FinderGallerySearchUI finderGallerySearchUI = this.f104200e;
        int i16 = this.f104199d;
        if (i16 != 0) {
            s65.q3 q3Var = new s65.q3(1);
            q3Var.f352593f = finderGallerySearchUI.f103446v != 0;
            int i17 = f0Var.f292775d;
            q3Var.f352594g = i17 - i16 <= 0;
            q3Var.f352595h = i17 - i16;
            RefreshLoadMoreLayout refreshLoadMoreLayout = finderGallerySearchUI.B;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout.onPreFinishLoadMoreSmooth(q3Var);
        } else {
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = finderGallerySearchUI.B;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout2.N(f0Var.f292775d);
        }
        if (this.f104202g) {
            return;
        }
        RecyclerView recyclerView = finderGallerySearchUI.C;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI$onCgiBack$2", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI$onCgiBack$2", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
    }
}
