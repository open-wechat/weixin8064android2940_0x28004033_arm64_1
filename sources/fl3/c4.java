package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerNewLifeDebugUI;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes.dex */
public final class c4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerNewLifeDebugUI f231334d;

    public c4(RepairerNewLifeDebugUI repairerNewLifeDebugUI) {
        this.f231334d = repairerNewLifeDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ft4.f fVarDa;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerNewLifeDebugUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = f60.y.E0;
        f60.y yVarGa = ((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).ga();
        if (yVarGa != null && (fVarDa = ((wb3.l0) yVarGa).da()) != null) {
            fVarDa.v(new g60.b());
        }
        u7.m(this.f231334d, "\u5df2\u8bbe\u7f6e");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerNewLifeDebugUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
