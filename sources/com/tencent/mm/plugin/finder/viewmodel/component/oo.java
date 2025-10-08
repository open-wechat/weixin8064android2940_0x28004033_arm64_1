package com.tencent.mm.plugin.finder.viewmodel.component;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class oo extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f127308d;

    /* renamed from: e, reason: collision with root package name */
    public FinderItem f127309e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127308d = oh5.h.a(new mo(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.f43953u;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        androidx.appcompat.app.b supportActionBar = getActivity().getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        View decorView = getActivity().getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1280);
        com.tencent.mm.ui.t0.a(getActivity(), false);
        androidx.appcompat.app.b supportActionBar2 = getActivity().getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.w(new ColorDrawable(0));
            supportActionBar2.o();
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).getController().H0(getResources().getColor(R.color.a9e));
        ((y32.r) ((oh5.n) this.f127308d).getValue()).f429291c.setOnClickListener(new no(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        long longExtra = getIntent().getLongExtra("intent_feed_id", 0L);
        FinderItem finderItemH = cl2.k.f24702a.h(longExtra);
        if (finderItemH != null) {
            this.f127309e = finderItemH;
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(d05.o.TAG, "feedId=" + ah0.v.t(longExtra) + " not found in FinderCache.", null);
        getActivity().finish();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f127308d = oh5.h.a(new mo(this));
    }
}
