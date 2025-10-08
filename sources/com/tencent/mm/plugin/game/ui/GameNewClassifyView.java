package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class GameNewClassifyView extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public int f132512d;

    /* renamed from: e, reason: collision with root package name */
    public LayoutInflater f132513e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f132514f;

    public GameNewClassifyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameNewClassifyView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null || !(view.getTag() instanceof m5)) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameNewClassifyView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m5 m5Var = (m5) view.getTag();
        if (!x8.K0(m5Var.f133033a)) {
            aw2.f.u(getContext(), m5Var.f133033a);
            com.tencent.mm.game.report.l.f(getContext(), 10, TXLiveConstants.PUSH_EVT_ROOM_OUT, m5Var.f133034b, 7, null, this.f132512d, wv2.a.e(m5Var.f133035c));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameNewClassifyView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132513e = (LayoutInflater) getContext().getSystemService("layout_inflater");
        this.f132514f = (LinearLayout) findViewById(R.id.f41615gn0);
    }
}
