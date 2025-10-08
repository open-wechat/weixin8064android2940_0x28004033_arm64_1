package we2;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlowLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s65.q1;
import sf2.j5;

/* loaded from: classes2.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f391355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f391356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MegaVideoFlowLoader f391357f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q1 f391358g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f391359h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f391360i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(boolean z16, Context context, MegaVideoFlowLoader megaVideoFlowLoader, q1 q1Var, kotlin.jvm.internal.h0 h0Var, BaseFinderFeed baseFinderFeed) {
        super(0);
        this.f391355d = z16;
        this.f391356e = context;
        this.f391357f = megaVideoFlowLoader;
        this.f391358g = q1Var;
        this.f391359h = h0Var;
        this.f391360i = baseFinderFeed;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        int i17;
        int i18;
        q1 q1Var;
        q1 q1Var2;
        if (this.f391355d) {
            Context context = this.f391356e;
            if (context instanceof Activity) {
                u0.f391426a.c((Activity) context);
            }
        }
        ArrayList dataListJustForAdapter = this.f391357f.getDataListJustForAdapter();
        BaseFinderFeed baseFinderFeed = this.f391360i;
        synchronized (dataListJustForAdapter) {
            Iterator it = dataListJustForAdapter.iterator();
            i16 = 0;
            i17 = 0;
            while (true) {
                i18 = -1;
                if (!it.hasNext()) {
                    i17 = -1;
                    break;
                }
                j5 j5Var = (j5) it.next();
                if ((j5Var instanceof af2.a) && j5Var.getItemId() == baseFinderFeed.getItemId()) {
                    break;
                }
                i17++;
            }
        }
        if (i17 > 0 && (q1Var2 = this.f391358g) != null) {
            q1Var2.onItemRangeChanged(i17, 1, 101);
        }
        if (this.f391359h.f292782d != null) {
            this.f391357f.c().b((BaseFinderFeed) this.f391359h.f292782d, this.f391358g);
        } else {
            Iterator it5 = this.f391357f.getDataListJustForAdapter().iterator();
            int i19 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                j5 j5Var2 = (j5) it5.next();
                if ((j5Var2 instanceof af2.d) || (j5Var2 instanceof af2.c)) {
                    i18 = i19;
                    break;
                }
                i19++;
            }
            List listI = ph5.c0.i(Boolean.valueOf(ah0.v.a0(this.f391357f.getDataListJustForAdapter(), k0.f391353d)), Boolean.valueOf(ah0.v.a0(this.f391357f.getDataListJustForAdapter(), j0.f391352d)));
            if (!listI.isEmpty()) {
                Iterator it6 = listI.iterator();
                while (it6.hasNext()) {
                    if (((Boolean) it6.next()).booleanValue() && (i16 = i16 + 1) < 0) {
                        ph5.c0.o();
                        throw null;
                    }
                }
            }
            if (i16 > 0 && (q1Var = this.f391358g) != null) {
                q1Var.onItemRangeRemoved(i18, i16);
            }
        }
        return oh5.f0.f319900a;
    }
}
