package bd4;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f14601d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f14602e;

    public r(y yVar, String str) {
        this.f14601d = yVar;
        this.f14602e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager$showFinishCard$3$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y yVar = this.f14601d;
        int i16 = yVar.f14652h;
        long j16 = yVar.f14651g;
        HashMap map = new HashMap();
        map.put("view_id", "voip_banner_after_reject");
        map.put("voip_roomid", Integer.valueOf(i16));
        map.put("voip_roomKey", Long.valueOf(j16));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 26804);
        Intent intent = new Intent();
        intent.putExtra("roomId", yVar.f14652h);
        intent.putExtra("roomKey", yVar.f14651g);
        ym.g.a(intent, a0.class);
        intent.putExtra("chat_from_scene", 9);
        ((kw.o) ((lw.e0) bv4.n0.c(lw.e0.class))).da(this.f14602e, intent);
        de5.c cVar = yVar.f14635w;
        if (cVar != null) {
            cVar.cancel(false);
        }
        y yVar2 = this.f14601d;
        yVar2.f14635w = null;
        z0.c(yVar2, true, false, false, 6, null);
        ie0.a.h(this, "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager$showFinishCard$3$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
