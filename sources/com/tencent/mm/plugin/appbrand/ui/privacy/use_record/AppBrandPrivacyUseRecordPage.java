package com.tencent.mm.plugin.appbrand.ui.privacy.use_record;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.z;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.widget.dialog.r3;
import gl.d4;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import ph5.n0;
import qd1.m;
import rc1.c;
import tw4.e1;
import u3.f;
import u3.j;
import uc1.a;
import uc1.d;
import uc1.e;
import uc1.k;
import wq4.h07;
import wq4.m37;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/privacy/use_record/AppBrandPrivacyUseRecordPage;", "Lcom/tencent/mm/ui/MMFragment;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AppBrandPrivacyUseRecordPage extends MMFragment {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f84719e = 0;

    /* renamed from: d, reason: collision with root package name */
    public String f84720d;

    public AppBrandPrivacyUseRecordPage() {
        super(true);
    }

    public final Integer O(h07 h07Var) {
        if (!(1 == h07Var.f400451e)) {
            return null;
        }
        LinkedList record_list = h07Var.f400450d;
        o.f(record_list, "record_list");
        m37 m37Var = (m37) n0.i0(record_list);
        if (m37Var != null) {
            return Integer.valueOf(m37Var.f404638f);
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return R.layout.f44171g5;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getStringExtra(d4.COL_USERNAME);
        this.f84720d = stringExtra;
        if (stringExtra == null || stringExtra.length() == 0) {
            m2.s("MicroMsg.AppBrandPrivacyUseRecordPage", "checkContextOnCreateEarly, username is empty", null);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        setBackBtn(new a(this));
        setMMTitle(R.string.a4_);
        c.b(this);
        Context contextD = c.d(this);
        Object obj = j.f369215a;
        c.e(this, f.a(contextD, R.color.f35332c));
        c.f(this, f.a(c.d(this), R.color.f35332c));
        View viewFindViewById = findViewById(R.id.cgs);
        LoadMoreRecyclerView loadMoreRecyclerView = viewFindViewById instanceof LoadMoreRecyclerView ? (LoadMoreRecyclerView) viewFindViewById : null;
        if (loadMoreRecyclerView == null) {
            m2.s("MicroMsg.AppBrandPrivacyUseRecordPage", "initContentArea, useRecordContentArea is null", null);
            finish();
            return;
        }
        loadMoreRecyclerView.setPadding(0, is4.a.f(c.d(this), R.dimen.f36506cn), 0, 0);
        rc1.a aVar = new rc1.a(loadMoreRecyclerView, R.string.a48);
        loadMoreRecyclerView.setLoadingView(aVar.f344141d);
        loadMoreRecyclerView.k1(false);
        m.f335553l.a(loadMoreRecyclerView, (4090 & 2) != 0 ? null : null, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : true, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
        k kVar = new k();
        loadMoreRecyclerView.setAdapter(kVar);
        h0 h0Var = new h0();
        loadMoreRecyclerView.setOnLoadingStateChangedListener(new uc1.c(aVar, this, h0Var, kVar));
        r3 r3VarP = e1.P(c.d(this), null, null, true, false, null);
        MMActivity mMActivityA = c.a(this);
        if (mMActivityA != null) {
            mMActivityA.keep(new d(r3VarP));
        }
        l.d(z.a(this), null, null, new e(this, r3VarP, aVar, h0Var, kVar, loadMoreRecyclerView, null), 3, null);
    }
}
