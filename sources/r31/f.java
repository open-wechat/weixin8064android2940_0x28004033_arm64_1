package r31;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vn.v1;

/* loaded from: classes8.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f341771a;

    public static void a(Context context) throws Resources.NotFoundException {
        String str = v1.f384943k.f384699b;
        if (f341771a) {
            m2.j("MicroMsg.WAGameShowFailDialogUtil", "hy: already shown", null);
            return;
        }
        String string = a3.f181964e.getString(R.string.a0v);
        com.tencent.mm.plugin.appbrand.ipc.d.a(context, !x8.K0(str) ? str : string, a3.f181964e.getString(R.string.f46545yv), a3.f181964e.getString(R.string.f46478x1), "", new c(), new d(), new e());
        f341771a = true;
    }
}
