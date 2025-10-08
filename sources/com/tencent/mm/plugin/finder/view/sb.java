package com.tencent.mm.plugin.finder.view;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class sb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveBubbleLayoutCompatSlideEnter f124998d;

    public sb(FinderLiveBubbleLayoutCompatSlideEnter finderLiveBubbleLayoutCompatSlideEnter) {
        this.f124998d = finderLiveBubbleLayoutCompatSlideEnter;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        FinderLiveBubbleLayoutCompatSlideEnter finderLiveBubbleLayoutCompatSlideEnter = this.f124998d;
        v42.g gVar = finderLiveBubbleLayoutCompatSlideEnter.A;
        if (gVar != null) {
            View viewFindViewById = finderLiveBubbleLayoutCompatSlideEnter.findViewById(R.id.fs6);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            ((v32.o) gVar).M3(viewFindViewById, new Intent());
        }
    }
}
