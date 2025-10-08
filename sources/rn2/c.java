package rn2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import j42.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.o;
import nt0.kc;
import o32.g;
import oh5.l;
import oh5.n;
import qn2.e;
import rg0.j1;

/* loaded from: classes2.dex */
public final class c implements b {

    /* renamed from: b, reason: collision with root package name */
    public static final Set f347567b = new LinkedHashSet();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f347568a;

    public c(boolean z16) {
        this.f347568a = z16;
    }

    @Override // rn2.b
    public List a(e event, BaseFinderFeed data) {
        o.g(event, "event");
        o.g(data, "data");
        ArrayList arrayList = new ArrayList();
        if ((event instanceof qn2.d) && ((qn2.d) event).f338181b <= 1 && (!this.f347568a || !w.i(data))) {
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_FINDER_THUMB_LIKE_EDU_TIMESTAMP_LONG;
            long jT = r2VarD.t(y2Var, 0L);
            long jA = kc.a();
            a20 a20Var = a20.f118939a;
            if (!((Boolean) ((q32.a) ((n) a20.Fb).getValue()).p()).booleanValue()) {
                if (((Number) ((g) ((n) a20.Eb).getValue()).p()).intValue() < 0 || (jA - jT) / 3600000 < ((Number) ((g) ((n) r9).getValue()).p()).intValue()) {
                    return arrayList;
                }
            }
            jm2.o oVar = jm2.o.f281160e;
            if (oVar.b(data.getFeedObject().getFeedObject()) != 0 && !oVar.c(data.getFeedObject().getFeedObject())) {
                Set set = f347567b;
                if (!set.contains(Long.valueOf(data.getItemId()))) {
                    j1.u().d().x(y2Var, Long.valueOf(jA));
                    set.add(Long.valueOf(data.getItemId()));
                    arrayList.add(new qn2.a(500L, 5000L, qn2.b.f338175d));
                }
            }
        }
        return arrayList;
    }

    @Override // rn2.b
    public void b(List views, BaseFinderFeed data) {
        o.g(views, "views");
        o.g(data, "data");
        ArrayList<TextView> arrayList = new ArrayList();
        Iterator it = views.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            TextView textView = lVar.f319907d == qn2.b.f338175d ? (TextView) lVar.f319908e : null;
            if (textView != null) {
                arrayList.add(textView);
            }
        }
        for (TextView textView2 : arrayList) {
            textView2.setText(textView2.getContext().getString(R.string.mhx));
        }
    }
}
