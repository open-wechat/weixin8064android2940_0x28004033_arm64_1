package com.tencent.mm.plugin.appbrand.ui.privacy.revoke;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.i;
import qd1.m;
import rc1.c;
import tc1.a;
import tc1.e;
import tc1.k0;
import tc1.s0;
import u3.f;
import u3.j;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/privacy/revoke/AppBrandUserInfoRevokePage;", "Lcom/tencent/mm/ui/MMFragment;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AppBrandUserInfoRevokePage extends MMFragment {

    /* renamed from: g */
    public static final /* synthetic */ int f84715g = 0;

    /* renamed from: d */
    public final g f84716d;

    /* renamed from: e */
    public a f84717e;

    /* renamed from: f */
    public Button f84718f;

    public AppBrandUserInfoRevokePage() {
        super(true);
        this.f84716d = h.b(i.f319905f, new tc1.h(this));
    }

    public final s0 O() {
        return (s0) this.f84716d.getValue();
    }

    public final void P(a aVar) {
        if (this.f84717e == aVar) {
            return;
        }
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            m2.j("MicroMsg.AppBrandUserInfoRevokePage", "showActionbarDefault", null);
            setMMTitle("");
            c.b(this);
            Context contextD = c.d(this);
            Object obj = j.f369215a;
            c.e(this, f.a(contextD, R.color.c));
        } else if (iOrdinal == 1) {
            m2.j("MicroMsg.AppBrandUserInfoRevokePage", "showActionbarWithTitle", null);
            setMMTitle(R.string.a09);
            MMActivity mMActivityA = c.a(this);
            if (mMActivityA != null) {
                mMActivityA.showActionbarLine();
            }
            Context contextD2 = c.d(this);
            Object obj2 = j.f369215a;
            c.e(this, f.a(contextD2, R.color.a));
        }
        this.f84717e = aVar;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return R.layout.hd;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getStringExtra("appId");
        if (stringExtra == null || stringExtra.length() == 0) {
            m2.s("MicroMsg.AppBrandUserInfoRevokePage", "checkContextOnCreateEarly, appId is empty", null);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        setBackBtn(new tc1.c(this));
        P(a.f363482d);
        Context contextD = c.d(this);
        Object obj = j.f369215a;
        c.f(this, f.a(contextD, R.color.c));
        View viewFindViewById = findViewById(R.id.jb3);
        o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.Button");
        this.f84718f = (Button) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.oum);
        RecyclerView recyclerView = viewFindViewById2 instanceof RecyclerView ? (RecyclerView) viewFindViewById2 : null;
        if (recyclerView == null) {
            m2.s("MicroMsg.AppBrandUserInfoRevokePage", "initContentArea, findViewById return null", null);
            finish();
            return;
        }
        recyclerView.setFadingEdgeLength(getResources().getDimensionPixelOffset(R.dimen.ajf));
        recyclerView.setVerticalFadingEdgeEnabled(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        k0 k0Var = new k0(this, new tc1.g(recyclerView, this));
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(k0Var);
        m.f335553l.a(recyclerView, (4090 & 2) != 0 ? null : null, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : true, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
        O().f363556f.observe(getViewLifecycleOwner(), new e(recyclerView, this, k0Var, linearLayoutManager));
    }
}
