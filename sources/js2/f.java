package js2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.x8;
import es2.z;
import fs2.w;
import q10.r;

/* loaded from: classes9.dex */
public abstract class f {

    /* renamed from: a */
    public final /* synthetic */ g f283902a;

    public f(g gVar) {
        this.f283902a = gVar;
    }

    public void a(String str, w wVar) {
        ((d0) ((z) n0.c(z.class))).Jb(str, wVar, 0);
        ((o10.w) ((r) n0.c(r.class))).Fa(str, 0L);
        g gVar = this.f283902a;
        if (x8.K0(gVar.d())) {
            return;
        }
        ((o10.w) ((r) n0.c(r.class))).Fa(gVar.d(), 0L);
    }

    public abstract void b(Context context, e eVar, g gVar, Object... objArr);

    public abstract View c(Context context, ViewGroup viewGroup, View view);

    public abstract boolean d(Context context, View view, g gVar, Object... objArr);
}
