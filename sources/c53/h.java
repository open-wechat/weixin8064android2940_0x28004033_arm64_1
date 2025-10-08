package c53;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f19666d;

    public h(l lVar) {
        this.f19666d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/media/video/VideoOperationLayer$attach$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = (m) this.f19666d.f(m.class);
        if (mVar != null) {
            s sVar = (s) mVar;
            f53.a aVar = sVar.f19687q;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            boolean zIsPlaying = ((f53.i) aVar).f226000b.isPlaying();
            boolean z16 = !zIsPlaying;
            sVar.K("toggle " + zIsPlaying + " -> " + z16, new Object[0]);
            if (zIsPlaying) {
                f53.a aVar2 = sVar.f19687q;
                if (aVar2 == null) {
                    kotlin.jvm.internal.o.o("controller");
                    throw null;
                }
                ((f53.i) aVar2).d();
            } else {
                f53.a aVar3 = sVar.f19687q;
                if (aVar3 == null) {
                    kotlin.jvm.internal.o.o("controller");
                    throw null;
                }
                ((f53.i) aVar3).c(sVar.f19693w);
                f53.a aVar4 = sVar.f19687q;
                if (aVar4 == null) {
                    kotlin.jvm.internal.o.o("controller");
                    throw null;
                }
                ((f53.i) aVar4).e();
            }
            e eVar = (e) sVar.f19685o.a(e.class);
            if (eVar != null) {
                ((l) eVar).T(z16);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/media/video/VideoOperationLayer$attach$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
