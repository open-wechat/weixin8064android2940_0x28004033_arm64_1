package j85;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.GridLayout;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.c1;
import ph5.d0;
import rt.z;

/* loaded from: classes13.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f278560d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GridLayout f278561e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f278562f;

    public d(e eVar, GridLayout gridLayout, String str) {
        this.f278560d = eVar;
        this.f278561e = gridLayout;
        this.f278562f = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    @Override // java.lang.Runnable
    public final void run() {
        Map map;
        int i16;
        int measuredWidth = this.f278561e.getMeasuredWidth();
        e eVar = this.f278560d;
        eVar.F = measuredWidth;
        eVar.getClass();
        m2.j("MicroMsg.ILinkVoIPFloatCardManager", "updateMemberUi: ", null);
        View view = eVar.f14649e;
        if (view != null) {
            GridLayout gridLayout = (GridLayout) view.findViewById(R.id.f42517kg2);
            List list = eVar.H;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (true ^ o.b((String) obj, this.f278562f)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    map = eVar.I;
                    if (!zHasNext) {
                        break;
                    }
                    String str = (String) it.next();
                    Object imageView = (View) ((LinkedHashMap) map).get(str);
                    if (imageView == 0) {
                        imageView = new ImageView(view.getContext());
                        ((w) ((z) n0.c(z.class))).aa(imageView, str);
                    }
                    arrayList2.add(new l(str, imageView));
                }
                Map mapO = c1.o(arrayList2);
                ((LinkedHashMap) map).clear();
                map.putAll(mapO);
                gridLayout.removeAllViews();
                if (arrayList.size() > 13) {
                    eVar.w();
                    i16 = 2;
                } else {
                    eVar.w();
                    i16 = 1;
                }
                gridLayout.setRowCount(i16);
                int i17 = (int) ((gridLayout.getResources().getDisplayMetrics().density * 2) + 0.5f);
                int i18 = (eVar.F - ((i17 * 2) * 13)) / 13;
                if (i18 <= 0) {
                    return;
                }
                Iterator it5 = ((LinkedHashMap) map).entrySet().iterator();
                int i19 = 0;
                while (it5.hasNext()) {
                    View view2 = (View) ((Map.Entry) it5.next()).getValue();
                    GridLayout.LayoutParams layoutParams = i19 < 13 ? new GridLayout.LayoutParams(GridLayout.spec(0, 1), GridLayout.spec(i19, 1)) : new GridLayout.LayoutParams(GridLayout.spec(1, 1), GridLayout.spec(i19 - 13, 1));
                    layoutParams.setMargins(i17, i17, i17, i17);
                    layoutParams.setGravity(8388659);
                    layoutParams.width = i18;
                    layoutParams.height = i18;
                    if (view2.getParent() != null) {
                        ViewParent parent = view2.getParent();
                        o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((ViewGroup) parent).removeView(view2);
                    }
                    gridLayout.addView(view2, layoutParams);
                    i19++;
                }
            }
        }
    }
}
