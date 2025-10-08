package lt1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;
import tw4.u7;

/* loaded from: classes4.dex */
public final class k implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ SpringLuckyEggActivity f300355d;

    public k(SpringLuckyEggActivity springLuckyEggActivity) {
        this.f300355d = springLuckyEggActivity;
    }

    @Override // androidx.lifecycle.k0
    public final void onChanged(Object obj) {
        jt1.a aVar = (jt1.a) obj;
        if (aVar != null) {
            int iOrdinal = aVar.ordinal();
            SpringLuckyEggActivity springLuckyEggActivity = this.f300355d;
            if (iOrdinal == 0) {
                u7.h(springLuckyEggActivity.getContext(), springLuckyEggActivity.getContext().getResources().getString(R.string.jjs));
            } else if (iOrdinal == 1) {
                u7.g(springLuckyEggActivity.getContext(), springLuckyEggActivity.getContext().getResources().getString(R.string.jjr));
            } else if (iOrdinal == 2) {
                u7.g(springLuckyEggActivity.getContext(), springLuckyEggActivity.getContext().getResources().getString(R.string.jjq));
            } else if (iOrdinal == 3) {
                u7.g(springLuckyEggActivity.getContext(), springLuckyEggActivity.getContext().getResources().getString(R.string.jjr));
            }
            int i16 = SpringLuckyEggActivity.f92061o;
            springLuckyEggActivity.P6().f300332m.setValue(null);
        }
    }
}
