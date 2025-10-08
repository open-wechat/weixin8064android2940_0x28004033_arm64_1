package fd3;

import com.tencent.mm.booter.notification.h0;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import nt0.n8;
import nt0.w7;

/* loaded from: classes9.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f227930d;

    /* renamed from: e */
    public final /* synthetic */ boolean f227931e;

    /* renamed from: f */
    public final /* synthetic */ int f227932f;

    /* renamed from: g */
    public final /* synthetic */ Map f227933g;

    /* renamed from: h */
    public final /* synthetic */ g f227934h;

    public f(g gVar, int i16, boolean z16, int i17, Map map) {
        this.f227934h = gVar;
        this.f227930d = i16;
        this.f227931e = z16;
        this.f227932f = i17;
        this.f227933g = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f227930d;
        if (i16 >= 0) {
            ((x) n8.f()).getClass();
            h0.d(i16);
        }
        int i17 = this.f227932f;
        boolean z16 = this.f227931e;
        if (!z16) {
            w7 w7VarF = n8.f();
            String str = this.f227934h.f227935d;
            ((x) w7VarF).getClass();
            h0.e(str, i17);
        }
        m2.j("MicroMsg.NotificationObserver", "NotificationObserver refresh total badge count: %d, and talker badge count: %d, talker is mute: %b", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16));
        ot4.d.f322362a.a(new e(this), "NotificationObserver", false);
    }
}
