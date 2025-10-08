package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class tj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f127928d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj(fl flVar) {
        super(0);
        this.f127928d = flVar;
    }

    @Override // di5.a
    public Object invoke() {
        fl flVar = this.f127928d;
        if (com.tencent.mm.ui.ui.b(flVar.getActivity())) {
            AppCompatActivity activity = flVar.getActivity();
            Intent intent = flVar.getIntent();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$onCreate$4$2$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$onCreate$4$2$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            Bundle bundle = new Bundle();
            bundle.putInt("android:activity.enterSplitSideWithAdjacentFlag", 4);
            AppCompatActivity activity2 = flVar.getActivity();
            Intent intent2 = flVar.getIntent();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(bundle);
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(activity2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$onCreate$4$2$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
            activity2.startActivity((Intent) arrayList2.get(0), (Bundle) arrayList2.get(1));
            ie0.a.f(activity2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$onCreate$4$2$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        }
        return oh5.f0.f319900a;
    }
}
