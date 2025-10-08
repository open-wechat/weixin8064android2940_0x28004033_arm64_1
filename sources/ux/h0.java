package ux;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.Map;

/* loaded from: classes4.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f376573d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f376574e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f376575f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f376576g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f376577h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f376578i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Map f376579m;

    public h0(o0 o0Var, Context context, com.tencent.mm.modelbase.o oVar, String str, di5.a aVar, String str2, Map map) {
        this.f376573d = o0Var;
        this.f376574e = context;
        this.f376575f = oVar;
        this.f376576g = str;
        this.f376577h = aVar;
        this.f376578i = str2;
        this.f376579m = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r3 r3VarP = tw4.e1.P(o0.aa(this.f376573d, this.f376574e), null, a3.f181960a.getString(R.string.f46577zr), true, true, g0.f376562d);
        if (r3VarP != null) {
            r3VarP.show();
        }
        c3.d(this.f376575f, new f0(this.f376576g, r3VarP, this.f376577h, this.f376573d, this.f376578i, this.f376579m, this.f376574e), false);
    }
}
