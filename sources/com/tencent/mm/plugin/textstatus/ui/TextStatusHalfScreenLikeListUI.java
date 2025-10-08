package com.tencent.mm.plugin.textstatus.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusHalfScreenLikeListUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lh54/b;", "<init>", "()V", "com/tencent/mm/plugin/textstatus/ui/db", "com/tencent/mm/plugin/textstatus/ui/eb", "com/tencent/mm/plugin/textstatus/ui/hb", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes7.dex */
public final class TextStatusHalfScreenLikeListUI extends MMSecDataActivity implements h54.b {

    /* renamed from: m, reason: collision with root package name */
    public static final db f163690m = new db(null);

    /* renamed from: e, reason: collision with root package name */
    public WxRecyclerView f163691e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f163692f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public eb f163693g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f163694h;

    /* renamed from: i, reason: collision with root package name */
    public View f163695i;

    @Override // h54.b
    public void H3(String event, int i16, String str) {
        kotlin.jvm.internal.o.g(event, "event");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusHalfScreenLikeListUI", "onObserver() called with: event = " + i16, null);
        L6();
    }

    public final void L6() {
        String stringExtra;
        StringBuilder sb6 = new StringBuilder("initData: old size=");
        ArrayList arrayList = this.f163692f;
        sb6.append(arrayList.size());
        sb6.append(", scene=0");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusHalfScreenLikeListUI", sb6.toString(), null);
        arrayList.clear();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusHalfScreenLikeListUI$buildItemConverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new f54.e();
            }
        }, arrayList, false);
        WxRecyclerView wxRecyclerView = this.f163691e;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter(wxRecyclerAdapter);
        }
        wxRecyclerAdapter.registerAdapterDataObserver(new ib(this));
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("status_id")) == null) {
            stringExtra = "";
        }
        String str = stringExtra;
        eb ebVar = this.f163693g;
        if (ebVar != null) {
            rg0.j1.d().s(6621, ((hb) ebVar).f164047c);
        }
        hb hbVar = new hb(str, wxRecyclerAdapter, null, 4, null);
        this.f163693g = hbVar;
        StringBuilder sb7 = new StringBuilder("loadNextPage: ");
        String str2 = hbVar.f164045a;
        sb7.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusHalfScreenLikeListUI", sb7.toString(), null);
        rg0.j1.d().g(new t54.g(str2, hbVar.f164048d));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        setResult(-1);
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.czi;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.r0.f327433d;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity
    public boolean isContentAtTop() {
        if (this.f163691e != null) {
            return !r0.canScrollVertically(-1);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        qo4.l1.f(this);
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.lqa);
        this.f163691e = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        this.f163694h = (TextView) findViewById(R.id.dft);
        View viewFindViewById = findViewById(R.id.imn);
        this.f163695i = viewFindViewById;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusHalfScreenLikeListUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/textstatus/ui/TextStatusHalfScreenLikeListUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        L6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        eb ebVar = this.f163693g;
        if (ebVar != null) {
            rg0.j1.d().s(6621, ((hb) ebVar).f164047c);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        r44.f0.f341985a.K(this, null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        r44.f0.f341985a.r(this, null);
    }
}
