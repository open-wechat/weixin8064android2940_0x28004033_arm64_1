package com.tencent.mm.plugin.fts.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

@rg0.a2
/* loaded from: classes9.dex */
public class FTSServiceNotifyUI extends FTSBaseUI implements View.OnClickListener {

    /* renamed from: p, reason: collision with root package name */
    public String f129668p;

    /* renamed from: q, reason: collision with root package name */
    public int f129669q;

    /* renamed from: r, reason: collision with root package name */
    public String f129670r;

    /* renamed from: s, reason: collision with root package name */
    public String f129671s;

    /* renamed from: t, reason: collision with root package name */
    public View f129672t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f129673u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f129674v = true;

    /* renamed from: w, reason: collision with root package name */
    public s2 f129675w;

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public c0 L6(t0 t0Var) {
        if (this.f129675w == null) {
            this.f129675w = new s2(t0Var, this.f129668p, this.f129669q);
        }
        return this.f129675w;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void M6(String str) {
        super.M6(str);
        if (this.f129674v && this.f129669q == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23903, 4, Long.valueOf(x8.i1()), null, 0, this.f129671s);
        }
        this.f129674v = false;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void O6() {
        this.f129668p = getIntent().getStringExtra("detail_username");
        this.f129669q = getIntent().getIntExtra("Search_Scene", 0);
        this.f129670r = getIntent().getStringExtra("Search_Str");
        Intent intent = getIntent();
        kotlin.jvm.internal.o.g(intent, "intent");
        String stringExtra = intent.getStringExtra("service_notify_session_id");
        t2.f129854a = stringExtra;
        this.f129671s = stringExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSServiceNotifyUI", "initSearchData conversation=%s", this.f129668p);
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void Q6() {
        super.Q6();
        if (this.f129669q == 1) {
            View view = this.f129672t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "setEmptyQueryView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "setEmptyQueryView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void R6() {
        super.R6();
        View view = this.f129672t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "setExistResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "setExistResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void S6() {
        super.S6();
        View view = this.f129672t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "setNoResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "setNoResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void T6() {
        super.T6();
        View view = this.f129672t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "setSearchLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "setSearchLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bbx;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        hideActionbarLine();
        this.f129672t = findViewById(R.id.mfb);
        TextView textView = (TextView) findViewById(R.id.mfn);
        this.f129673u = textView;
        textView.setTextSize(15.0f);
        if (this.f129669q == 1) {
            View view = this.f129672t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f129673u.setVisibility(0);
            this.f129673u.setText(R.string.idu);
            RecyclerView recyclerView = (RecyclerView) findViewById(R.id.gs6);
            recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
            recyclerView.N(new u2(this));
            recyclerView.setAdapter(new w2(this));
        } else {
            View view2 = this.f129672t;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f129673u.setVisibility(8);
        }
        if (this.f129669q != 4 || x8.K0(this.f129670r)) {
            return;
        }
        String strO = es2.n.o(this.f129670r);
        if (!x8.K0(this.f129597n) && this.f129597n.equals(strO)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSServiceNotifyUI", "Same query %s %s", this.f129597n, strO);
            return;
        }
        String str = this.f129670r;
        this.f129597n = str;
        this.f129595i.getFtsEditText().n(str, null);
        M6(strO);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view instanceof TextView)) {
            ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (iIntValue == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSServiceNotifyUI", "onSearchMemberDetail", null);
            Intent intent = new Intent();
            intent.putExtra("from_scene", 1);
            intent.putExtra("RoomInfo_Id", "notifymessage");
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, getResources().getString(R.string.ic_));
            intent.putExtra("service_notify_session_id", this.f129671s);
            oq4.l.u(this, "com.tencent.mm.chatroom.ui.SelectServiceNotifySenderUI", intent, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23903, 2, Long.valueOf(x8.i1()), null, 0, this.f129671s);
        } else if (iIntValue == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSServiceNotifyUI", "onSearchDateDetail", null);
            Intent intent2 = new Intent();
            intent2.putExtra("detail_username", "notifymessage");
            oq4.l.u(this, "com.tencent.mm.chatroom.ui.SelectDateUI", intent2, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23903, 3, Long.valueOf(x8.i1()), null, 0, this.f129671s);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSServiceNotifyUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        is2.g gVarIa = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia();
        if (gVarIa != null) {
            ((com.tencent.mm.plugin.fts.n) gVarIa).f129535c = true;
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f129675w.g();
        is2.g gVarIa = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia();
        if (gVarIa != null) {
            ((com.tencent.mm.plugin.fts.n) gVarIa).g();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f129669q != 4) {
            this.f129672t.postDelayed(new v2(this), 128L);
        }
    }
}
