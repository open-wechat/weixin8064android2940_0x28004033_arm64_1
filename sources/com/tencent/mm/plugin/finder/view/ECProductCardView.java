package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.dd0;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010'\u001a\u00020&\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u00a2\u0006\u0004\b*\u0010+B#\b\u0016\u0012\u0006\u0010'\u001a\u00020&\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\u0006\u0010-\u001a\u00020,\u00a2\u0006\u0004\b*\u0010.J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002R\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001c\u001a\u00020\u00108BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u001b\u0010\u0013R\u001b\u0010\u001f\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u001e\u0010\u000eR\u001b\u0010\"\u001a\u00020\u00108BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\f\u001a\u0004\b!\u0010\u0013R\u001b\u0010%\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\f\u001a\u0004\b$\u0010\u000e\u00a8\u0006/"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/ECProductCardView;", "Landroid/widget/FrameLayout;", "Lwq4/dd0;", "productInfo", "Loh5/f0;", "setProductImg", "setProductTitle", "setProductPrice", "setProductSourceInfo", "setShowBoxItems", "Landroid/widget/ImageView;", "d", "Loh5/g;", "getProductImg", "()Landroid/widget/ImageView;", "productImg", "Landroid/widget/TextView;", "e", "getTitle", "()Landroid/widget/TextView;", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "Landroid/view/ViewGroup;", "f", "getShowBoxContainer", "()Landroid/view/ViewGroup;", "showBoxContainer", "g", "getProductPrice", "productPrice", "h", "getProductSourceIv", "productSourceIv", "i", "getProductSourceTv", "productSourceTv", "m", "getProductSourcePlatformLogo", "productSourcePlatformLogo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ECProductCardView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final oh5.g productImg;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final oh5.g title;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final oh5.g showBoxContainer;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final oh5.g productPrice;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final oh5.g productSourceIv;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final oh5.g productSourceTv;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final oh5.g productSourcePlatformLogo;

    /* renamed from: n, reason: collision with root package name */
    public final LifecycleScope f123064n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECProductCardView(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        String str = "ECProductCardView";
        LayoutInflater.from(getContext()).inflate(R.layout.e1o, (ViewGroup) this, true);
        this.productImg = oh5.h.a(new x0(this));
        this.title = oh5.h.a(new e1(this));
        this.showBoxContainer = oh5.h.a(new d1(this));
        this.productPrice = oh5.h.a(new y0(this));
        this.productSourceIv = oh5.h.a(new z0(this));
        this.productSourceTv = oh5.h.a(new b1(this));
        this.productSourcePlatformLogo = oh5.h.a(new a1(this));
        Object context2 = getContext();
        this.f123064n = new LifecycleScope(str, context2 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context2 : null, 0, 4, null);
    }

    private final ImageView getProductImg() {
        Object value = this.productImg.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    private final TextView getProductPrice() {
        Object value = this.productPrice.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    private final ImageView getProductSourceIv() {
        Object value = this.productSourceIv.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    private final ImageView getProductSourcePlatformLogo() {
        Object value = this.productSourcePlatformLogo.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    private final TextView getProductSourceTv() {
        Object value = this.productSourceTv.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewGroup getShowBoxContainer() {
        Object value = this.showBoxContainer.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    private final TextView getTitle() {
        Object value = this.title.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    private final void setProductImg(dd0 dd0Var) {
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarF = p1Var.f();
        LinkedList list = dd0Var.getList(2);
        kotlin.jvm.internal.o.f(list, "getImg_urls(...)");
        dVarF.c(new oe2.z3((String) ph5.n0.X(list), f40.f119622f), getProductImg(), p1Var.h(oe2.o1.f319040v));
    }

    private final void setProductPrice(dd0 dd0Var) {
        j42.n.b(getProductPrice(), false);
        getProductPrice().setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eef, ((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).sa(dd0Var.getInteger(5))));
    }

    private final void setProductSourceInfo(dd0 dd0Var) {
        String string = dd0Var.getString(37);
        boolean z16 = true;
        boolean z17 = string == null || string.length() == 0;
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (z17) {
            getProductSourceIv().setVisibility(8);
        } else {
            p1Var.f().c(new oe2.z3(dd0Var.getString(37), f40.f119622f), getProductSourceIv(), p1Var.h(oe2.o1.f319040v));
            getProductSourceIv().setVisibility(0);
        }
        String string2 = dd0Var.getString(38);
        if (string2 != null && string2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            getProductSourcePlatformLogo().setVisibility(8);
        } else {
            p1Var.f().c(new oe2.z3(dd0Var.getString(38), f40.f119622f), getProductSourcePlatformLogo(), p1Var.h(oe2.o1.f319040v));
            getProductSourcePlatformLogo().setVisibility(0);
        }
        getProductSourceTv().setText(dd0Var.getString(7));
    }

    private final void setProductTitle(dd0 dd0Var) {
        getTitle().setText(dd0Var.getString(1));
    }

    private final void setShowBoxItems(dd0 dd0Var) {
        us4.i.c(this.f123064n, null, new c1(this, dd0Var, null), 1, null);
    }

    public final void b(dd0 productInfo) {
        kotlin.jvm.internal.o.g(productInfo, "productInfo");
        setProductImg(productInfo);
        setProductTitle(productInfo);
        setProductPrice(productInfo);
        setProductSourceInfo(productInfo);
        setShowBoxItems(productInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECProductCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        String str = "ECProductCardView";
        LayoutInflater.from(getContext()).inflate(R.layout.e1o, (ViewGroup) this, true);
        this.productImg = oh5.h.a(new x0(this));
        this.title = oh5.h.a(new e1(this));
        this.showBoxContainer = oh5.h.a(new d1(this));
        this.productPrice = oh5.h.a(new y0(this));
        this.productSourceIv = oh5.h.a(new z0(this));
        this.productSourceTv = oh5.h.a(new b1(this));
        this.productSourcePlatformLogo = oh5.h.a(new a1(this));
        Object context2 = getContext();
        this.f123064n = new LifecycleScope(str, context2 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context2 : null, 0, 4, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECProductCardView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        String str = "ECProductCardView";
        LayoutInflater.from(getContext()).inflate(R.layout.e1o, (ViewGroup) this, true);
        this.productImg = oh5.h.a(new x0(this));
        this.title = oh5.h.a(new e1(this));
        this.showBoxContainer = oh5.h.a(new d1(this));
        this.productPrice = oh5.h.a(new y0(this));
        this.productSourceIv = oh5.h.a(new z0(this));
        this.productSourceTv = oh5.h.a(new b1(this));
        this.productSourcePlatformLogo = oh5.h.a(new a1(this));
        Object context2 = getContext();
        this.f123064n = new LifecycleScope(str, context2 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context2 : null, 0, 4, null);
    }
}
