package u34;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes11.dex */
public class x implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f369698d;

    public x(f0 f0Var) {
        this.f369698d = f0Var;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m2.j("MicroMsg.TalkRoomServer", "onServiceConnected ", null);
        f0 f0Var = this.f369698d;
        if (iBinder == null) {
            f0Var.f369612x.b("enterTalkRoom bindServie or protocalInit failed", 3, -1);
            return;
        }
        int i16 = r34.b.f341795d;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.mm.plugin.talkroom.component.IEngine_AIDL");
        f0Var.f369606r = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof r34.c)) ? new r34.a(iBinder) : (r34.c) iInterfaceQueryLocalInterface;
        if (f0Var.f369597f >= 2) {
            new q3(Looper.getMainLooper()).post(new w(this));
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        m2.j("MicroMsg.TalkRoomServer", "onServiceDisconnected ", null);
    }
}
