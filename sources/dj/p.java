package dj;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f211858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f211859e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ej.o f211860f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ej.l f211861g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f211862h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f211863i;

    public p(Context context, Intent intent, String str, ej.o oVar, ej.l lVar, w wVar, String str2) {
        this.f211858d = context;
        this.f211859e = intent;
        this.f211860f = oVar;
        this.f211861g = lVar;
        this.f211862h = wVar;
        this.f211863i = str2;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        ej.n nVar;
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        Context context = this.f211858d;
        Intent intent = this.f211859e;
        ej.o oVar = this.f211860f;
        if (oVar == null || (nVar = oVar.f221738a) == null) {
            nVar = ej.n.f221734e;
        }
        int i16 = nVar.f221737d;
        String string = context.getString(R.string.f46329sq);
        o oVar2 = new o(this.f211861g, this.f211862h, this.f211863i);
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.w.t(context, intent, "\u817e\u8baf\u5143\u5b9d", i16, oVar2, null, string);
    }
}
