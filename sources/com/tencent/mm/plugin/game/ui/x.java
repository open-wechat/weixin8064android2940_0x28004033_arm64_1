package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class x extends LinearLayout implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f133386d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f133387e;

    /* renamed from: f, reason: collision with root package name */
    public int f133388f;

    /* renamed from: g, reason: collision with root package name */
    public String f133389g;

    public x(Context context) {
        super(context);
        this.f133386d = context;
        this.f133387e = (LayoutInflater) context.getSystemService("layout_inflater");
        setOrientation(1);
    }

    public final void a(ViewGroup viewGroup) {
        View view = (ImageView) this.f133387e.inflate(R.layout.bfo, viewGroup, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.leftMargin = is4.a.b(this.f133386d, 20);
        view.setLayoutParams(marginLayoutParams);
        viewGroup.addView(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameBlockContentView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null || !(view.getTag() instanceof w)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GameBlockContentView", "getTag is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameBlockContentView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        w wVar = (w) view.getTag();
        if (x8.K0(wVar.f133359b)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GameBlockContentView", "jumpUrl is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameBlockContentView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            com.tencent.mm.game.report.l.f(this.f133386d, 10, 1002, wVar.f133358a, aw2.f.v(this.f133386d, wVar.f133359b, "game_center_mygame_comm", null), this.f133389g, this.f133388f, wv2.a.e(wVar.f133360c));
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameBlockContentView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
