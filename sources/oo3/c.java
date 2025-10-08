package oo3;

import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.search.ui.FTSInfoUI;
import es2.z;
import fs2.t;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes9.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSInfoUI f321235d;

    public c(FTSInfoUI fTSInfoUI) {
        this.f321235d = fTSInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/search/ui/FTSInfoUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FTSInfoUI fTSInfoUI = this.f321235d;
        if (fTSInfoUI.f150676m == null) {
            fTSInfoUI.f150676m = e1.P(fTSInfoUI, "", fTSInfoUI.getString(R.string.ggc), true, true, new b(this));
        }
        FTSInfoUI fTSInfoUI2 = this.f321235d;
        fTSInfoUI2.f150676m.show();
        t tVar = new t();
        tVar.f233110b = 65526;
        tVar.f233121m = fTSInfoUI2;
        ((d0) ((z) n0.c(z.class))).ob(10000, tVar);
        ie0.a.h(this, "com/tencent/mm/plugin/search/ui/FTSInfoUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
