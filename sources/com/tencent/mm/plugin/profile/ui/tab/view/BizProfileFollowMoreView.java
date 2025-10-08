package com.tencent.mm.plugin.profile.ui.tab.view;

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
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import di5.l;
import gi5.d;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import ki5.v;
import kotlin.Metadata;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.u;
import ng3.a;
import ng3.b;
import ng3.c;
import ng3.e;
import ng3.f;
import ng3.g;
import ng3.j;
import ng3.k;
import ng3.m;
import r75.a0;
import xt.h;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002$%B\u0019\b\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\b \u0010!B!\b\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010\"\u001a\u00020\u0004\u00a2\u0006\u0004\b \u0010#R.\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR/\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R/\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00048B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/view/BizProfileFollowMoreView;", "Landroid/widget/LinearLayout;", "", "Lkotlin/Function1;", "", "Loh5/f0;", "p", "Ldi5/l;", "getClickReporter", "()Ldi5/l;", "setClickReporter", "(Ldi5/l;)V", "clickReporter", "", "<set-?>", "r", "Lgi5/d;", "getMoreUrl", "()Ljava/lang/String;", "setMoreUrl", "(Ljava/lang/String;)V", "moreUrl", "s", "getFocusBtnWidth", "()Ljava/lang/Integer;", "setFocusBtnWidth", "(Ljava/lang/Integer;)V", "focusBtnWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ng3/a", "ng3/b", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class BizProfileFollowMoreView extends LinearLayout implements a0 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ v[] f145420t = {i0.d(new u(BizProfileFollowMoreView.class, "moreUrl", "getMoreUrl()Ljava/lang/String;", 0)), i0.d(new u(BizProfileFollowMoreView.class, "focusBtnWidth", "getFocusBtnWidth()Ljava/lang/Integer;", 0))};

    /* renamed from: d, reason: collision with root package name */
    public WxRecyclerView f145421d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f145422e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f145423f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageView f145424g;

    /* renamed from: h, reason: collision with root package name */
    public MMProcessBar f145425h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f145426i;

    /* renamed from: m, reason: collision with root package name */
    public WxRecyclerAdapter f145427m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f145428n;

    /* renamed from: o, reason: collision with root package name */
    public String f145429o;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public l clickReporter;

    /* renamed from: q, reason: collision with root package name */
    public b f145431q;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public final d moreUrl;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public final d focusBtnWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BizProfileFollowMoreView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f145428n = new ArrayList();
        this.clickReporter = c.f311150d;
        this.moreUrl = new j(null, this);
        this.focusBtnWidth = new k(108, this);
        ad.b(getContext()).inflate(R.layout.f44786a13, (ViewGroup) this, true);
    }

    private final Integer getFocusBtnWidth() {
        return (Integer) this.focusBtnWidth.a(this, f145420t[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getMoreUrl() {
        return (String) this.moreUrl.a(this, f145420t[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFocusBtnWidth(Integer num) {
        ((gi5.b) this.focusBtnWidth).d(this, f145420t[1], num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMoreUrl(String str) {
        ((gi5.b) this.moreUrl).d(this, f145420t[0], str);
    }

    public final l getClickReporter() {
        return this.clickReporter;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        String str = this.f145429o;
        if (str == null) {
            Set set = h.f427540a;
            return;
        }
        Set set2 = h.f427540a;
        if (set2 != null) {
            ((HashSet) set2).remove(str);
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.akd);
        o.f(viewFindViewById, "findViewById(...)");
        this.f145421d = (WxRecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.akc);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f145422e = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ake);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f145423f = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ak6);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f145424g = (WeImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.aka);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f145425h = (MMProcessBar) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.akb);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f145426i = (TextView) viewFindViewById6;
        WxRecyclerView wxRecyclerView = this.f145421d;
        if (wxRecyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.Q(0);
        wxRecyclerView.setLayoutManager(linearLayoutManager);
        WxRecyclerView wxRecyclerView2 = this.f145421d;
        if (wxRecyclerView2 == null) {
            o.o("recyclerView");
            throw null;
        }
        wxRecyclerView2.N(new e(this));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.plugin.profile.ui.tab.view.BizProfileFollowMoreView$initView$3
            @Override // c75.s
            public r getItemConvert(int type) {
                return new a();
            }
        }, this.f145428n, false);
        this.f145427m = wxRecyclerAdapter;
        wxRecyclerAdapter.f20416o = new f(this);
        WxRecyclerView wxRecyclerView3 = this.f145421d;
        if (wxRecyclerView3 == null) {
            o.o("recyclerView");
            throw null;
        }
        wxRecyclerView3.setAdapter(wxRecyclerAdapter);
        TextView textView = this.f145423f;
        if (textView != null) {
            textView.setOnClickListener(new g(this));
        } else {
            o.o("moreTv");
            throw null;
        }
    }

    public final void setClickReporter(l lVar) {
        o.g(lVar, "<set-?>");
        this.clickReporter = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BizProfileFollowMoreView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f145428n = new ArrayList();
        this.clickReporter = c.f311150d;
        this.moreUrl = new ng3.l(null, this);
        this.focusBtnWidth = new m(108, this);
        ad.b(getContext()).inflate(R.layout.f44786a13, (ViewGroup) this, true);
    }
}
