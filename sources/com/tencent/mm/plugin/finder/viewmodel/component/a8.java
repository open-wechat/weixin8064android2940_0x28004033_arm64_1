package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class a8 extends UIComponent {

    /* renamed from: d */
    public final com.tencent.mm.plugin.finder.feed.model.m0 f125721d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125721d = new com.tencent.mm.plugin.finder.feed.model.m0(activity);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        this.f125721d = new com.tencent.mm.plugin.finder.feed.model.m0((MMFragmentActivity) activity);
    }
}
