package com.tencent.mm.plugin.ting.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import j74.f;
import j74.g;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import r05.d;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/ting/base/view/TingBaseHalfDialog;", "Lr05/d;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public abstract class TingBaseHalfDialog extends d {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f164669r = 0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TingBaseHalfDialog(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public abstract int C();

    @Override // r05.d
    public void z() {
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.addFlags(67108864);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setDimAmount(0.5f);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setWindowAnimations(R.style.f49605dq);
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.ddl, (ViewGroup) null, false);
        setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        this.f341333g = viewInflate;
        View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.f40812df2) : null;
        this.f341334h = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnTouchListener(new f(this));
        }
        View view = this.f341333g;
        this.f341336m = view != null ? view.findViewById(R.id.ci6) : null;
        this.f341335i = y();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        View view2 = this.f341336m;
        ViewGroup viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
        if (viewGroup != null) {
            viewGroup.addView(this.f341335i, layoutParams);
        }
        View view3 = this.f341335i;
        if (view3 != null) {
            view3.setMinimumHeight(C());
        }
        View view4 = this.f341336m;
        if (view4 != null) {
            view4.setMinimumHeight(C());
        }
        setCancelable(true);
        this.f341338o = new g(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TingBaseHalfDialog(Context context, AttributeSet attributeSet, int i16) {
        super(context);
        o.g(context, "context");
    }
}
