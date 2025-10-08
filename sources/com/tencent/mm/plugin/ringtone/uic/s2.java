package com.tencent.mm.plugin.ringtone.uic;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class s2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a3 f149153d;

    public s2(a3 a3Var) {
        this.f149153d = a3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/uic/RingtoneSelectMainUIC$onCreateAfter$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppCompatActivity activity = this.f149153d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((v) d05.z.f207384a.a(activity).a(v.class)).G3();
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/uic/RingtoneSelectMainUIC$onCreateAfter$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
