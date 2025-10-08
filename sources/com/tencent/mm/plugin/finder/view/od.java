package com.tencent.mm.plugin.finder.view;

import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class od extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMentionTitleView f124733d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od(FinderMentionTitleView finderMentionTitleView) {
        super(0);
        this.f124733d = finderMentionTitleView;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f124733d.findViewById(R.id.e_c);
    }
}
