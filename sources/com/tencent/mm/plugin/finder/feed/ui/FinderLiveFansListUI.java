package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import java.util.ArrayList;
import kotlin.Metadata;
import wq4.j01;
import wq4.k01;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveFansListUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "com/tencent/mm/plugin/finder/feed/ui/v9", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveFansListUI extends MMLiveFinderUI implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int A = 0;

    /* renamed from: t, reason: collision with root package name */
    public ListView f103574t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f103575u;

    /* renamed from: x, reason: collision with root package name */
    public boolean f103578x;

    /* renamed from: y, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f103579y;

    /* renamed from: z, reason: collision with root package name */
    public long f103580z;

    /* renamed from: s, reason: collision with root package name */
    public final String f103573s = "Finder.LiveFansListUI";

    /* renamed from: v, reason: collision with root package name */
    public final v9 f103576v = new v9();

    /* renamed from: w, reason: collision with root package name */
    public final ArrayList f103577w = new ArrayList();

    public final void U6() {
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        com.tencent.mm.protobuf.g gVar = this.f103579y;
        long j16 = this.f103580z;
        ((dz0.d2) paVar).getClass();
        rg0.j1.d().g(new g32.g5(gVar, j16, 1, null));
    }

    public final void V6() {
        ArrayList arrayList = this.f103577w;
        int size = arrayList.size();
        com.tencent.mm.sdk.platformtools.m2.j(this.f103573s, "update title fans count %s", Integer.valueOf(size));
        setMMTitle(getString(R.string.d2x, Integer.valueOf(arrayList.size())));
        if (size != 0) {
            TextView textView = this.f103575u;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("emptyTip");
                throw null;
            }
        }
        TextView textView2 = this.f103575u;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("emptyTip");
            throw null;
        }
        textView2.setVisibility(0);
        TextView textView3 = this.f103575u;
        if (textView3 != null) {
            textView3.setText(getString(R.string.d2y));
        } else {
            kotlin.jvm.internal.o.o("emptyTip");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.afn;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.ceg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f103574t = (ListView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.dft);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f103575u = (TextView) viewFindViewById2;
        V6();
        setBackBtn(new w9(this));
        ListView listView = this.f103574t;
        if (listView == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        listView.setAdapter((ListAdapter) this.f103576v);
        ListView listView2 = this.f103574t;
        if (listView2 != null) {
            listView2.setOnScrollListener(new x9(this));
        } else {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rg0.j1.d().a(3531, this);
        this.f103580z = getIntent().getLongExtra("PARAM_FINDER_LIVE_ID", 0L);
        com.tencent.mm.sdk.platformtools.m2.j(this.f103573s, "init intent liveId:" + this.f103580z, null);
        initView();
        U6();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.d().s(3531, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2 = this.f103573s;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
        if (i16 == 0 && i17 == 0) {
            kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.findersdk.api.INetSceneFinderGetFansList");
            g32.g5 g5Var = (g32.g5) ((pp2.bb) n1Var);
            com.tencent.mm.protobuf.f fVar = g5Var.f235466g.f66620a.f66594a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFansListRequest");
            if (!kotlin.jvm.internal.o.b(this.f103579y, ((j01) fVar).getByteString(3))) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "not my buf, ignore!", null);
                return;
            }
            com.tencent.mm.modelbase.o oVar = g5Var.f235466g;
            com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFansListResponse");
            this.f103578x = ((k01) fVar2).getInteger(2) != 0;
            com.tencent.mm.protobuf.f fVar3 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFansListResponse");
            this.f103579y = ((k01) fVar3).getByteString(4);
            ah0.v.V(new y9(this, n1Var));
        }
    }
}
