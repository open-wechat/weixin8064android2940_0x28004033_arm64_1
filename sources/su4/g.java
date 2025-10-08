package su4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f359246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f359247e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f359248f;

    public g(Bundle bundle, String str, i iVar) {
        this.f359246d = bundle;
        this.f359247e = str;
        this.f359248f = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = this.f359246d;
        int i16 = bundle != null ? bundle.getInt("err_type") : 0;
        m2.j("MicroMsg.GetLensInfoTask", "IPCInvoker: " + this.f359247e + ", " + i16, null);
        byte[] byteArray = bundle != null ? bundle.getByteArray("result") : null;
        i iVar = this.f359248f;
        if (byteArray == null) {
            c cVar = iVar.f359251d;
            if (cVar != null) {
                cVar.a(i16, null);
                return;
            }
            return;
        }
        dw3 dw3Var = new dw3();
        dw3Var.parseFrom(byteArray);
        c cVar2 = iVar.f359251d;
        if (cVar2 != null) {
            cVar2.a(i16, dw3Var);
        }
    }
}
