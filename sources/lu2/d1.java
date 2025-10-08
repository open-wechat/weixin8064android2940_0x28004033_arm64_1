package lu2;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.a3;
import tw4.u7;

/* loaded from: classes2.dex */
public final class d1 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f300631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f300632e;

    public d1(String str, String str2) {
        this.f300631d = str;
        this.f300632e = str2;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            e1.f300638a.put(new oh5.l(this.f300631d, this.f300632e), Long.valueOf(System.currentTimeMillis()));
            return 0;
        }
        u7.g(a3.f181960a, str);
        return 0;
    }
}
