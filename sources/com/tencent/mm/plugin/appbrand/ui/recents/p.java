package com.tencent.mm.plugin.appbrand.ui.recents;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class p extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84907v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppBrandLauncherRecentsList appBrandLauncherRecentsList, Context context, int i16, boolean z16) {
        super(context, i16, z16);
        this.f84907v = appBrandLauncherRecentsList;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84907v;
        try {
            super.onLayoutChildren(w2Var, e3Var);
        } catch (IllegalArgumentException | IndexOutOfBoundsException e16) {
            m2.s("MicroMsg.AppBrandLauncherRecentsList", "onLayoutChildren exception(%s) retry notifyDataSetChanged", e16);
            try {
                appBrandLauncherRecentsList.f84787y.notifyDataSetChanged();
            } catch (IllegalStateException e17) {
                m2.s("MicroMsg.AppBrandLauncherRecentsList", "onLayoutChildren retry notifyDataSetChanged e=%s", e17);
                String message = e17.getMessage();
                boolean z16 = x8.f182599a;
                if (message == null) {
                    message = "";
                }
                if (message.contains("computing a layout or scrolling")) {
                    o oVar = new o(this);
                    r0 r0Var = appBrandLauncherRecentsList.B;
                    r0Var.sendMessage(r0Var.obtainMessage(2, oVar));
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        try {
            return super.scrollVerticallyBy(i16, w2Var, e3Var);
        } catch (IndexOutOfBoundsException e16) {
            m2.n("MicroMsg.AppBrandLauncherRecentsList", e16, "scrollVerticallyBy(%d, %s)", Integer.valueOf(i16), e3Var);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84907v;
        b2 b2Var = new b2(appBrandLauncherRecentsList.getActivity(), appBrandLauncherRecentsList.f84785x);
        b2Var.f7684a = i16;
        startSmoothScroll(b2Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return false;
    }
}
