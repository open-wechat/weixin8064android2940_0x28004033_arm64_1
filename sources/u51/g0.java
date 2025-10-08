package u51;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

@cv4.b
/* loaded from: classes8.dex */
public class g0 extends bv4.w implements xd.a0 {
    public boolean aa() {
        String string = a3.l().getString("appbrandgame_open_nativelibuv", "");
        if (!((string == null || !string.equalsIgnoreCase("close")) ? Boolean.FALSE : Boolean.TRUE).booleanValue()) {
            return true;
        }
        m2.j("MicroMsg.AppBrand.NativeInstallHelperSwitchDelegateImpl", "use libuv Command close", null);
        return false;
    }
}
