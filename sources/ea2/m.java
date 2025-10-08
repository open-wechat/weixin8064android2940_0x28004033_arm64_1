package ea2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import zd2.d4;

/* loaded from: classes3.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f220012d;

    /* renamed from: e */
    public final /* synthetic */ int f220013e;

    /* renamed from: f */
    public final /* synthetic */ xd2.p f220014f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f220015g;

    public m(o oVar, int i16, xd2.p pVar, di5.a aVar) {
        this.f220012d = oVar;
        this.f220013e = i16;
        this.f220014f = pVar;
        this.f220015g = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        xd2.p pVar;
        List list;
        Object next;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorLinkUserConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f220012d;
        int i16 = this.f220013e;
        xd2.p pVar2 = this.f220014f;
        tb2.e eVar = oVar.f220020e;
        if (eVar == null || (list = ((d4) eVar.a(d4.class)).f443714w) == null) {
            pVar = null;
        } else {
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (x8.D0(((xd2.p) next).f422719a, pVar2.f422719a)) {
                            break;
                        }
                    }
                }
            }
            pVar = (xd2.p) next;
        }
        if (pVar != null) {
            m2.j(oVar.f220022g, "onHungupLinkUser pos: " + i16 + " nick: " + pVar2.f422722d, null);
            da2.c cVar = oVar.f220021f;
            if (cVar != null) {
                cVar.b(i16, pVar2);
            }
        } else {
            m2.j(oVar.f220022g, "onAcceptLinkUser pos: " + i16 + " nick: " + pVar2.f422722d, null);
            da2.c cVar2 = oVar.f220021f;
            if (cVar2 != null) {
                cVar2.c(i16, pVar2);
            }
        }
        if (this.f220014f.l()) {
            this.f220015g.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorLinkUserConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
