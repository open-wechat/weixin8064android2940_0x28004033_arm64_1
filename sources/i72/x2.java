package i72;

import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import qb2.h4;
import tw4.u7;
import zd2.d4;

/* loaded from: classes3.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h4 f267998d;

    /* renamed from: e */
    public final /* synthetic */ y2 f267999e;

    /* renamed from: f */
    public final /* synthetic */ d4 f268000f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(h4 h4Var, y2 y2Var, d4 d4Var) {
        super(0);
        this.f267998d = h4Var;
        this.f267999e = y2Var;
        this.f268000f = d4Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f267998d.f334440g;
        y2 y2Var = this.f267999e;
        if (i16 != 1) {
            if (i16 == 2) {
                ArrayList arrayList = ki0.v.f289678a.f289679a;
                kotlin.jvm.internal.o.f(arrayList, "getRemoteUserConfigList(...)");
                Iterator it = arrayList.iterator();
                int i17 = 0;
                int i18 = 0;
                while (it.hasNext()) {
                    if (((zd2.p2) this.f268000f.business(zd2.p2.class)).Q3(((ki0.t) it.next()).f289677n)) {
                        i17++;
                    } else {
                        i18++;
                    }
                }
                if (i17 == 0 || i18 == 0) {
                    u7.m(y2Var.B3(), y2Var.B3().getResources().getString(R.string.lzz));
                }
            }
        } else if (ki0.v.f289678a.f289679a.size() == 0) {
            u7.m(y2Var.B3(), y2Var.B3().getResources().getString(R.string.lzx));
        }
        return oh5.f0.f319900a;
    }
}
