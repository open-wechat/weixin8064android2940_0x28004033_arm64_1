package com.tencent.mm.plugin.appbrand.keylogger;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class i implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f79286d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ KeyStepAnalyserActivity f79287e;

    public i(KeyStepAnalyserActivity keyStepAnalyserActivity, j jVar) {
        this.f79287e = keyStepAnalyserActivity;
        this.f79286d = jVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserActivity$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        y81.c cVar = (y81.c) this.f79286d.f79290e.get(i16);
        int i17 = KeyStepAnalyserActivity.f79227p;
        KeyStepAnalyserActivity keyStepAnalyserActivity = this.f79287e;
        keyStepAnalyserActivity.getClass();
        Intent intent = new Intent();
        intent.setClass(keyStepAnalyserActivity, KeyStepAnalyserDetailActivity.class);
        intent.putExtra("steps", cVar.f432833a);
        intent.putExtra("key_info", cVar.f432834b.toString());
        intent.putExtra("key_process_class", keyStepAnalyserActivity.f79231h);
        intent.putExtra("key_process_category", keyStepAnalyserActivity.f79232i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(keyStepAnalyserActivity, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserActivity", "goToDetail", "(Lcom/tencent/mm/plugin/appbrand/keylogger/base/IKeyStepAnalyser$ProcessLogInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        keyStepAnalyserActivity.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(keyStepAnalyserActivity, "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserActivity", "goToDetail", "(Lcom/tencent/mm/plugin/appbrand/keylogger/base/IKeyStepAnalyser$ProcessLogInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserActivity$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
