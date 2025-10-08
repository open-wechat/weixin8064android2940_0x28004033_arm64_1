package com.tencent.mm.plugin.forcenotify.ui;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import as2.a0;
import as2.s;
import as2.y;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import e10.q;
import ht4.o0;
import ht4.u0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.kc;
import rd5.t0;
import xr2.c0;
import zr2.a;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lht4/o0;", "<init>", "()V", "as2/s", "as2/x", "plugin-force-notify_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ForceNotifyListUI extends MMActivity implements o0 {

    /* renamed from: f */
    public RecyclerView f129140f;

    /* renamed from: g */
    public s f129141g;

    /* renamed from: h */
    public View f129142h;

    /* renamed from: i */
    public View f129143i;

    /* renamed from: e */
    public final String f129139e = "MicroMsg.ForceNotifyListUI";

    /* renamed from: m */
    public final ArrayList f129144m = new ArrayList();

    /* renamed from: n */
    public final int[] f129145n = new int[2];

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bbg;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a.f447209d.add(this);
        setMMTitle(R.string.feh);
        setBackBtn(new y(this));
        this.f129142h = findViewById(R.id.ilp);
        this.f129143i = findViewById(R.id.dft);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.i38);
        this.f129140f = recyclerView;
        o.d(recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f129141g = new s(this);
        RecyclerView recyclerView2 = this.f129140f;
        o.d(recyclerView2);
        recyclerView2.setAdapter(this.f129141g);
        ((t0) t0.f344539d).g(new a0(this));
        ((c0) ((q) n0.c(q.class))).fa("", 1, kc.c() / 1000);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        a.f447209d.remove(this);
        ((c0) ((q) n0.c(q.class))).fa("", 2, kc.c() / 1000);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        m2.j(this.f129139e, "[onNotifyChange] event:%s", str);
        ((t0) t0.f344539d).g(new as2.c0(this));
    }
}
