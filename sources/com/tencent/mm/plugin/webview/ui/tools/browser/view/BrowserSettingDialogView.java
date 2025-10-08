package com.tencent.mm.plugin.webview.ui.tools.browser.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.MaxHeightRecyclerView;
import com.tencent.mm.ui.oj;
import dk4.a;
import dk4.m;
import dk4.p;
import dk4.q;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;
import zj4.x;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\u001b\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B#\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0013\u001a\u00020\n\u00a2\u0006\u0004\b\u0011\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0016\u0010\t\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/browser/view/BrowserSettingDialogView;", "Landroid/widget/RelativeLayout;", "Lak4/b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setBrowserSettingDialogClickListener", "", "Lzj4/x;", "dataList", "setBrowserList", "", b.INDEX, "setSelectedBrowser", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "dk4/m", "dk4/n", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class BrowserSettingDialogView extends RelativeLayout {

    /* renamed from: d */
    public TextView f173963d;

    /* renamed from: e */
    public TextView f173964e;

    /* renamed from: f */
    public TextView f173965f;

    /* renamed from: g */
    public RecyclerView f173966g;

    /* renamed from: h */
    public m f173967h;

    /* renamed from: i */
    public a f173968i;

    /* renamed from: m */
    public ak4.b f173969m;

    /* renamed from: n */
    public final List f173970n;

    /* renamed from: o */
    public int f173971o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BrowserSettingDialogView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void setBrowserList(List<x> list) {
        if (list == null) {
            return;
        }
        List dataList = this.f173970n;
        ((ArrayList) dataList).clear();
        ((ArrayList) dataList).add(0, new x(2));
        ((ArrayList) dataList).addAll(list);
        m mVar = this.f173967h;
        if (mVar != null) {
            o.g(dataList, "dataList");
            ArrayList arrayList = mVar.f212198e;
            arrayList.clear();
            arrayList.addAll(dataList);
        }
    }

    public final void setBrowserSettingDialogClickListener(ak4.b bVar) {
        this.f173969m = bVar;
    }

    public final void setSelectedBrowser(int i16) {
        if (i16 < 0) {
            this.f173971o = 0;
        } else {
            this.f173971o = i16 + 1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrowserSettingDialogView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f173970n = new ArrayList();
        this.f173971o = -1;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bnx, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.ayv);
        o.f(viewFindViewById, "findViewById(...)");
        this.f173963d = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.ayy);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f173966g = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.ayu);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f173965f = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.ayt);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f173964e = (TextView) viewFindViewById4;
        TextView textView = this.f173963d;
        if (textView == null) {
            o.o("dialogTitle");
            throw null;
        }
        oj.o0(textView.getPaint(), 0.8f);
        this.f173967h = new m(this, context);
        RecyclerView recyclerView = this.f173966g;
        if (recyclerView == null) {
            o.o("browserRecyclerView");
            throw null;
        }
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        recyclerView.setAdapter(this.f173967h);
        recyclerView.setOverScrollMode(2);
        recyclerView.setVerticalFadingEdgeEnabled(false);
        recyclerView.setNestedScrollingEnabled(false);
        i0 i0Var = new i0(context, 1);
        i0Var.h(new dk4.o(recyclerView.getResources().getColor(R.color.k7)));
        recyclerView.N(i0Var);
        if (recyclerView instanceof MaxHeightRecyclerView) {
            MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) recyclerView;
            maxHeightRecyclerView.setMaxHeight((((int) ((is4.a.k(context) * 3.0f) / 4.0f)) - maxHeightRecyclerView.getResources().getDimensionPixelSize(R.dimen.dn)) - maxHeightRecyclerView.getResources().getDimensionPixelSize(R.dimen.by));
        }
        TextView textView2 = this.f173965f;
        if (textView2 == null) {
            o.o("confirmButton");
            throw null;
        }
        textView2.setOnClickListener(new q(this));
        TextView textView3 = this.f173964e;
        if (textView3 != null) {
            textView3.setOnClickListener(new p(this));
        } else {
            o.o("cancelButton");
            throw null;
        }
    }
}
