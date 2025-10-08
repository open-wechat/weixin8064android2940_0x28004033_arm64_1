package com.tencent.mm.plugin.appbrand.ui.privacy.manage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.z;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.widget.dialog.r3;
import h21.b5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import ph5.d0;
import qd1.m;
import rc1.c;
import sc1.a;
import sc1.d;
import sc1.e;
import sc1.f0;
import sc1.g;
import sc1.h;
import sc1.k;
import sc1.w;
import sc1.y;
import tw4.e1;
import u3.f;
import u3.j;
import wq4.n37;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/privacy/manage/AppBrandPrivacyManagePage;", "Lcom/tencent/mm/ui/MMFragment;", "<init>", "()V", "sc1/d", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AppBrandPrivacyManagePage extends MMFragment {

    /* renamed from: e */
    public static final d f84712e = new d(null);

    /* renamed from: d */
    public a f84713d;

    public AppBrandPrivacyManagePage() {
        super(true);
    }

    public final y O(y yVar) {
        Object next;
        Object next2;
        Iterator it = yVar.f354739b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (o.b("scope.userLocationBackground", ((n37) next).f405359d)) {
                break;
            }
        }
        n37 n37Var = (n37) next;
        if (n37Var == null) {
            return yVar;
        }
        List list = yVar.f354739b;
        Iterator it5 = list.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it5.next();
            if (o.b("scope.userLocation", ((n37) next2).f405359d)) {
                break;
            }
        }
        if (!(next2 != null)) {
            return yVar;
        }
        StringBuilder sb6 = new StringBuilder("filterDuplicateBackgroundScope, both background and backgroundLocation are authorized for ");
        b5 b5Var = yVar.f354738a;
        sb6.append(b5Var.field_username);
        m2.j("MicroMsg.AppBrandPrivacyManagePage", sb6.toString(), null);
        ArrayList arrayList = new ArrayList(list);
        arrayList.remove(n37Var);
        return new y(b5Var, arrayList, yVar.f354740c);
    }

    public final List P(f0 f0Var) {
        List list = f0Var.f354681b;
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(O((y) it.next()));
        }
        return arrayList;
    }

    public final void S(a aVar) {
        if (this.f84713d == aVar) {
            return;
        }
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            m2.j("MicroMsg.AppBrandPrivacyManagePage", "showActionbarDefault", null);
            setMMTitle("");
            c.b(this);
            Context contextD = c.d(this);
            Object obj = j.f369215a;
            c.e(this, f.a(contextD, R.color.c));
        } else if (iOrdinal == 1) {
            m2.j("MicroMsg.AppBrandPrivacyManagePage", "showActionbarWithTitle", null);
            setMMTitle(R.string.a46);
            MMActivity mMActivityA = c.a(this);
            if (mMActivityA != null) {
                mMActivityA.showActionbarLine();
            }
            Context contextD2 = c.d(this);
            Object obj2 = j.f369215a;
            c.e(this, f.a(contextD2, R.color.a));
        }
        this.f84713d = aVar;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return R.layout.g5;
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        setBackBtn(new e(this));
        S(a.f354663d);
        Context contextD = c.d(this);
        Object obj = j.f369215a;
        c.f(this, f.a(contextD, R.color.c));
        View viewFindViewById = findViewById(R.id.cgs);
        LoadMoreRecyclerView loadMoreRecyclerView = viewFindViewById instanceof LoadMoreRecyclerView ? (LoadMoreRecyclerView) viewFindViewById : null;
        if (loadMoreRecyclerView == null) {
            m2.s("MicroMsg.AppBrandPrivacyManagePage", "initContentArea, authInfoContentArea is null", null);
            finish();
            return;
        }
        int iF = is4.a.f(c.d(this), R.dimen.cz);
        loadMoreRecyclerView.setPadding(iF, 0, iF, 0);
        View viewInflate = getLayoutInflater().inflate(R.layout.g4, (ViewGroup) loadMoreRecyclerView, false);
        ViewGroup viewGroup = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
        if (viewGroup == null) {
            m2.s("MicroMsg.AppBrandPrivacyManagePage", "initContentArea, headerView is null", null);
            finish();
            return;
        }
        viewGroup.post(new g(viewGroup, this, loadMoreRecyclerView));
        loadMoreRecyclerView.addHeaderView(viewGroup);
        rc1.a aVar = new rc1.a(loadMoreRecyclerView, R.string.a44);
        loadMoreRecyclerView.setLoadingView(aVar.f344141d);
        loadMoreRecyclerView.k1(false);
        m.f335553l.a(loadMoreRecyclerView, (4090 & 2) != 0 ? null : null, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : true, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
        w wVar = new w();
        loadMoreRecyclerView.setAdapter(wVar);
        loadMoreRecyclerView.setOnItemClickListener(new h(wVar, this));
        h0 h0Var = new h0();
        loadMoreRecyclerView.setOnLoadingStateChangedListener(new sc1.j(aVar, this, h0Var, wVar));
        r3 r3VarP = e1.P(c.d(this), null, null, true, false, null);
        MMActivity mMActivityA = c.a(this);
        if (mMActivityA != null) {
            mMActivityA.keep(new k(r3VarP));
        }
        l.d(z.a(this), null, null, new sc1.l(r3VarP, viewGroup, aVar, h0Var, wVar, this, loadMoreRecyclerView, null), 3, null);
    }
}
