package wq;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.platformtools.ExportFileUtil;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import m70.g;
import n70.b0;
import th5.n;
import uh5.f;
import yo.t0;

/* loaded from: classes3.dex */
public final class c extends vq.b {
    @Override // vq.b
    public Object a(t0 t0Var, Continuation continuation) {
        n nVar = new n(f.b(continuation));
        m2.j("MicroMsg.LivePhotoExportPermissionChain", "detectImpl >> start " + System.currentTimeMillis() + ' ' + Thread.currentThread().getName(), null);
        b0 b0Var = (b0) n0.c(b0.class);
        Context context = a3.f181960a;
        b bVar = new b(nVar);
        ((g) b0Var).getClass();
        ExportFileUtil.h(context, bVar);
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }
}
