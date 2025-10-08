package com.tencent.mm.plugin.finder.profile.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import c75.r;
import c75.s;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.x;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pj2.a;
import pj2.b;
import pj2.c;
import r75.a0;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\fB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u0007\u0010\u000b\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/view/FinderFollowMoreView;", "Landroid/widget/LinearLayout;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "pj2/a", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFollowMoreView extends LinearLayout implements a0 {

    /* renamed from: d */
    public WxRecyclerView f117576d;

    /* renamed from: e */
    public TextView f117577e;

    /* renamed from: f */
    public WeImageView f117578f;

    /* renamed from: g */
    public WxRecyclerAdapter f117579g;

    /* renamed from: h */
    public final ArrayList f117580h;

    /* renamed from: i */
    public String f117581i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFollowMoreView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f117580h = new ArrayList();
        this.f117581i = "";
        ad.b(getContext()).inflate(R.layout.b6o, (ViewGroup) this, true);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.gay);
        o.f(viewFindViewById, "findViewById(...)");
        this.f117576d = (WxRecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.gaz);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f117577e = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.gat);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f117578f = (WeImageView) viewFindViewById3;
        TextView textView = this.f117577e;
        if (textView == null) {
            o.o("moreTv");
            throw null;
        }
        textView.setOnClickListener(new b(this));
        WxRecyclerView wxRecyclerView = this.f117576d;
        if (wxRecyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.Q(0);
        wxRecyclerView.setLayoutManager(linearLayoutManager);
        s sVar = new s() { // from class: com.tencent.mm.plugin.finder.profile.view.FinderFollowMoreView$initView$3
            @Override // c75.s
            public r getItemConvert(int type) {
                return new a();
            }
        };
        ArrayList arrayList = this.f117580h;
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(sVar, arrayList, false);
        this.f117579g = wxRecyclerAdapter;
        wxRecyclerAdapter.f20416o = new c(this);
        WxRecyclerView wxRecyclerView2 = this.f117576d;
        if (wxRecyclerView2 == null) {
            o.o("recyclerView");
            throw null;
        }
        wxRecyclerView2.setAdapter(wxRecyclerAdapter);
        for (int i16 = 0; i16 < 11; i16++) {
            arrayList.add(new x(new FinderContact(), "", new ArrayList()));
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f117579g;
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.notifyDataSetChanged();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFollowMoreView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f117580h = new ArrayList();
        this.f117581i = "";
        ad.b(getContext()).inflate(R.layout.b6o, (ViewGroup) this, true);
    }
}
