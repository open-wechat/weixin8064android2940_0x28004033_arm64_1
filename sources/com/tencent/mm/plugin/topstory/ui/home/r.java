package com.tencent.mm.plugin.topstory.ui.home;

import android.view.View;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f165092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f165093e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f165094f;

    public r(j jVar, int i16, int i17) {
        this.f165094f = jVar;
        this.f165092d = i16;
        this.f165093e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f165092d;
        Integer numValueOf = Integer.valueOf(i16);
        int i17 = this.f165093e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "showNavBarShadow %s, %s", numValueOf, Integer.valueOf(i17));
        int i18 = i16 + (i17 * TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        j jVar = this.f165094f;
        jVar.f165014p.setBackgroundColor(i18);
        View view = jVar.f165014p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$16", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$16", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        jVar.f165026v = true;
        jVar.f165014p.setOnClickListener(new q(this));
    }
}
