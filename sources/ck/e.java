package ck;

import android.content.Context;
import com.tencent.mm.app.plugin.worker.DBDataCleanWorkManger;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import ph5.c0;

/* loaded from: classes7.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f24383d;

    public e(Context context) {
        this.f24383d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = DBDataCleanWorkManger.f51104m;
        Context context = this.f24383d;
        if (context == null) {
            context = a3.f181960a;
        }
        kotlin.jvm.internal.o.d(context);
        DBDataCleanWorkManger.f51106o = c0.i(s.class, b.class, v.class, z.class, x.class, d.class);
        if (((Number) ((oh5.n) DBDataCleanWorkManger.f51105n).getValue()).intValue() == 0) {
            m2.j("MicroMsg.DBDataCleanWorkManger", "use period work.", null);
            mVar.b(context);
        }
    }
}
