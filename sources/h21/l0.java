package h21;

import com.tencent.mm.plugin.appbrand.app.h9;
import java.util.Locale;
import nt0.s7;

/* loaded from: classes8.dex */
public class l0 extends s7 {

    /* renamed from: a */
    public final /* synthetic */ m0 f258239a;

    public l0(m0 m0Var) {
        this.f258239a = m0Var;
    }

    @Override // nt0.s7
    public String a() {
        return "MicroMsg.AppBrandNewContactFixVersionStateTransfer";
    }

    @Override // nt0.s7
    public boolean b(int i16) {
        return i16 >= 637863936 && i16 <= 637863988;
    }

    @Override // nt0.s7
    public void c(int i16) {
        if (b(i16)) {
            try {
                this.f258239a.getClass();
                if (h9.aa() == null) {
                    return;
                }
                yy0.k0 k0VarSa = h9.sa();
                h9.Pa();
                k0VarSa.i("WxaAttributesTable", String.format(Locale.US, "update %s set %s='' where %s is null or %s=''", "WxaAttributesTable", "syncVersion", "versionInfo", "versionInfo"));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandNewContactFixVersionStateTransfer", "doFix e = %s", e16);
            }
        }
    }
}
