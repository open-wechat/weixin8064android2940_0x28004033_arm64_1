package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B\u001b\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016B#\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0015\u0010\u0018R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\n\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001b\u0010\r\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001b\u0010\u0010\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderLoadBar;", "Landroid/widget/FrameLayout;", "", "d", "Loh5/g;", "getDefaultProcessLoadingId", "()I", "defaultProcessLoadingId", "e", "getDefaultProcessLoadingColor", "defaultProcessLoadingColor", "f", "getDefaultIconId", "defaultIconId", "g", "getDefaultIconColor", "defaultIconColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/view/xc", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLoadBar extends FrameLayout {

    /* renamed from: d, reason: from kotlin metadata */
    public final oh5.g defaultProcessLoadingId;

    /* renamed from: e, reason: from kotlin metadata */
    public final oh5.g defaultProcessLoadingColor;

    /* renamed from: f, reason: from kotlin metadata */
    public final oh5.g defaultIconId;

    /* renamed from: g, reason: from kotlin metadata */
    public final oh5.g defaultIconColor;

    /* renamed from: h */
    public WeImageView f123469h;

    /* renamed from: i */
    public FinderProcessBar f123470i;

    /* renamed from: m */
    public xc f123471m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLoadBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.defaultProcessLoadingId = oh5.h.a(bd.f123874d);
        this.defaultProcessLoadingColor = oh5.h.a(ad.f123797d);
        this.defaultIconId = oh5.h.a(zc.f125427d);
        this.defaultIconColor = oh5.h.a(yc.f125367d);
        this.f123471m = xc.f125307d;
        a(this, true, null, null, 6, null);
    }

    public static void a(FinderLoadBar finderLoadBar, boolean z16, Integer num, Integer num2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            num = null;
        }
        if ((i16 & 4) != 0) {
            num2 = null;
        }
        StringBuilder sb6 = new StringBuilder("idle cur status=");
        sb6.append(finderLoadBar.f123471m);
        sb6.append(" processBar(");
        FinderProcessBar finderProcessBar = finderLoadBar.f123470i;
        sb6.append(finderProcessBar != null ? finderProcessBar.hashCode() : 0);
        sb6.append("),parent:");
        FinderProcessBar finderProcessBar2 = finderLoadBar.f123470i;
        ViewParent parent = finderProcessBar2 != null ? finderProcessBar2.getParent() : null;
        sb6.append(parent != null ? parent.hashCode() : 0);
        sb6.append("; icon(");
        WeImageView weImageView = finderLoadBar.f123469h;
        sb6.append(weImageView != null ? weImageView.hashCode() : 0);
        sb6.append("),parent:");
        WeImageView weImageView2 = finderLoadBar.f123469h;
        ViewParent parent2 = weImageView2 != null ? weImageView2.getParent() : null;
        sb6.append(parent2 != null ? parent2.hashCode() : 0);
        finderLoadBar.b(sb6.toString());
        xc xcVar = finderLoadBar.f123471m;
        xc xcVar2 = xc.f125308e;
        if (xcVar != xcVar2 || z16) {
            FinderProcessBar finderProcessBar3 = finderLoadBar.f123470i;
            if (finderProcessBar3 != null) {
                finderProcessBar3.e();
            }
            finderLoadBar.removeAllViews();
            WeImageView weImageView3 = finderLoadBar.f123469h;
            if (weImageView3 == null) {
                weImageView3 = new WeImageView(finderLoadBar.getContext());
                weImageView3.s(finderLoadBar.getDefaultIconId(), finderLoadBar.getDefaultIconColor());
            }
            finderLoadBar.f123469h = weImageView3;
            if (num != null) {
                int iIntValue = num.intValue();
                WeImageView weImageView4 = finderLoadBar.f123469h;
                if (weImageView4 != null) {
                    weImageView4.setImageResource(iIntValue);
                }
            }
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                WeImageView weImageView5 = finderLoadBar.f123469h;
                if (weImageView5 != null) {
                    weImageView5.setIconColor(finderLoadBar.getContext().getResources().getColor(iIntValue2, null));
                }
            }
            finderLoadBar.addView(finderLoadBar.f123469h);
            finderLoadBar.f123471m = xcVar2;
        }
    }

    public static void c(FinderLoadBar finderLoadBar, Integer num, Integer num2, int i16, Object obj) throws Resources.NotFoundException {
        if ((i16 & 1) != 0) {
            num = null;
        }
        if ((i16 & 2) != 0) {
            num2 = null;
        }
        StringBuilder sb6 = new StringBuilder("processing cur status=");
        sb6.append(finderLoadBar.f123471m);
        sb6.append(" processBar(");
        FinderProcessBar finderProcessBar = finderLoadBar.f123470i;
        sb6.append(finderProcessBar != null ? finderProcessBar.hashCode() : 0);
        sb6.append("),parent:");
        FinderProcessBar finderProcessBar2 = finderLoadBar.f123470i;
        ViewParent parent = finderProcessBar2 != null ? finderProcessBar2.getParent() : null;
        sb6.append(parent != null ? parent.hashCode() : 0);
        sb6.append("; icon(");
        WeImageView weImageView = finderLoadBar.f123469h;
        sb6.append(weImageView != null ? weImageView.hashCode() : 0);
        sb6.append("),parent:");
        WeImageView weImageView2 = finderLoadBar.f123469h;
        ViewParent parent2 = weImageView2 != null ? weImageView2.getParent() : null;
        sb6.append(parent2 != null ? parent2.hashCode() : 0);
        finderLoadBar.b(sb6.toString());
        xc xcVar = finderLoadBar.f123471m;
        xc xcVar2 = xc.f125309f;
        if (xcVar == xcVar2) {
            return;
        }
        finderLoadBar.removeAllViews();
        FinderProcessBar finderProcessBar3 = finderLoadBar.f123470i;
        if (finderProcessBar3 == null) {
            Context context = finderLoadBar.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            finderProcessBar3 = new FinderProcessBar(context, 0L, 2, null);
            finderProcessBar3.c(finderLoadBar.getDefaultProcessLoadingId(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(finderLoadBar.getDefaultProcessLoadingColor(), null));
        }
        finderLoadBar.f123470i = finderProcessBar3;
        if (num != null || num2 != null) {
            finderProcessBar3.c(num != null ? num.intValue() : finderLoadBar.getDefaultProcessLoadingId(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(num2 != null ? num2.intValue() : finderLoadBar.getDefaultProcessLoadingColor(), null));
        }
        finderLoadBar.addView(finderLoadBar.f123470i);
        FinderProcessBar finderProcessBar4 = finderLoadBar.f123470i;
        if (finderProcessBar4 != null) {
            finderProcessBar4.d();
        }
        finderLoadBar.f123471m = xcVar2;
    }

    private final int getDefaultIconColor() {
        return ((Number) this.defaultIconColor.getValue()).intValue();
    }

    private final int getDefaultIconId() {
        return ((Number) this.defaultIconId.getValue()).intValue();
    }

    private final int getDefaultProcessLoadingColor() {
        return ((Number) this.defaultProcessLoadingColor.getValue()).intValue();
    }

    private final int getDefaultProcessLoadingId() {
        return ((Number) this.defaultProcessLoadingId.getValue()).intValue();
    }

    public final void b(String str) {
        boolean z16;
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLoadBar#" + hashCode(), str, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLoadBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.defaultProcessLoadingId = oh5.h.a(bd.f123874d);
        this.defaultProcessLoadingColor = oh5.h.a(ad.f123797d);
        this.defaultIconId = oh5.h.a(zc.f125427d);
        this.defaultIconColor = oh5.h.a(yc.f125367d);
        this.f123471m = xc.f125307d;
        a(this, true, null, null, 6, null);
    }
}
