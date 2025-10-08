package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class ViewBindUIC extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f121175d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f121176e;

    /* renamed from: f, reason: collision with root package name */
    public final WxRecyclerAdapter f121177f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewBindUIC(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f121175d = oh5.h.a(new dl(this));
        ArrayList arrayList = new ArrayList();
        this.f121176e = arrayList;
        this.f121177f = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.ui.ViewBindUIC$adapter$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type != 0) {
                    return new mk();
                }
                Fragment fragment2 = this.this$0.getFragment();
                kotlin.jvm.internal.o.e(fragment2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.SettingFragment");
                return new lk((SettingFragment) fragment2);
            }
        }, arrayList, false);
    }

    public final void B3(List data) {
        kotlin.jvm.internal.o.g(data, "data");
        d05.e.launchUI$default(this, null, null, new el(this, data, null), 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.f44883ag0;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        WxRecyclerView wxRecyclerView = ((y32.j) ((oh5.n) this.f121175d).getValue()).f429176b;
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        wxRecyclerView.setAdapter(this.f121177f);
    }
}
