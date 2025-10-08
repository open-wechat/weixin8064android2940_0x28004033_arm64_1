package com.tencent.mm.plugin.profile;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y0 extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f145525d;

    public y0(View.OnClickListener onClickListener) {
        this.f145525d = onClickListener;
        setColor(is4.a.d(a3.f181960a, R.color.f35365a5), is4.a.d(a3.f181960a, R.color.agr));
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ProfileUtilsKt$getChatroomInviter$clickableSpan$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        View.OnClickListener onClickListener = this.f145525d;
        if (onClickListener != null) {
            onClickListener.onClick(widget);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ProfileUtilsKt$getChatroomInviter$clickableSpan$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
