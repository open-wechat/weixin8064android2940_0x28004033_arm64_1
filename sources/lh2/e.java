package lh2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.pv3;

/* loaded from: classes9.dex */
public final class e implements rw4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f298131a;

    public e(h hVar) {
        this.f298131a = hVar;
    }

    @Override // rw4.e
    public int a() {
        return this.f298131a.getCount();
    }

    @Override // rw4.e
    public String b(int i16) {
        if (i16 >= 0) {
            h hVar = this.f298131a;
            if (i16 < hVar.getCount()) {
                pv3 pv3Var = (pv3) ((LinkedList) hVar.f298142g.f115161p).get(i16);
                if (pv3Var != null) {
                    return pv3Var.f407688d;
                }
                return null;
            }
        }
        m2.e("NearbyPersonUIC", "pos is invalid", null);
        return null;
    }
}
