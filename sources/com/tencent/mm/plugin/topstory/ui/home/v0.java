package com.tencent.mm.plugin.topstory.ui.home;

import android.view.View;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class v0 implements i40.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f165109a;

    public v0(j jVar) {
        this.f165109a = jVar;
    }

    @Override // i40.s
    public void a(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "[TopStoryLiteApp]start video lite app view success", null);
        boolean z16 = view instanceof WxaLiteAppBaseView;
        j jVar = this.f165109a;
        if (z16) {
            jVar.F = ((WxaLiteAppBaseView) view).getAppUuid();
        }
        jVar.C = true;
        jVar.D = false;
        View view2 = jVar.B;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$6", oa.b.SUCCESS, "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$6", oa.b.SUCCESS, "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // i40.s
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "[TopStoryLiteApp]start video lite app view fail", null);
        j jVar = this.f165109a;
        jVar.C = false;
        jVar.D = false;
    }
}
