package com.tencent.mm.plugin.finder.live.viewmodel;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class l extends UIComponent {

    /* renamed from: d */
    public View f110750d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3() {
        View view = this.f110750d;
        if (view == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveCreateAccountUIC", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveCreateAccountUIC", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View viewFindViewById = findViewById(R.id.gn3);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f110750d = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.gis);
        viewFindViewById2.post(new i(viewFindViewById2));
        viewFindViewById2.setOnClickListener(new j(this));
        View viewFindViewById3 = findViewById(R.id.cme);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        sj.a((TextView) viewFindViewById3);
        findViewById(R.id.cm1).setOnClickListener(new k(this));
    }
}
