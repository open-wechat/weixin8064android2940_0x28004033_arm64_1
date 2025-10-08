package d54;

import android.content.Context;
import b54.x;
import b64.r;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import tw4.e1;
import tw4.u7;

/* loaded from: classes9.dex */
public final class f extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ h f208213d;

    /* renamed from: e */
    public final /* synthetic */ r f208214e;

    /* renamed from: f */
    public final /* synthetic */ Context f208215f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, r rVar, Context context) {
        super(1);
        this.f208213d = hVar;
        this.f208214e = rVar;
        this.f208215f = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        r3 r3Var = this.f208213d.L;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        Context context = this.f208215f;
        if (zBooleanValue) {
            r rVarDa = ((x) n0.c(x.class)).da(this.f208214e.field_sessionId);
            if (rVarDa != null) {
                rVarDa.field_canTalk = 1;
                e54.x.f218689d.s().update(rVarDa, new String[0]);
            }
            u7.f(context, context.getString(R.string.jvz), new e(context));
        } else {
            m2.e("MicroMsg.MMHalfBottomDialog", "greeting reply failed", null);
            e1.r(context, context.getString(R.string.msg_net_error), "");
        }
        return f0.f319900a;
    }
}
