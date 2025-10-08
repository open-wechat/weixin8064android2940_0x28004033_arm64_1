package p05;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.plugin.appbrand.jsapi.finder.p0;
import nt0.n8;
import tw4.e1;

/* loaded from: classes7.dex */
public class p implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f323624d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f323625e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f323626f;

    public p(u uVar, String str, Context context) {
        this.f323626f = uVar;
        this.f323624d = str;
        this.f323625e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vf3.f fVar = new vf3.f(this.f323624d, true);
        s1 s1VarE = n8.e();
        u uVar = this.f323626f;
        s1VarE.a(p0.CTRL_INDEX, uVar);
        n8.e().g(fVar);
        Context context = this.f323625e;
        uVar.f323637f = e1.P(context, context.getString(R.string.f46545yv), this.f323625e.getString(R.string.f46576zq), true, true, new o(this, fVar));
    }
}
