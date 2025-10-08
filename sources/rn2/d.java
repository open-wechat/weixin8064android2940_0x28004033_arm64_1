package rn2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.wechat.aff.finder.FinderPrefetchManager;
import gf5.ld0;
import j42.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.j;
import oh5.l;
import oh5.n;
import qn2.e;

/* loaded from: classes2.dex */
public final class d implements b {

    /* renamed from: b, reason: collision with root package name */
    public static final Set f347569b = new LinkedHashSet();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f347570a;

    public d(boolean z16) {
        this.f347570a = z16;
    }

    @Override // rn2.b
    public List a(e event, BaseFinderFeed data) {
        o.g(event, "event");
        o.g(data, "data");
        ArrayList arrayList = new ArrayList();
        a20 a20Var = a20.f118939a;
        if (!((Boolean) ((g) ((n) a20.Ab).getValue()).p()).booleanValue()) {
            return arrayList;
        }
        if ((event instanceof qn2.d) && ((qn2.d) event).f338181b <= 1) {
            if (!this.f347570a || !w.i(data)) {
                boolean zBooleanValue = ((Boolean) ((q32.a) ((n) a20.Cb).getValue()).p()).booleanValue();
                ld0 ld0Var = ld0.emFinderNewbieGuideType_ThumbHeartLikeEdu;
                if ((zBooleanValue || FinderPrefetchManager.getInstance().canShowEduTipsWithKey(ld0Var)) && jm2.o.f281160e.b(data.getFeedObject().getFeedObject()) != 0 && data.getFeedObject().getLikeCount() != 0) {
                    Set set = f347569b;
                    if (!set.contains(Long.valueOf(data.getItemId()))) {
                        FinderPrefetchManager.getInstance().markShowOnceEduTipsWithKey(ld0Var);
                        set.add(Long.valueOf(data.getItemId()));
                        long jIntValue = ((Number) ((g) ((n) a20.f119325zb).getValue()).p()).intValue();
                        oh5.g gVar = a20.Bb;
                        arrayList.add(new qn2.a(jIntValue, ((Number) ((g) ((n) gVar).getValue()).p()).intValue(), qn2.b.f338175d));
                        arrayList.add(new qn2.a(((Number) ((g) ((n) r3).getValue()).p()).intValue(), ((Number) ((g) ((n) gVar).getValue()).p()).intValue(), qn2.b.f338176e));
                    }
                }
                return arrayList;
            }
        }
        return arrayList;
    }

    @Override // rn2.b
    public void b(List views, BaseFinderFeed data) {
        String string;
        o.g(views, "views");
        o.g(data, "data");
        Iterator it = views.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            qn2.b bVar = (qn2.b) lVar.f319907d;
            TextView textView = (TextView) lVar.f319908e;
            int iOrdinal = bVar.ordinal();
            if (iOrdinal == 0) {
                string = textView.getContext().getString(R.string.ms7);
            } else {
                if (iOrdinal != 1) {
                    throw new j();
                }
                string = textView.getContext().getString(R.string.mhw);
            }
            textView.setText(string);
        }
    }
}
