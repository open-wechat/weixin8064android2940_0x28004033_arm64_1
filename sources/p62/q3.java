package p62;

import android.view.View;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGameWelfareTaskProgressView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes13.dex */
public final class q3 implements l3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f325075d;

    /* renamed from: e, reason: collision with root package name */
    public final MMActivity f325076e;

    /* renamed from: f, reason: collision with root package name */
    public final tb2.e f325077f;

    /* renamed from: g, reason: collision with root package name */
    public final FinderLiveGameWelfareTaskProgressView f325078g;

    /* renamed from: h, reason: collision with root package name */
    public di5.a f325079h;

    public q3(View root, FinderLiveGameWelfareTaskProgressView finderLiveGameWelfareTaskProgressView, MMActivity activity, k3 k3Var, tb2.e buContext) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f325075d = root;
        this.f325076e = activity;
        this.f325077f = buContext;
        this.f325078g = finderLiveGameWelfareTaskProgressView;
        if (finderLiveGameWelfareTaskProgressView != null) {
            finderLiveGameWelfareTaskProgressView.setOnClickListener(new p3(this));
        }
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f325076e;
    }
}
