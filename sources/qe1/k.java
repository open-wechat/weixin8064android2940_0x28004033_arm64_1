package qe1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.b2;
import com.tencent.mm.plugin.appbrand.page.g2;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.k4;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.x1;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f336035d;

    public k(t tVar) {
        this.f336035d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/tabbar/AppBrandPageTabBar$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f336035d;
        tVar.f(tVar.f336055e.indexOfChild(view));
        s sVar = tVar.f336062o;
        if (sVar != null) {
            int i16 = tVar.f336061n;
            String str = ((r) tVar.f336059i.get(i16)).f336044a;
            b2 b2Var = (b2) sVar;
            x1 x1Var = b2Var.f81373b;
            g3 container = x1Var.getContainer();
            container.getClass();
            container.d0(new k4(container, str));
            HashMap map = new HashMap();
            map.put("pagePath", str);
            map.put(MimeTypes.BASE_TYPE_TEXT, ((h21.o) b2Var.f81372a.f258255g.get(i16)).f258263b);
            map.put(oa.b.INDEX, Integer.valueOf(i16));
            p5 currentPageView = x1Var.getCurrentPageView();
            if (currentPageView != null) {
                g2 g2Var = new g2();
                g2Var.t(map);
                currentPageView.j(g2Var, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/tabbar/AppBrandPageTabBar$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
