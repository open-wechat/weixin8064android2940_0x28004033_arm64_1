package com.tencent.mm.wepicker.view;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import ja5.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/wepicker/view/SmoothCalendarLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SmoothCalendarLayoutManager extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public final float f200968v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmoothCalendarLayoutManager(Context context) {
        super(context);
        o.g(context, "context");
        this.f200968v = 100.0f;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 state, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(state, "state");
        b bVar = new b(this, recyclerView.getContext());
        bVar.f7684a = i16;
        startSmoothScroll(bVar);
    }
}
