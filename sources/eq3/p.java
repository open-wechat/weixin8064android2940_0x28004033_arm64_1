package eq3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class p implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ q f223161d;

    public p(q qVar) {
        this.f223161d = qVar;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        StringBuilder sb6 = new StringBuilder("getlocaion lat %f lng %f hasGetLbsInfo ");
        q qVar = this.f223161d;
        sb6.append(qVar.f223166i);
        m2.j("MicroMsg.ShakeFriendService", sb6.toString(), Float.valueOf(f17), Float.valueOf(f16));
        if (!z16) {
            return true;
        }
        if (qVar.f223167m && qVar.f223162e == -85.0f && qVar.f223163f == -1000.0f) {
            qVar.f223167m = false;
            qVar.f223162e = f17;
            qVar.f223163f = f16;
            qVar.f223165h = (int) d17;
            qVar.f223164g = i16;
            qVar.f223166i = true;
        }
        return false;
    }
}
