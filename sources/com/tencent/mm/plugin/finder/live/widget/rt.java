package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class rt extends f implements View.OnClickListener {

    /* renamed from: h, reason: collision with root package name */
    public final di5.a f113082h;

    /* renamed from: i, reason: collision with root package name */
    public v72.d f113083i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt(Context context, di5.a onClickReplayCancelCallback) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onClickReplayCancelCallback, "onClickReplayCancelCallback");
        this.f113082h = onClickReplayCancelCallback;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.e3y;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) throws Exception {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.ts7;
        TextView textView = (TextView) q5.b.a(rootView, R.id.ts7);
        if (textView != null) {
            i16 = R.id.tsb;
            MMNeat7extView mMNeat7extView = (MMNeat7extView) q5.b.a(rootView, R.id.tsb);
            if (mMNeat7extView != null) {
                i16 = R.id.tsc;
                FrameLayout frameLayout = (FrameLayout) q5.b.a(rootView, R.id.tsc);
                if (frameLayout != null) {
                    i16 = R.id.tsd;
                    TextView textView2 = (TextView) q5.b.a(rootView, R.id.tsd);
                    if (textView2 != null) {
                        this.f113083i = new v72.d((ConstraintLayout) rootView, textView, mMNeat7extView, frameLayout, textView2);
                        textView.setOnClickListener(this);
                        v72.d dVar = this.f113083i;
                        if (dVar == null) {
                            kotlin.jvm.internal.o.o("uiBinding");
                            throw null;
                        }
                        MMNeat7extView replayCancelTipDesc = dVar.f379671c;
                        kotlin.jvm.internal.o.f(replayCancelTipDesc, "replayCancelTipDesc");
                        CharSequence charSequenceA = replayCancelTipDesc.a();
                        if (charSequenceA == null) {
                            charSequenceA = "";
                        }
                        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(this.f111732d, charSequenceA));
                        d0Var.b(new qt(this), Math.max(0, charSequenceA.length() - 4), charSequenceA.length(), 33);
                        replayCancelTipDesc.b(d0Var);
                        return;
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
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayCancelTipWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onClick: ");
        sb6.append(view != null ? Integer.valueOf(view.getId()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayCancelTipWidget", sb6.toString(), null);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.d dVar = this.f113083i;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = dVar.f379670b.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayCancelTipWidget", "click cancel btn", null);
            com.tencent.mm.plugin.finder.assist.r3.f97037a.a(yc2.q1.f434290g3, null);
            a();
            this.f113082h.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayCancelTipWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        com.tencent.mm.plugin.finder.assist.r3.f97037a.b(yc2.r1.f434425e3);
        super.u();
    }
}
