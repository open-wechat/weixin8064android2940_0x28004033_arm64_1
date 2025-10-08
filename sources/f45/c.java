package f45;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import nt0.b2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e f225897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar) {
        super(1);
        this.f225897d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        zm4.d dVar;
        e15.a state = (e15.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof f15.d)) {
            e eVar = this.f225897d;
            eVar.K3().g().setVisibility(8);
            dx4.b bVar = new dx4.b();
            bVar.fromXml(state.f217732e);
            bn4.b bVarK = bVar.k();
            if (!((bVarK == null || (dVar = (zm4.d) bVarK.getCustom(bVarK.f17155e + 38)) == null || dVar.getType() != 1) ? false : true)) {
                ArrayList arrayList = (ArrayList) state.f217733f;
                if (arrayList.size() == 1 && b2.W((String) arrayList.get(0))) {
                    eVar.K3().g().setVisibility(0);
                }
            }
            hl.b bVarK3 = eVar.K3();
            if (bVarK3.f262480c == null) {
                bVarK3.f262480c = (WeImageView) bVarK3.f262478a.findViewById(R.id.he_);
            }
            bVarK3.f262480c.setOnClickListener(new b(eVar));
        }
        return f0.f319900a;
    }
}
