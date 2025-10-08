package kn3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.scanner.l1;
import com.tencent.mm.plugin.scanner.model.z0;
import com.tencent.mm.sdk.platformtools.a3;
import java.io.IOException;
import java.util.HashMap;
import rg0.e2;

/* loaded from: classes10.dex */
public class s implements e2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f291744d;

    public s() {
        HashMap map = new HashMap();
        this.f291744d = map;
        map.put(-1720818490, new q(this));
        map.put(-499163268, new r(this));
    }

    @Override // rg0.e2
    public HashMap p5() throws IOException {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.g(context, "context");
        ((kz.a) ((lz.h) n0.c(lz.h.class))).fa(new z0(context, false));
        l1.da().sa();
        return this.f291744d;
    }
}
