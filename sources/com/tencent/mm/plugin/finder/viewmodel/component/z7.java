package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.ui.component.UIComponent;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class z7 extends UIComponent {

    /* renamed from: d */
    public FinderLikeDrawer f128464d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final boolean B3() {
        FinderLikeDrawer finderLikeDrawer = this.f128464d;
        if (!(finderLikeDrawer != null && finderLikeDrawer.q())) {
            return false;
        }
        FinderLikeDrawer finderLikeDrawer2 = this.f128464d;
        if (finderLikeDrawer2 == null) {
            return true;
        }
        finderLikeDrawer2.u();
        return true;
    }

    public final void C3() {
        com.tencent.mm.plugin.finder.view.pb pbVar = FinderLikeDrawer.D;
        Activity context = getContext();
        Window window = getActivity().getWindow();
        kotlin.jvm.internal.o.f(window, "getWindow(...)");
        FinderLikeDrawer finderLikeDrawerA = pbVar.a(context, window, 3, false);
        this.f128464d = finderLikeDrawerA;
        finderLikeDrawerA.setKeyboardHeightProvider(null);
    }

    public final void D3(FinderItem finderItem, LinkedList recommendList) {
        kotlin.jvm.internal.o.g(recommendList, "recommendList");
        if (this.f128464d == null && ((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.V().p()).booleanValue()) {
            C3();
        }
        FinderLikeDrawer finderLikeDrawer = this.f128464d;
        if (finderLikeDrawer != null) {
            finderLikeDrawer.v(null, finderItem, null, 0, "", recommendList);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        return B3();
    }
}
