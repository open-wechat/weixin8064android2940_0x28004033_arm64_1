package ml3;

import android.content.Context;
import android.widget.Toast;
import com.tencent.mm.plugin.repairer.ui.monitor.RepairerMonitorUI;
import oh5.f0;

/* loaded from: classes.dex */
public final /* synthetic */ class w extends kotlin.jvm.internal.m implements di5.l {
    public w(Object obj) {
        super(1, obj, RepairerMonitorUI.class, "observeState", "observeState(Lcom/tencent/mm/plugin/repairer/ui/monitor/RepairerMonitorState;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r p06 = (r) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        RepairerMonitorUI repairerMonitorUI = (RepairerMonitorUI) this.receiver;
        int i16 = RepairerMonitorUI.f;
        repairerMonitorUI.getClass();
        ft4.d dVar = p06.f233567d;
        if (dVar != null && (dVar instanceof g)) {
            repairerMonitorUI.setMMTitle(p06.f305807e);
        }
        ft4.d dVar2 = p06.f233567d;
        if (dVar2 != null && (dVar2 instanceof i)) {
            Toast.makeText((Context) repairerMonitorUI, (CharSequence) ("RepairerMonitor(" + ((i) dVar2).f305799b.f305796d + ")Click"), 0).show();
        }
        ft4.d dVar3 = p06.f233567d;
        if (dVar3 != null && (dVar3 instanceof k)) {
            Toast.makeText((Context) repairerMonitorUI, (CharSequence) ("RepairerMonitor(" + ((k) dVar3).f305800b.f305796d + ")LongClick"), 0).show();
        }
        return f0.f319900a;
    }
}
