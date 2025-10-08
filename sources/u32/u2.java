package u32;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.kk;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.ad;

/* loaded from: classes2.dex */
public final class u2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Object f369504d;

    /* renamed from: e */
    public final /* synthetic */ boolean f369505e;

    /* renamed from: f */
    public final /* synthetic */ w2 f369506f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f369507g;

    /* renamed from: h */
    public final /* synthetic */ View f369508h;

    public u2(Object obj, boolean z16, w2 w2Var, c75.s0 s0Var, View view) {
        this.f369504d = obj;
        this.f369505e = z16;
        this.f369506f = w2Var;
        this.f369507g = s0Var;
        this.f369508h = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (kotlin.jvm.internal.o.b(this.f369504d, 2) && this.f369505e) {
            Context context = this.f369507g.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            View recommendContainer = this.f369508h;
            kotlin.jvm.internal.o.f(recommendContainer, "$recommendContainer");
            this.f369506f.getClass();
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            y2 y2Var = y2.USERINFO_FINDER_COMMENT_RECOMMEND_TEACH_COUNT_INT_SYNC;
            int iR = r2VarD.r(y2Var, 0);
            com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
            y2 y2Var2 = y2.USERINFO_FINDER_COMMENT_RECOMMEND_TEACH_TIME_LONG_SYNC;
            long jT = r2VarD2.t(y2Var2, 0L);
            if (iR >= 3 || System.currentTimeMillis() - jT <= 60000) {
                return;
            }
            rg0.j1.u().d().x(y2Var, Integer.valueOf(iR + 1));
            rg0.j1.u().d().x(y2Var2, Long.valueOf(System.currentTimeMillis()));
            kk kkVar = new kk(context, null);
            kkVar.setContentView(ad.b(context).inflate(R.layout.e2f, (ViewGroup) null, false));
            if (((TextView) kkVar.getContentView().findViewById(R.id.o5r)) != null) {
                kkVar.f124513l = 5000L;
                kkVar.f124511j = -context.getResources().getDimensionPixelOffset(R.dimen.dv);
                kkVar.b(recommendContainer);
            }
        }
    }
}
