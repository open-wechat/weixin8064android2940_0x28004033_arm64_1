package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class bn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f123891d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout) {
        super(0);
        this.f123891d = horizontalVideoPreviewLayout;
    }

    @Override // di5.a
    public Object invoke() {
        View seekTimeLayout = this.f123891d.getSeekTimeLayout();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(seekTimeLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout$attachSeekBar$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        seekTimeLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(seekTimeLayout, "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout$attachSeekBar$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return oh5.f0.f319900a;
    }
}
