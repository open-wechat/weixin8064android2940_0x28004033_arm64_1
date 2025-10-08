package ko2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import tw4.u7;
import wq4.hf1;
import wq4.ns0;
import wq4.rv1;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv1 f292717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f292718e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(rv1 rv1Var, e0 e0Var) {
        super(1);
        this.f292717d = rv1Var;
        this.f292718e = e0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList list;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("#tv_do_not_show_notice click noticeid=");
        rv1 rv1Var = this.f292717d;
        sb6.append(rv1Var.getString(4));
        sb6.append(" resp.isSuccess=");
        sb6.append(fVar != null ? Boolean.valueOf(fVar.b()) : null);
        m2.j("FinderLiveNoticeBigCardWidget", sb6.toString(), null);
        boolean z16 = fVar != null && fVar.b();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            hf1 hf1Var = (hf1) fVar.f66523d;
            if (hf1Var == null || (list = hf1Var.getList(1)) == null) {
                return null;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((ns0) it.next()).getInteger(0) == 0) {
                    e0 e0Var = this.f292718e;
                    Context context = e0Var.f111732d;
                    u7.i(context, context.getResources().getString(R.string.m3m), R.raw.icons_filled_done);
                    Set set = c1.f292594a;
                    String string = rv1Var.getString(4);
                    if (!(string == null || string.length() == 0)) {
                        c1.f292594a.add(string);
                    }
                    di5.a aVar = e0Var.C;
                    if (aVar != null) {
                        aVar.invoke();
                    }
                    e0Var.a();
                }
            }
        }
        return f0Var;
    }
}
