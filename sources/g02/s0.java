package g02;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class s0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ p0 f234677d;

    public s0(p0 p0Var) {
        this.f234677d = p0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        try {
            p0.a(this.f234677d);
        } catch (Exception e16) {
            m2.n("MicroMsg.Fav.FavModService", e16, "", new Object[0]);
        }
        return false;
    }

    public String toString() {
        return super.toString() + "|scenePusher";
    }
}
