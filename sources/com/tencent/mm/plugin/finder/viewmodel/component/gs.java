package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class gs extends UIComponent {

    /* renamed from: d */
    public int f126481d;

    /* renamed from: e */
    public FinderRecyclerView f126482e;

    /* renamed from: f */
    public boolean f126483f;

    /* renamed from: g */
    public float f126484g;

    /* renamed from: h */
    public final di5.l f126485h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126485h = new fs(this);
    }

    public final void B3(boolean z16) {
        this.f126483f = z16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsScrollUIC", "set interceptEvent " + z16, null);
    }

    public final void clear() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsScrollUIC", "clear", null);
        B3(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126485h = new fs(this);
    }
}
