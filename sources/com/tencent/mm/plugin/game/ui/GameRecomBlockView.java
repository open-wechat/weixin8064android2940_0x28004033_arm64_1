package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class GameRecomBlockView extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f132523d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f132524e;

    /* renamed from: f, reason: collision with root package name */
    public int f132525f;

    /* renamed from: g, reason: collision with root package name */
    public final ViewGroup f132526g;

    public GameRecomBlockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(1);
        this.f132523d = context;
        this.f132524e = (LayoutInflater) getContext().getSystemService("layout_inflater");
        this.f132526g = this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameRecomBlockView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null || !(view.getTag() instanceof o5)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GameRecomBlockView", "getTag is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameRecomBlockView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        o5 o5Var = (o5) view.getTag();
        if (x8.K0(o5Var.f133244c)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GameRecomBlockView", "jumpUrl is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameRecomBlockView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            com.tencent.mm.game.report.l.f(this.f132523d, 10, TXLiveConstants.PUSH_EVT_ROOM_NEED_REENTER, o5Var.f133243b, aw2.f.v(this.f132523d, o5Var.f133244c, o5Var.f133246e, null), o5Var.f133242a, this.f132525f, wv2.a.e(o5Var.f133245d));
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameRecomBlockView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameRecomBlockView", "initView finished", null);
    }
}
