package lt1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;
import com.tencent.mm.ui.widget.dialog.t1;
import java.util.LinkedList;
import tw4.u7;

/* loaded from: classes4.dex */
public final class v implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpringLuckyEggActivity f300384a;

    public v(SpringLuckyEggActivity springLuckyEggActivity) {
        this.f300384a = springLuckyEggActivity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            SpringLuckyEggActivity springLuckyEggActivity = this.f300384a;
            int i16 = SpringLuckyEggActivity.f92061o;
            pp.n nVar = (pp.n) springLuckyEggActivity.P6().f300336q.getValue();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18916, ht1.k.f264786e, "", 23, "", "", "", "", "", ht1.k.f264788g, Long.valueOf(nVar != null ? nVar.f329329u : 0L));
            SpringLuckyEggActivity springLuckyEggActivity2 = this.f300384a;
            u7.h(springLuckyEggActivity2, springLuckyEggActivity2.getString(R.string.bsw));
            this.f300384a.finish();
            mt1.a aVar = mt1.a.f306553a;
            String str2 = (String) ((oh5.n) this.f300384a.f92068n).getValue();
            if (str2 == null) {
                return;
            }
            LinkedList linkedList = mt1.a.f306554b;
            synchronized (linkedList) {
                linkedList.add(str2);
            }
            aVar.a();
        }
    }
}
