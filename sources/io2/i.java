package io2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import oh5.f0;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f271722d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar) {
        super(0);
        this.f271722d = pVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        p pVar = this.f271722d;
        MMActivity mMActivity = pVar.f271730d;
        String string = mMActivity.getResources().getString(R.string.cmc);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(mMActivity), false, 2, null);
        String string2 = bVarT != null ? bVarT.D0().getString(36) : null;
        if (string2 == null || string2.length() == 0) {
            string2 = mMActivity.getResources().getString(R.string.cme);
        }
        kotlin.jvm.internal.o.d(string2);
        String string3 = mMActivity.getResources().getString(R.string.cmd);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        pVar.c(string, string2, string3);
        return f0.f319900a;
    }
}
