package com.tencent.mm.plugin.topstory.ui.home;

import android.view.View;
import com.tencent.mm.accessibility.core.area.ExpandTouchDelegate;

/* loaded from: classes6.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f165085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f165086e;

    public p0(j jVar, View view) {
        this.f165086e = jVar;
        this.f165085d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        int width = this.f165085d.getWidth();
        int i16 = this.f165086e.P;
        if (width < i16) {
            int i17 = i16 - width;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "expand back touch right:%s", Integer.valueOf(i17));
            ExpandTouchDelegate.INSTANCE.expand(this.f165085d, 0, 0, i17, 0);
        }
    }
}
