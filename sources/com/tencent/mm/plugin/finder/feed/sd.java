package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class sd implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ze f103141a;

    public sd(ze zeVar) {
        this.f103141a = zeVar;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        ze zeVar = this.f103141a;
        tw4.u7.i(zeVar.getActivity(), zeVar.getActivity().getResources().getString(R.string.e1i), R.raw.icons_filled_done);
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        ze zeVar = this.f103141a;
        tw4.u7.i(zeVar.getActivity(), zeVar.getActivity().getResources().getString(R.string.e1h), R.raw.icons_filled_close);
    }
}
