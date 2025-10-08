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
public final class x7 extends f implements View.OnClickListener {

    /* renamed from: h, reason: collision with root package name */
    public final di5.l f113622h;

    /* renamed from: i, reason: collision with root package name */
    public v72.e f113623i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(Context context, di5.l onSetAutoReplayGenCallBack) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onSetAutoReplayGenCallBack, "onSetAutoReplayGenCallBack");
        this.f113622h = onSetAutoReplayGenCallBack;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.e3z;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.sef;
        TextView textView = (TextView) q5.b.a(rootView, R.id.sef);
        if (textView != null) {
            i16 = R.id.seg;
            TextView textView2 = (TextView) q5.b.a(rootView, R.id.seg);
            if (textView2 != null) {
                i16 = R.id.seh;
                LinearLayout linearLayout = (LinearLayout) q5.b.a(rootView, R.id.seh);
                if (linearLayout != null) {
                    i16 = R.id.sei;
                    TextView textView3 = (TextView) q5.b.a(rootView, R.id.sei);
                    if (textView3 != null) {
                        i16 = R.id.sek;
                        WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.sek);
                        if (weImageView != null) {
                            i16 = R.id.sel;
                            TextView textView4 = (TextView) q5.b.a(rootView, R.id.sel);
                            if (textView4 != null) {
                                this.f113623i = new v72.e((ConstraintLayout) rootView, textView, textView2, linearLayout, textView3, weImageView, textView4);
                                textView.setOnClickListener(this);
                                v72.e eVar = this.f113623i;
                                if (eVar != null) {
                                    eVar.f379680c.setOnClickListener(this);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAutoReplayGenWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onClick: ");
        sb6.append(view != null ? Integer.valueOf(view.getId()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAutoReplayGenWidget", sb6.toString(), null);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.e eVar = this.f113623i;
        if (eVar == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = eVar.f379679b.getId();
        com.tencent.mm.plugin.finder.assist.r3 r3Var = com.tencent.mm.plugin.finder.assist.r3.f97037a;
        if (numValueOf != null && numValueOf.intValue() == id6) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAutoReplayGenWidget", "click left btn", null);
            r3Var.a(yc2.q1.f434284e3, null);
            w(false);
        } else {
            v72.e eVar2 = this.f113623i;
            if (eVar2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            int id7 = eVar2.f379680c.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAutoReplayGenWidget", "click right btn", null);
                r3Var.a(yc2.q1.f434287f3, null);
                w(true);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAutoReplayGenWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("FINDER_LIVE_MMKV");
        if (r4VarH != null) {
            r4VarH.putBoolean("HAS_SHOW_AUTO_GEN_REPLAY_ID", true);
        }
        com.tencent.mm.plugin.finder.assist.r3.f97037a.b(yc2.r1.f434422d3);
        super.u();
    }

    public final void w(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAutoReplayGenWidget", "onSetAutoReplayGen: " + z16, null);
        a();
        this.f113622h.invoke(Boolean.valueOf(z16));
    }
}
