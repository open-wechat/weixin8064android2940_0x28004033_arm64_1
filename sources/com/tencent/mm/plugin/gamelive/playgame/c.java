package com.tencent.mm.plugin.gamelive.playgame;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import c75.r;
import c75.s;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.d2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class c extends d2 {

    /* renamed from: f, reason: collision with root package name */
    public final e f133632f;

    /* renamed from: h, reason: collision with root package name */
    public int f133634h;

    /* renamed from: e, reason: collision with root package name */
    public View f133631e = null;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f133633g = new ArrayList();

    public c(e eVar) {
        this.f133632f = eVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public View a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f44137f5, (ViewGroup) null, false);
        this.f133631e = viewInflate;
        viewInflate.findViewById(R.id.krl).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.gamelive.playgame.c$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar = this.f133635d;
                cVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameConditionChoosePage", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cVar, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameConditionChoosePage", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cVar, array2);
                cVar.d();
                ie0.a.h(cVar, "com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameConditionChoosePage", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(cVar, "com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameConditionChoosePage", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        WxRecyclerView wxRecyclerView = (WxRecyclerView) this.f133631e.findViewById(R.id.krm);
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.plugin.gamelive.playgame.GameLivePlayGameConditionChoosePage$1
            @Override // c75.s
            public r getItemConvert(int i16) {
                return new g(this.this$0);
            }
        }, this.f133633g, false);
        wxRecyclerAdapter.f20416o = new d(this);
        wxRecyclerView.setAdapter(wxRecyclerAdapter);
        return this.f133631e;
    }
}
