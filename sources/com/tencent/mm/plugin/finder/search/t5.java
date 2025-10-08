package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.wa0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.search.FTSEditTextView;
import g32.x6;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class t5 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f118443d;

    /* renamed from: e, reason: collision with root package name */
    public final FTSEditTextView f118444e;

    /* renamed from: f, reason: collision with root package name */
    public final u5 f118445f;

    /* renamed from: g, reason: collision with root package name */
    public final ListView f118446g;

    /* renamed from: h, reason: collision with root package name */
    public final q5 f118447h;

    /* renamed from: i, reason: collision with root package name */
    public String f118448i;

    /* renamed from: m, reason: collision with root package name */
    public String f118449m;

    /* renamed from: n, reason: collision with root package name */
    public x6 f118450n;

    /* renamed from: o, reason: collision with root package name */
    public p5 f118451o;

    public t5(MMActivity activity, FTSEditTextView editText, di5.p onSuggestionClickListener) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(editText, "editText");
        kotlin.jvm.internal.o.g(onSuggestionClickListener, "onSuggestionClickListener");
        this.f118443d = activity;
        this.f118444e = editText;
        this.f118445f = new u5(activity);
        View viewFindViewById = activity.findViewById(R.id.f43376ns4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ListView listView = (ListView) viewFindViewById;
        this.f118446g = listView;
        this.f118448i = "";
        this.f118449m = "";
        m5 m5Var = new m5(this);
        ArrayList arrayList = editText.F;
        if (!arrayList.contains(m5Var)) {
            arrayList.add(m5Var);
        }
        q5 q5Var = new q5(this);
        this.f118447h = q5Var;
        listView.setAdapter((ListAdapter) q5Var);
        listView.setOnItemClickListener(new n5(this, onSuggestionClickListener));
        listView.setOnTouchListener(new o5(this));
    }

    public final void a() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchSuggestion", "dismissSuggestion", null);
        ListView listView = this.f118446g;
        listView.animate().cancel();
        listView.animate().alpha(0.0f).setDuration(300L).setListener(new s5(this)).start();
        p5 p5Var = this.f118451o;
        if (p5Var != null) {
            ((wa0) p5Var).a(8);
        }
    }

    public final void b() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchSuggestion", "ignore searchSuggestionContent", null);
        this.f118449m = "";
        rg0.j1.d().d(this.f118450n);
        q5 q5Var = this.f118447h;
        q5Var.f118390d = null;
        q5Var.notifyDataSetChanged();
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0236 A[SYNTHETIC] */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r20, int r21, java.lang.String r22, com.tencent.mm.modelbase.n1 r23) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.search.t5.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
