package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class un extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f125144d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout) {
        super(0);
        this.f125144d = horizontalVideoPreviewLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return View.inflate(this.f125144d.getContext(), R.layout.akd, null);
    }
}
