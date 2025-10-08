package com.tencent.mm.plugin.multitalk.ui.widget.avatar_view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.t;
import com.tencent.mm.ui.gk;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import l83.j0;
import l83.k0;
import oh5.g;
import oh5.h;
import oh5.n;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013R#\u0010\b\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R#\u0010\r\u001a\n \u0003*\u0004\u0018\u00010\t0\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/multitalk/ui/widget/avatar_view/MultitalkStatusIconLayout;", "Landroid/widget/FrameLayout;", "Landroid/view/View;", "kotlin.jvm.PlatformType", "d", "Loh5/g;", "getIconBg", "()Landroid/view/View;", "iconBg", "Landroid/widget/ImageView;", "e", "getIcon", "()Landroid/widget/ImageView;", "icon", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-multitalk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MultitalkStatusIconLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g iconBg;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g icon;

    public /* synthetic */ MultitalkStatusIconLayout(Context context, AttributeSet attributeSet, int i16, i iVar) {
        this(context, (i16 & 2) != 0 ? null : attributeSet);
    }

    private final ImageView getIcon() {
        return (ImageView) ((n) this.icon).getValue();
    }

    private final View getIconBg() {
        return (View) ((n) this.iconBg).getValue();
    }

    public final void a(t memberInfo) {
        o.g(memberInfo, "memberInfo");
        setVisibility(0);
        if (!memberInfo.f141492f) {
            setVisibility(8);
        } else {
            getIcon().setVisibility(8);
            getIconBg().setBackgroundResource(R.raw.multitalk_network_mark);
        }
    }

    public final void b(t memberInfo) {
        o.g(memberInfo, "memberInfo");
        setVisibility(0);
        if (memberInfo.a()) {
            getIconBg().setBackground(gk.e(getContext(), R.drawable.aqf, getContext().getResources().getColor(R.color.f35336g)));
            getIcon().setVisibility(0);
            getIcon().setImageDrawable(gk.e(getContext(), R.raw.icons_filled_board, getContext().getResources().getColor(R.color.f35393an)));
        } else if (memberInfo.f141493g) {
            getIconBg().setBackground(gk.e(getContext(), R.drawable.aqf, getContext().getResources().getColor(R.color.f35393an)));
            getIcon().setVisibility(0);
            getIcon().setImageDrawable(gk.e(getContext(), R.raw.icon_filled_mike_off, -65536));
        } else if (!memberInfo.f141491e) {
            setVisibility(8);
        } else {
            getIcon().setVisibility(8);
            getIconBg().setBackgroundResource(R.drawable.cbq);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultitalkStatusIconLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.f45327c30, (ViewGroup) this, true);
        this.iconBg = h.a(new k0(this));
        this.icon = h.a(new j0(this));
    }
}
