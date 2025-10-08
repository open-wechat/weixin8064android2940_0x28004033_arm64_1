package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class st extends f implements View.OnClickListener {

    /* renamed from: h, reason: collision with root package name */
    public final di5.l f113160h;

    /* renamed from: i, reason: collision with root package name */
    public v72.c f113161i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st(Context context, di5.l onReplayCancelCallBack) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onReplayCancelCallBack, "onReplayCancelCallBack");
        this.f113160h = onReplayCancelCallBack;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.e3x;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.ts8;
        TextView textView = (TextView) q5.b.a(rootView, R.id.ts8);
        if (textView != null) {
            i16 = R.id.ts9;
            TextView textView2 = (TextView) q5.b.a(rootView, R.id.ts9);
            if (textView2 != null) {
                i16 = R.id.ts_;
                LinearLayout linearLayout = (LinearLayout) q5.b.a(rootView, R.id.ts_);
                if (linearLayout != null) {
                    i16 = R.id.tsa;
                    WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.tsa);
                    if (weImageView != null) {
                        i16 = R.id.tse;
                        TextView textView3 = (TextView) q5.b.a(rootView, R.id.tse);
                        if (textView3 != null) {
                            this.f113161i = new v72.c((ConstraintLayout) rootView, textView, textView2, linearLayout, weImageView, textView3);
                            textView.setOnClickListener(this);
                            v72.c cVar = this.f113161i;
                            if (cVar != null) {
                                cVar.f379657c.setOnClickListener(this);
                                return;
                            } else {
                                kotlin.jvm.internal.o.o("uiBinding");
                                throw null;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayCancelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onClick: ");
        sb6.append(view != null ? Integer.valueOf(view.getId()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayCancelWidget", sb6.toString(), null);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.c cVar = this.f113161i;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = cVar.f379656b.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayCancelWidget", "click left btn", null);
            w(false);
        } else {
            v72.c cVar2 = this.f113161i;
            if (cVar2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            int id7 = cVar2.f379657c.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayCancelWidget", "click right btn", null);
                w(true);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayCancelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void w(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayCancelWidget", "onReplayCancel: " + z16, null);
        a();
        this.f113160h.invoke(Boolean.valueOf(z16));
    }
}
