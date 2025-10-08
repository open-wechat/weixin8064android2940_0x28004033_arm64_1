package com.tencent.mm.plugin.appbrand.keylogger;

import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes8.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f79279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f79280e;

    public f(g gVar, List list) {
        this.f79280e = gVar;
        this.f79279d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        KeyStepAnalyserActivity keyStepAnalyserActivity = this.f79280e.f79284a;
        int i16 = KeyStepAnalyserActivity.f79227p;
        ListView listView = (ListView) keyStepAnalyserActivity.findViewById(R.id.i38);
        if (listView == null) {
            keyStepAnalyserActivity.finish();
            return;
        }
        j jVar = new j(keyStepAnalyserActivity);
        listView.setAdapter((ListAdapter) jVar);
        listView.setOnItemClickListener(new i(keyStepAnalyserActivity, jVar));
        jVar.f79290e = this.f79279d;
        jVar.notifyDataSetChanged();
    }
}
