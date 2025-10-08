package com.tencent.mm.plugin.textstatus.ui;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Stack;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusHistoryUI;", "Lcom/tencent/mm/ui/MMFragment;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class TextStatusHistoryUI extends MMFragment implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public RefreshLoadMoreLayout f163696d;

    /* renamed from: e */
    public WxRecyclerView f163697e;

    /* renamed from: f */
    public final ArrayList f163698f = new ArrayList();

    /* renamed from: g */
    public p64.d f163699g;

    /* renamed from: h */
    public boolean f163700h;

    /* renamed from: i */
    public long f163701i;

    /* renamed from: m */
    public boolean f163702m;

    @Override // com.tencent.mm.ui.MMFragment
    public void dealContentView(View v16) {
        e64.p0 p0Var;
        kotlin.jvm.internal.o.g(v16, "v");
        super.dealContentView(v16);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).Ca(activity, new qo3.e(e64.p0.class, 9, true));
            e64.p0 p0Var2 = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(activity, 9, e64.p0.class);
            if (p0Var2 != null) {
                try {
                    p0Var = (e64.p0) ((so3.r) ((qr.c1) bv4.n0.c(qr.c1.class))).aa(9, "TextStatusCardExposed");
                } catch (Throwable unused) {
                    p0Var = null;
                }
                p0Var2.f219286d = p0Var != null ? p0Var.f219286d : null;
            }
        }
        View viewFindViewById = v16.findViewById(R.id.lqa);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f163697e = (WxRecyclerView) viewFindViewById;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        WxRecyclerView wxRecyclerView = this.f163697e;
        if (wxRecyclerView == null) {
            kotlin.jvm.internal.o.o("rvSelfHistory");
            throw null;
        }
        wxRecyclerView.setLayoutManager(linearLayoutManager);
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusHistoryUI$buildItemConverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new com.tencent.mm.plugin.textstatus.convert.album.g();
            }
        }, this.f163698f, true);
        wxRecyclerAdapter.E = new kb(wxRecyclerAdapter, this);
        WxRecyclerView wxRecyclerView2 = this.f163697e;
        if (wxRecyclerView2 == null) {
            kotlin.jvm.internal.o.o("rvSelfHistory");
            throw null;
        }
        wxRecyclerView2.setAdapter(wxRecyclerAdapter);
        WxRecyclerView wxRecyclerView3 = this.f163697e;
        if (wxRecyclerView3 == null) {
            kotlin.jvm.internal.o.o("rvSelfHistory");
            throw null;
        }
        wxRecyclerView3.setOverScrollMode(2);
        WxRecyclerView wxRecyclerView4 = this.f163697e;
        if (wxRecyclerView4 == null) {
            kotlin.jvm.internal.o.o("rvSelfHistory");
            throw null;
        }
        wxRecyclerView4.f(new lb(linearLayoutManager, this));
        View viewFindViewById2 = v16.findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById2;
        this.f163696d = refreshLoadMoreLayout;
        refreshLoadMoreLayout.setActionCallback(new ob(this, wxRecyclerAdapter));
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f163696d;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("mRefreshLayout");
            throw null;
        }
        this.f163699g = new p64.d(wxRecyclerAdapter, refreshLoadMoreLayout2, getContext());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusHistoryUI", "init OK", null);
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return R.layout.czn;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        String strR = is4.a.r(getContext(), R.string.hg);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("KEY_TITLE", strR)) != null) {
            strR = string;
        }
        setMMTitle(strR);
        setBackBtn(new jb(this));
        rg0.j1.d().a(5967, this);
        this.f163701i = nt0.kc.c();
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        f64.o.j(f64.o.f226133a, 3L, nt0.kc.c() - this.f163701i, null, 4, null);
        p64.d dVar = this.f163699g;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("dataLoader");
            throw null;
        }
        dVar.f325312a.getData().clear();
        p64.d dVar2 = this.f163699g;
        if (dVar2 == null) {
            kotlin.jvm.internal.o.o("dataLoader");
            throw null;
        }
        rg0.j1.d().s(4245, dVar2.f325320i);
        p64.d.f325308m.clear();
        p64.d.f325309n.clear();
        rg0.j1.d().s(5967, this);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.f163699g == null) {
            kotlin.jvm.internal.o.o("dataLoader");
            throw null;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = p64.d.f325306k;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        p64.d.f325306k = null;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        b64.f fVarM;
        super.onResume();
        p64.b bVar = p64.d.f325305j;
        ArrayList arrayList = p64.d.f325308m;
        if (!(!arrayList.isEmpty()) || (fVarM = r44.f0.f341985a.M(tf1.a.a())) == null || kotlin.jvm.internal.o.b(fVarM.field_StatusID, ((e64.n1) ph5.n0.V(arrayList)).f219249d)) {
            return;
        }
        p64.d dVar = this.f163699g;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("dataLoader");
            throw null;
        }
        dVar.f325318g = true;
        dVar.f325317f = null;
        arrayList.clear();
        dVar.f325312a.getData().clear();
        p64.d dVar2 = this.f163699g;
        if (dVar2 != null) {
            dVar2.b();
        } else {
            kotlin.jvm.internal.o.o("dataLoader");
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:165:0x010d, code lost:
    
        r19 = r12;
     */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r17, int r18, java.lang.String r19, com.tencent.mm.modelbase.n1 r20) throws java.text.ParseException {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.TextStatusHistoryUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void onVisibilityChanged(boolean z16) {
        super.onVisibilityChanged(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusHistoryUI", "[onVisibilityChanged]" + z16 + ' ' + this.f163702m, null);
        if (!z16 || this.f163702m) {
            return;
        }
        p64.d dVar = this.f163699g;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("dataLoader");
            throw null;
        }
        dVar.b();
        this.f163702m = true;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z16) {
        super.setUserVisibleHint(z16);
        if (z16) {
            f64.o.j(f64.o.f226133a, 1L, 0L, null, 6, null);
            ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).ma();
            ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).ga();
            return;
        }
        Stack stack = ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).f226135e;
        if (!stack.empty()) {
            stack.pop();
        }
        Stack stack2 = ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).f226136f;
        if (stack2.empty()) {
            return;
        }
        stack2.pop();
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean supportNavigationSwipeBack() {
        return false;
    }
}
