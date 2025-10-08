package com.tencent.mm.plugin.ting.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import d94.e;
import d94.g;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import r05.d;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/ting/view/TingAddToListenEducationDialog;", "Lr05/d;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class TingAddToListenEducationDialog extends d {

    /* renamed from: r, reason: collision with root package name */
    public Context f164850r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f164851s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f164852t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f164853u;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TingAddToListenEducationDialog(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.f164850r = null;
    }

    @Override // r05.d
    public int x() {
        return a.k(getContext()) - a.b(getContext(), 580);
    }

    @Override // r05.d
    public View y() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.bpj, (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // r05.d
    public void z() {
        super.z();
        View view = this.f341335i;
        this.f164851s = view != null ? (TextView) view.findViewById(R.id.obc) : null;
        View view2 = this.f341335i;
        this.f164852t = view2 != null ? (TextView) view2.findViewById(R.id.f41884hq2) : null;
        View view3 = this.f341335i;
        this.f164853u = view3 != null ? (TextView) view3.findViewById(R.id.khs) : null;
        View view4 = this.f341335i;
        ImageView imageView = view4 != null ? (ImageView) view4.findViewById(R.id.q4q) : null;
        if (imageView != null) {
            imageView.setImageResource(!oj.C() ? R.raw.ting_add_listen_education : R.raw.ting_add_listen_education_darkmode);
        }
        Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
        }
        TextView textView = this.f164851s;
        oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
        TextView textView2 = this.f164853u;
        oj.o0(textView2 != null ? textView2.getPaint() : null, 0.8f);
        TextView textView3 = this.f164853u;
        if (textView3 != null) {
            textView3.setOnClickListener(new e(this));
        }
        TextView textView4 = this.f164852t;
        if (textView4 != null) {
            textView4.setOnClickListener(new g(this));
        }
        TextView textView5 = this.f164852t;
        if (textView5 != null) {
            lq1.a.h(textView5, "listen_later_new_user_guide");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TingAddToListenEducationDialog(Context context, AttributeSet attributeSet, int i16) {
        super(context);
        o.g(context, "context");
        this.f164850r = context;
    }
}
