package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LongTextView f164323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p64.x1 f164324e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f164325f;

    public t(LongTextView longTextView, p64.x1 x1Var, Context context) {
        this.f164323d = longTextView;
        this.f164324e = x1Var;
        this.f164325f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/LongTextView$2$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = LongTextView.E;
        LongTextView longTextView = this.f164323d;
        if (!longTextView.b(true)) {
            ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/LongTextView$2$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f164324e.f325499t = true;
        k3 suffixOnClickListener = longTextView.getSuffixOnClickListener();
        if (suffixOnClickListener != null) {
            ((r54.g0) suffixOnClickListener).f342520a.U();
        }
        f64.o.g(f64.o.f226133a, this.f164325f, 81L, null, null, 0L, 0L, 0L, 0L, null, null, 0L, 2044, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/LongTextView$2$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
