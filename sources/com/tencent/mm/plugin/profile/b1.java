package com.tencent.mm.plugin.profile;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b1 extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f144584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d3 f144585e;

    public b1(MMActivity mMActivity, d3 d3Var) {
        this.f144584d = mMActivity;
        this.f144585e = d3Var;
        setColor(is4.a.d(a3.f181960a, R.color.f35365a5), is4.a.d(a3.f181960a, R.color.agr));
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ProfileUtilsKt$getDescImageSpan$clickableSpan$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        MMActivity mMActivity = this.f144584d;
        Intent intent = mMActivity.getIntent();
        d3 d3Var = this.f144585e;
        l1.fa(intent, 37, 1, d3Var.h1());
        j1.f144791a.a(d3Var, new LifecycleScope("MicroMsg.ProfileUtilsKt", this.f144584d, 0, 4, null), new z0(h0Var, mMActivity), new a1(h0Var, mMActivity, d3Var));
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ProfileUtilsKt$getDescImageSpan$clickableSpan$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
