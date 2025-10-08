package ud;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class o implements q {
    @Override // ud.q
    public String a() {
        StringBuilder sb6 = new StringBuilder("SessionId@");
        sb6.append(hashCode());
        sb6.append("#");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        return sb6.toString();
    }
}
