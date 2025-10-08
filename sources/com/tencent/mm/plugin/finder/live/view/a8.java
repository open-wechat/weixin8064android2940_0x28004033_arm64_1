package com.tencent.mm.plugin.finder.live.view;

import android.graphics.Bitmap;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class a8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMiniView f109782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f109783e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(FinderLiveMiniView finderLiveMiniView, Bitmap bitmap) {
        super(0);
        this.f109782d = finderLiveMiniView;
        this.f109783e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveMiniView finderLiveMiniView = this.f109782d;
        finderLiveMiniView.f109668i.setImageBitmap(this.f109783e);
        ImageView imageView = finderLiveMiniView.f109668i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(imageView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveMiniView$setFloatBitmapCover$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(imageView, "com/tencent/mm/plugin/finder/live/view/FinderLiveMiniView$setFloatBitmapCover$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return oh5.f0.f319900a;
    }
}
