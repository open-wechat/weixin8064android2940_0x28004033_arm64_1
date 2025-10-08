package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class aq implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ bq f97387d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.f0 f97388e;

    /* renamed from: f */
    public final /* synthetic */ RecyclerView f97389f;

    /* renamed from: g */
    public final /* synthetic */ LinearLayout f97390g;

    /* renamed from: h */
    public final /* synthetic */ kotlin.jvm.internal.h0 f97391h;

    public aq(bq bqVar, kotlin.jvm.internal.f0 f0Var, RecyclerView recyclerView, LinearLayout linearLayout, kotlin.jvm.internal.h0 h0Var) {
        this.f97387d = bqVar;
        this.f97388e = f0Var;
        this.f97389f = recyclerView;
        this.f97390g = linearLayout;
        this.f97391h = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderOpenEntranceTipConvert$onCreateViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119301y2).getValue()).p()).intValue();
        if (iIntValue != 0) {
            i16 = 1;
            if (iIntValue != 1 && iIntValue == 2) {
                i16 = 4;
            }
        } else {
            i16 = 3;
        }
        qt.f98699d = i16;
        qt.f98700e = 0;
        bq bqVar = this.f97387d;
        int i17 = this.f97388e.f292775d;
        Context context = this.f97389f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        bqVar.n(iIntValue, i17, context, this.f97390g.getTag(), (String) this.f97391h.f292782d, "");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderOpenEntranceTipConvert$onCreateViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
