package ck1;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class r0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f24538d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f24539e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f24540f;

    public r0(s0 s0Var, String str, Context context) {
        this.f24540f = s0Var;
        this.f24538d = str;
        this.f24539e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vf3.f fVar = new vf3.f(this.f24538d, true);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        s0 s0Var = this.f24540f;
        s1VarD.a(com.tencent.mm.plugin.appbrand.jsapi.finder.p0.CTRL_INDEX, s0Var);
        rg0.j1.d().g(fVar);
        Context context = this.f24539e;
        s0Var.f24545f = tw4.e1.P(context, context.getString(R.string.f46545yv), this.f24539e.getString(R.string.f46576zq), true, true, new q0(this, fVar));
    }
}
