package ia1;

import android.net.Network;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;

/* loaded from: classes8.dex */
public final class d1 implements p1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f268726a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f268727b;

    public d1(c1 c1Var, int i16) {
        this.f268726a = c1Var;
        this.f268727b = i16;
    }

    @Override // ia1.p1
    public final void a(Network network) throws IllegalAccessException, IOException, IllegalArgumentException {
        FileDescriptor fileDescriptor;
        boolean z16 = false;
        c1 c1Var = this.f268726a;
        if (network == null) {
            m2.j("MicroMsg.BindSocketToNetworkLogic", "bindSocketToWifi, network is null", null);
            ((u51.l) c1Var).a(false);
            return;
        }
        StringBuilder sb6 = new StringBuilder("bindSocketToNetwork, socketFd: ");
        int i16 = this.f268727b;
        sb6.append(i16);
        sb6.append(", network: ");
        sb6.append(network);
        m2.j("MicroMsg.BindSocketToNetworkLogic", sb6.toString(), null);
        z0 z0Var = z0.f268902b;
        z0Var.getClass();
        ((b1) z0Var.f268903a).getClass();
        Field field = (Field) ((oh5.n) b1.f268723b).getValue();
        if (field != null) {
            try {
                fileDescriptor = new FileDescriptor();
                field.setInt(fileDescriptor, i16);
            } catch (Exception e16) {
                m2.e("MicroMsg.BindSocketToNetworkApi23Ability", "set descriptorField fail since " + e16, null);
                fileDescriptor = null;
            }
            if (fileDescriptor != null) {
                try {
                    network.bindSocket(fileDescriptor);
                    z16 = true;
                } catch (Exception e17) {
                    m2.e("MicroMsg.BindSocketToNetworkApi23Ability", "bindSocket fail since " + e17, null);
                }
            }
        }
        m2.j("MicroMsg.BindSocketToNetworkLogic", "bindSocketToWifi, bind: " + z16, null);
        ((u51.l) c1Var).a(z16);
    }
}
