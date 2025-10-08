package da1;

import android.content.Context;
import com.tencent.mm.R;
import wd1.g1;

/* loaded from: classes8.dex */
public class t implements o0.a {

    /* renamed from: a */
    public final /* synthetic */ u f209403a;

    public t(u uVar) {
        this.f209403a = uVar;
    }

    @Override // o0.a
    public Object apply(Object obj) {
        u uVar = this.f209403a;
        Context contextU = uVar.f209407g.f209383f.U();
        if (contextU == null) {
            contextU = uVar.f209407g.f209383f.f70463d;
        }
        g1 g1Var = new g1(contextU);
        g1Var.setMessage(contextU.getString(R.string.gom));
        return g1Var;
    }
}
