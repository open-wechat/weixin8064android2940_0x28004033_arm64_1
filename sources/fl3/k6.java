package fl3;

import android.content.Context;
import android.widget.Toast;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerSvgDemoUI;

/* loaded from: classes.dex */
public final /* synthetic */ class k6 extends kotlin.jvm.internal.m implements di5.l {
    public k6(Object obj) {
        super(1, obj, RepairerSvgDemoUI.class, "observeState", "observeState(Lcom/tencent/mm/plugin/repairer/ui/demo/RepairerSvgDemoState;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g6 p06 = (g6) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        RepairerSvgDemoUI repairerSvgDemoUI = (RepairerSvgDemoUI) this.receiver;
        int i16 = RepairerSvgDemoUI.e;
        repairerSvgDemoUI.getClass();
        ft4.d dVar = p06.f233567d;
        if (dVar != null && (dVar instanceof w5)) {
            repairerSvgDemoUI.setMMTitle(p06.f231372e);
        }
        ft4.d dVar2 = p06.f233567d;
        if (dVar2 != null && (dVar2 instanceof y5)) {
            Toast.makeText((Context) repairerSvgDemoUI, (CharSequence) ("RepairerSvgDemo(" + ((y5) dVar2).f231533b.f231519d + ")Click"), 0).show();
        }
        ft4.d dVar3 = p06.f233567d;
        if (dVar3 != null && (dVar3 instanceof a6)) {
            Toast.makeText((Context) repairerSvgDemoUI, (CharSequence) ("RepairerSvgDemo(" + ((a6) dVar3).f231319b.f231519d + ")LongClick"), 0).show();
        }
        return oh5.f0.f319900a;
    }
}
