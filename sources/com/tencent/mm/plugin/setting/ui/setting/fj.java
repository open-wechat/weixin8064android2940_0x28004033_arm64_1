package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class fj extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f151572d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj(di5.l lVar) {
        super(1, (xp4.l3) null);
        this.f151572d = lVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsPermissionIndexUI$setSpannableClick$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        this.f151572d.invoke(widget);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPermissionIndexUI$setSpannableClick$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
