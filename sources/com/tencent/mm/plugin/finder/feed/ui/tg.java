package com.tencent.mm.plugin.finder.feed.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class tg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPostPreviewUI f104757d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg(FinderPostPreviewUI finderPostPreviewUI) {
        super(0);
        this.f104757d = finderPostPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f104757d.findViewById(R.id.l4f);
    }
}
