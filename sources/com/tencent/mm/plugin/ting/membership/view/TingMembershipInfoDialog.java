package com.tencent.mm.plugin.ting.membership.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.base.view.TingBaseHalfDialog;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import u3.j;
import w74.a;
import w74.b;
import w74.c;
import w74.d;
import w74.e;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/ting/membership/view/TingMembershipInfoDialog;", "Lcom/tencent/mm/plugin/ting/base/view/TingBaseHalfDialog;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class TingMembershipInfoDialog extends TingBaseHalfDialog {
    public b A;

    /* renamed from: s, reason: collision with root package name */
    public Context f164722s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f164723t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f164724u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f164725v;

    /* renamed from: w, reason: collision with root package name */
    public WeImageView f164726w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f164727x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f164728y;

    /* renamed from: z, reason: collision with root package name */
    public ImageView f164729z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TingMembershipInfoDialog(Context context, AttributeSet attributeSet, int i16) {
        super(context, null);
        o.g(context, "context");
        this.f164722s = context;
    }

    @Override // com.tencent.mm.plugin.ting.base.view.TingBaseHalfDialog
    public int C() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.f36524d5);
    }

    public final void D(b bVar) {
        TextView textView;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        if (bVar == null) {
            return;
        }
        TextView textView2 = this.f164724u;
        if (textView2 != null) {
            textView2.setText(bVar.f389591a);
        }
        TextView textView3 = this.f164725v;
        if (textView3 != null) {
            textView3.setText(bVar.f389592b);
        }
        TextView textView4 = this.f164727x;
        if (textView4 != null) {
            textView4.setText(bVar.f389593c);
        }
        a aVar = bVar.f389594d;
        if (aVar == a.f389588d) {
            TextView textView5 = this.f164727x;
            if (textView5 != null) {
                textView5.setBackgroundResource(R.drawable.f37860jk);
                textView5.setTextColor(j.b(textView5.getContext(), R.color.f35675io));
            }
        } else if (aVar == a.f389589e && (textView = this.f164727x) != null) {
            textView.setBackgroundResource(R.drawable.f37871jy);
            textView.setTextColor(j.b(textView.getContext(), R.color.aax));
        }
        TextView textView6 = this.f164727x;
        if (textView6 != null) {
            if (textView6 == null || (layoutParams = textView6.getLayoutParams()) == null) {
                layoutParams = null;
            } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = bVar.f389597g;
            }
            textView6.setLayoutParams(layoutParams);
        }
        TextView textView7 = this.f164728y;
        if (textView7 != null) {
            textView7.setVisibility(bVar.f389598h ? 0 : 8);
        }
        TextView textView8 = this.f164728y;
        if (textView8 != null) {
            textView8.setText(bVar.f389599i);
        }
        if (this.f164723t != null) {
            ImageView imageView = bVar.f389601k;
            if (o.b(this.f164729z, imageView)) {
                return;
            }
            ImageView imageView2 = this.f164729z;
            if (imageView2 != null && (viewGroup = this.f164723t) != null) {
                viewGroup.removeView(imageView2);
            }
            if (imageView != null) {
                ViewParent parent = imageView.getParent();
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(imageView);
                }
                this.f164729z = imageView;
                ViewGroup viewGroup3 = this.f164723t;
                if (viewGroup3 != null) {
                    viewGroup3.addView(imageView, 1);
                }
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    @Override // r05.d
    public View y() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.dcu, (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // com.tencent.mm.plugin.ting.base.view.TingBaseHalfDialog, r05.d
    public void z() {
        super.z();
        View view = this.f341335i;
        this.f164723t = view != null ? (ViewGroup) view.findViewById(R.id.cg7) : null;
        View view2 = this.f341335i;
        this.f164724u = view2 != null ? (TextView) view2.findViewById(R.id.obc) : null;
        View view3 = this.f341335i;
        this.f164725v = view3 != null ? (TextView) view3.findViewById(R.id.f40666cu2) : null;
        View view4 = this.f341335i;
        this.f164726w = view4 != null ? (WeImageView) view4.findViewById(R.id.bz6) : null;
        View view5 = this.f341335i;
        this.f164727x = view5 != null ? (TextView) view5.findViewById(R.id.khs) : null;
        View view6 = this.f341335i;
        this.f164728y = view6 != null ? (TextView) view6.findViewById(R.id.q1n) : null;
        TextView textView = this.f164724u;
        oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
        TextView textView2 = this.f164727x;
        if (textView2 != null) {
            textView2.setOnClickListener(new c(this));
        }
        WeImageView weImageView = this.f164726w;
        if (weImageView != null) {
            weImageView.setOnClickListener(new d(this));
        }
        TextView textView3 = this.f164728y;
        if (textView3 != null) {
            textView3.setOnClickListener(new e(this));
        }
        D(this.A);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TingMembershipInfoDialog(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
