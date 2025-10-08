package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p64.x1 f164364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LongTextView f164365e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f164366f;

    public u(p64.x1 x1Var, LongTextView longTextView, Context context) {
        this.f164364d = x1Var;
        this.f164365e = longTextView;
        this.f164366f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/LongTextView$2$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f164364d.f325499t = true;
        int i16 = LongTextView.E;
        this.f164365e.a(true);
        f64.o.g(f64.o.f226133a, this.f164366f, 83L, null, null, 0L, 0L, 0L, 0L, null, null, 0L, 2044, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/LongTextView$2$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
