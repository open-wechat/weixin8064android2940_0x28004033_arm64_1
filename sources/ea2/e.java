package ea2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import zd2.d4;

/* loaded from: classes3.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f219995d;

    /* renamed from: e */
    public final /* synthetic */ int f219996e;

    /* renamed from: f */
    public final /* synthetic */ xd2.p f219997f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f219998g;

    public e(g gVar, int i16, xd2.p pVar, di5.a aVar) {
        this.f219995d = gVar;
        this.f219996e = i16;
        this.f219997f = pVar;
        this.f219998g = aVar;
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
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/convert/AnchorPayMicAudienceConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f219995d;
        int i16 = this.f219996e;
        xd2.p pVar2 = this.f219997f;
        tb2.e eVar = gVar.f220003e;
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
            m2.j("AnchorPayMicAudienceCon", "onHungupLinkUser pos: " + i16 + " nick: " + pVar2.f422722d, null);
            da2.c cVar = gVar.f220004f;
            if (cVar != null) {
                cVar.b(i16, pVar2);
            }
        } else {
            m2.j("AnchorPayMicAudienceCon", "onAcceptLinkUser pos: " + i16 + " nick: " + pVar2.f422722d, null);
            da2.c cVar2 = gVar.f220004f;
            if (cVar2 != null) {
                cVar2.c(i16, pVar2);
            }
        }
        if (this.f219997f.l()) {
            this.f219998g.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/convert/AnchorPayMicAudienceConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
