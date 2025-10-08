package fa1;

import b93.v;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandTaskProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.ao0;

/* loaded from: classes8.dex */
public class a extends v {

    /* renamed from: x */
    public final ao0 f227590x;

    /* renamed from: y */
    public AppBrandTaskProxyUI f227591y;

    public a(s83.c cVar) {
        super(cVar);
        this.f227590x = new ao0();
        this.f227591y = null;
    }

    @Override // b93.v, b93.b
    public void C(boolean z16, int i16) {
        if (z16) {
            m2.j("MicroMsg.AppBrandFilesMultiTaskHelper", "onMenuFloatBallSelected, enter float ball", null);
            l(null, true);
            this.f227591y.K6(null);
        }
    }

    public void c0(String str) {
        m2.j("MicroMsg.AppBrandFilesMultiTaskHelper", "update processName: %s", str);
        ao0 ao0Var = this.f227590x;
        if (ao0Var != null) {
            ao0Var.set(4, str);
            try {
                this.f13397a.field_data = ao0Var.toByteArray();
            } catch (IOException e16) {
                m2.e("MicroMsg.AppBrandFilesMultiTaskHelper", "updateAppid", e16);
            }
        }
        J();
    }
}
