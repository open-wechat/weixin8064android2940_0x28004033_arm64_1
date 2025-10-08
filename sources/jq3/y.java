package jq3;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f282293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f282294e;

    public y(h0 h0Var, Context context) {
        this.f282293d = h0Var;
        this.f282294e = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/shake/shakemedia/model/ShakeTVLogic$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z.a(this.f282293d, this.f282294e, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/shake/shakemedia/model/ShakeTVLogic$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
