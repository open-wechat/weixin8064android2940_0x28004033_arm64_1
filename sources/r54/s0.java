package r54;

import android.content.Context;
import com.tencent.mm.R;
import java.util.ArrayList;
import nt0.kc;
import tw4.g4;
import tw4.h4;
import tw4.o4;

/* loaded from: classes10.dex */
public final class s0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f342589d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b64.f f342590e;

    public s0(Context context, b64.f fVar) {
        this.f342589d = context;
        this.f342590e = fVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        Context context = this.f342589d;
        String strR = is4.a.r(context, R.string.jwy);
        if (u44.c.f369894a.c()) {
            String strR2 = is4.a.r(context, R.string.n2e);
            h4 h4Var = new h4(g4Var.f367634f, R.id.jhb, 0);
            h4Var.f367651d = false;
            h4Var.f367652e = true;
            h4Var.f367656i = strR;
            h4Var.f367660p = strR2;
            ((ArrayList) g4Var.f367632d).add(h4Var);
        } else {
            g4Var.f(R.id.jhb, strR);
        }
        b64.f fVar = this.f342590e;
        g4Var.t(R.id.jgy, context.getString(R.string.jwb), fVar != null && fVar.O0());
        int iE = (fVar != null ? fVar.field_ExpireTime : 0) - kc.e();
        int i16 = iE < 0 ? 0 : iE / 3600;
        String string = i16 >= 1 ? context.getString(R.string.jvm, Integer.valueOf(i16)) : context.getString(R.string.jvk);
        kotlin.jvm.internal.o.d(string);
        g4Var.p(R.id.jgq, context.getString(R.string.jvl), string, 0);
    }
}
