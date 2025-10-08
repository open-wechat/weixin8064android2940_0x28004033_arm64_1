package com.tencent.mm.live.core.debug;

import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oi0.a;
import oi0.b;
import oi0.c;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/live/core/debug/LiveDebugView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class LiveDebugView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f64573d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f64574e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveDebugView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bqt, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.i9s);
        o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f64573d = textView;
        View viewFindViewById2 = viewInflate.findViewById(R.id.i9r);
        o.f(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.f64574e = textView2;
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        textView2.setMovementMethod(ScrollingMovementMethod.getInstance());
        ((Button) viewInflate.findViewById(R.id.f40651cr1)).setOnClickListener(new a(this));
        ((Button) viewInflate.findViewById(R.id.cqz)).setOnClickListener(new b(this, context));
        ((Button) viewInflate.findViewById(R.id.f40650cr0)).setOnClickListener(new c(this, context));
    }
}
