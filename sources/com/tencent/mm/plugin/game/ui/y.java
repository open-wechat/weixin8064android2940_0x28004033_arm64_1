package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class y extends LinearLayout implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f133415d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f133416e;

    /* renamed from: f, reason: collision with root package name */
    public int f133417f;

    /* renamed from: g, reason: collision with root package name */
    public String f133418g;

    public y(Context context) {
        super(context);
        this.f133415d = context;
        this.f133416e = (LayoutInflater) context.getSystemService("layout_inflater");
        setOrientation(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameBlockEntranceView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null || !(view.getTag() instanceof vv2.q)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GameBlockEntranceView", "getTag is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameBlockEntranceView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        vv2.q qVar = (vv2.q) view.getTag();
        if (x8.K0(qVar.f386685g)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GameBlockEntranceView", "jumpUrl is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameBlockEntranceView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            com.tencent.mm.game.report.l.f(this.f133415d, 10, 1002, qVar.f386686h, aw2.f.v(this.f133415d, qVar.f386685g, "game_center_mygame_comm", null), this.f133418g, this.f133417f, wv2.a.e(qVar.f386687i));
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameBlockEntranceView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
