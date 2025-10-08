package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ci extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di f125985d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci(di diVar) {
        super(0);
        this.f125985d = diVar;
    }

    @Override // di5.a
    public Object invoke() {
        di diVar = this.f125985d;
        AppCompatActivity activity = diVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        yq yqVar = (yq) d05.z.f207384a.a(activity).e(yq.class);
        if (yqVar != null) {
            com.tencent.mm.plugin.finder.feed.zk zkVar = yqVar.f128411d;
            zkVar.h("resetToPortrait");
            if (yqVar.B3() && zkVar.f105449u >= 0) {
                WxRecyclerView wxRecyclerView = zkVar.g().f100711d;
                int i16 = zkVar.f105449u + 1;
                WxRecyclerAdapter wxRecyclerAdapter = zkVar.g().f100712e;
                if (wxRecyclerAdapter == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                int iX = i16 + wxRecyclerAdapter.X();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iX));
                Collections.reverse(arrayList);
                ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLongVideoShareContract", "scrollToSelectPos", "()V", "Undefined", "scrollToPosition", "(I)V");
                wxRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/finder/feed/FinderLongVideoShareContract", "scrollToSelectPos", "()V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
        if (eo.h.c(30)) {
            diVar.getActivity().getWindow().setDecorFitsSystemWindows(true);
        }
        diVar.getActivity().getWindow().getDecorView().setOnApplyWindowInsetsListener(null);
        diVar.getActivity().getWindow().getDecorView().requestApplyInsets();
        return oh5.f0.f319900a;
    }
}
