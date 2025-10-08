package g02;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class a1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f234559d;

    public a1(x0 x0Var) {
        this.f234559d = x0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        try {
            x0.a(this.f234559d);
        } catch (Exception e16) {
            m2.n("MicroMsg.Fav.FavSendService", e16, "", new Object[0]);
        }
        return false;
    }

    public String toString() {
        return super.toString() + "|scenePusher";
    }
}
