package tk4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import wq4.st2;

/* loaded from: classes14.dex */
public final class v0 implements ze.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f365301a;

    public v0(z0 z0Var) {
        this.f365301a = z0Var;
    }

    @Override // ze.e
    public void a(int i16) {
        z0 z0Var = this.f365301a;
        if (1 != i16) {
            z0Var.y();
            return;
        }
        ze.f fVar = z0Var.F;
        d dVar = fVar instanceof d ? (d) fVar : null;
        gj4.j jVar = dVar != null ? dVar.f365232a : null;
        if (jVar != null) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jVar.f247396a = context;
        }
        q qVar = z0Var.U;
        if (qVar != null) {
            d dVar2 = qVar.f365273b;
            gj4.j jVar2 = dVar2 != null ? dVar2.f365232a : null;
            if (jVar2 == null) {
                return;
            }
            Context context2 = a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            jVar2.f247396a = context2;
        }
    }

    @Override // ze.e
    public void b() throws JSONException {
        st2 st2Var;
        z0 z0Var = this.f365301a;
        if (z0Var.M) {
            String str = z0Var.B;
            if (!(str == null || str.length() == 0) && (st2Var = z0Var.C) != null) {
                com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.u.a(1, st2Var);
            }
        }
        z0Var.M = false;
        z0Var.x();
        AtomicBoolean atomicBoolean = z0Var.Y;
        boolean z16 = atomicBoolean != null ? atomicBoolean.get() : false;
        z0Var.Y = null;
        if (z0Var.f365315n != null && z0Var.f365323u && z16) {
            m2.j(z0Var.x(), "handleWebViewForeground runnable, video playing when enter background", null);
            z0Var.A(false, false);
        }
    }

    @Override // ze.e
    public void onDestroy() {
        this.f365301a.C();
    }
}
