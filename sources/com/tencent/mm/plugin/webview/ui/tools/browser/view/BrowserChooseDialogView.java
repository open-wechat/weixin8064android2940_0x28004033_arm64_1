package com.tencent.mm.plugin.webview.ui.tools.browser.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.MaxHeightRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import dk4.a;
import dk4.e;
import dk4.f;
import dk4.h;
import dk4.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import zj4.x;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0016\u0017\u0018B\u001b\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B#\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0011\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0016\u0010\t\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/browser/view/BrowserChooseDialogView;", "Landroid/widget/RelativeLayout;", "Lak4/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setBrowserClickListener", "", "Lzj4/x;", "dataList", "setBrowserList", "", "show", "setShowBrowserSettingEntry", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "dk4/e", "dk4/f", "dk4/g", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class BrowserChooseDialogView extends RelativeLayout {

    /* renamed from: d */
    public TextView f173953d;

    /* renamed from: e */
    public ImageView f173954e;

    /* renamed from: f */
    public ImageView f173955f;

    /* renamed from: g */
    public RecyclerView f173956g;

    /* renamed from: h */
    public int f173957h;

    /* renamed from: i */
    public e f173958i;

    /* renamed from: m */
    public a f173959m;

    /* renamed from: n */
    public ak4.a f173960n;

    /* renamed from: o */
    public boolean f173961o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BrowserChooseDialogView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void setBrowserClickListener(ak4.a aVar) {
        this.f173960n = aVar;
    }

    public final void setBrowserList(List<x> list) {
        e eVar;
        if (list == null || (eVar = this.f173958i) == null) {
            return;
        }
        ArrayList arrayList = eVar.f212175e;
        arrayList.clear();
        arrayList.addAll(list);
    }

    public final void setShowBrowserSettingEntry(boolean z16) {
        if (this.f173961o != z16) {
            this.f173961o = z16;
            m2.j("MicroMsg.BrowserChooseDialogView", "updateBrowserSettingEntry %s", Boolean.valueOf(z16));
            ImageView imageView = this.f173955f;
            if (imageView != null) {
                imageView.setVisibility(this.f173961o ? 0 : 8);
            } else {
                o.o("moreButton");
                throw null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrowserChooseDialogView(Context context, AttributeSet attributeSet, int i16) {
        DisplayMetrics displayMetrics;
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f173961o = true;
        setFitsSystemWindows(true);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bnv, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.ayv);
        o.f(viewFindViewById, "findViewById(...)");
        this.f173953d = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.ayp);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f173954e = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.ays);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f173955f = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.ayy);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f173956g = (RecyclerView) viewFindViewById4;
        TextView textView = this.f173953d;
        if (textView == null) {
            o.o("dialogTitle");
            throw null;
        }
        oj.o0(textView.getPaint(), 0.8f);
        ImageView imageView = this.f173954e;
        if (imageView == null) {
            o.o("closeButton");
            throw null;
        }
        imageView.setOnClickListener(new h(this, viewInflate));
        ImageView imageView2 = this.f173955f;
        if (imageView2 == null) {
            o.o("moreButton");
            throw null;
        }
        imageView2.setOnClickListener(new i(this, viewInflate));
        Resources resources = getResources();
        int iB = (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? is4.a.B(getContext()) : displayMetrics.widthPixels;
        this.f173957h = (iB - (getResources().getDimensionPixelSize(R.dimen.aek) * 4)) / 5;
        m2.j("MicroMsg.BrowserChooseDialogView", "configItemPadding width: %d, mItemPadding: %s", Integer.valueOf(iB), Integer.valueOf(this.f173957h));
        this.f173958i = new e(this, context);
        RecyclerView recyclerView = this.f173956g;
        if (recyclerView == null) {
            o.o("browserRecyclerView");
            throw null;
        }
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new GridLayoutManager(context, 4));
        recyclerView.setAdapter(this.f173958i);
        recyclerView.N(new f(context));
        recyclerView.setOverScrollMode(2);
        recyclerView.setVerticalFadingEdgeEnabled(false);
        recyclerView.setNestedScrollingEnabled(false);
        if (recyclerView instanceof MaxHeightRecyclerView) {
            MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) recyclerView;
            maxHeightRecyclerView.setMaxHeight((((int) ((is4.a.k(context) * 3.0f) / 4.0f)) - maxHeightRecyclerView.getResources().getDimensionPixelSize(R.dimen.dn)) - maxHeightRecyclerView.getResources().getDimensionPixelSize(R.dimen.dn));
        }
        RecyclerView recyclerView2 = this.f173956g;
        if (recyclerView2 == null) {
            o.o("browserRecyclerView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = recyclerView2.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i17 = this.f173957h / 2;
        marginLayoutParams.leftMargin = i17;
        marginLayoutParams.rightMargin = i17;
    }
}
