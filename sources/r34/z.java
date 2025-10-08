package r34;

import android.os.RemoteException;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PInt f341830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PInt f341831e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f341832f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a0 f341833g;

    public z(a0 a0Var, PInt pInt, PInt pInt2, boolean z16) {
        this.f341833g = a0Var;
        this.f341830d = pInt;
        this.f341831e = pInt2;
        this.f341832f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        a0 a0Var = this.f341833g;
        a0Var.f341787r = true;
        try {
            a0Var.f341781i.R3(this.f341830d.value, this.f341831e.value, this.f341832f);
        } catch (RemoteException e16) {
            m2.n("MicroMsg.TalkRoomPlayer", e16, "", new Object[0]);
        }
        a0Var.f341787r = false;
    }
}
