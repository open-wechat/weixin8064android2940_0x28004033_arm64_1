package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;

/* loaded from: classes2.dex */
public final class cd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMediaLayout f123933d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd(FinderMediaLayout finderMediaLayout) {
        super(0);
        this.f123933d = finderMediaLayout;
    }

    @Override // di5.a
    public Object invoke() {
        FinderMediaLayout finderMediaLayout = this.f123933d;
        finderMediaLayout.getMediaType();
        fq fqVar = fq.f124215d;
        Context context = finderMediaLayout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new FinderImageBanner(context);
    }
}
