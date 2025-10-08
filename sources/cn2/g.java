package cn2;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f25449d;

    public g(t tVar) {
        this.f25449d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/plugin/FinderRecordBeautifyPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f25449d;
        if (!tVar.f25487o) {
            tVar.e().findViewById(R.id.epk).setOnClickListener(new l(tVar));
            KeyEvent.Callback callbackFindViewById = tVar.e().findViewById(R.id.ept);
            vb5.p pVar = callbackFindViewById instanceof vb5.p ? (vb5.p) callbackFindViewById : null;
            KeyEvent.Callback callbackFindViewById2 = tVar.e().findViewById(R.id.epl);
            vb5.o oVar = callbackFindViewById2 instanceof vb5.o ? (vb5.o) callbackFindViewById2 : null;
            if (pVar != null) {
                pVar.setOnModeSwitch(new m(oVar));
            }
            if (pVar != null) {
                pVar.setOnSuitSwitch(new n(oVar, tVar));
            }
            if (pVar != null) {
                pVar.setSuit(tVar.f25489q);
            }
            if (oVar != null) {
                oVar.setOnRequestSeekByKey(new o(tVar, pVar));
            }
            if (oVar != null) {
                oVar.setOnRequestDefaultSeekByKey(new p(tVar, pVar));
            }
            if (oVar != null) {
                oVar.setOnSeekChanging(new q(tVar));
            }
            if (oVar != null) {
                oVar.setOnSeekDone(r.f25470d);
            }
            if (oVar != null) {
                oVar.setOnRequestReset(new s(pVar, tVar, oVar));
            }
            if (oVar != null) {
                oVar.setEffectItems((List) ((oh5.n) tVar.f25492t).getValue());
            }
            EditorPanelHolder editorPanelHolder = tVar.f25486n;
            kotlin.jvm.internal.o.f(editorPanelHolder, "access$getSettingHolder$p(...)");
            EditorPanelHolder.k(editorPanelHolder, tVar.e(), null, 2, null);
            tVar.f25487o = true;
        }
        tVar.f25486n.setShow(true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/plugin/FinderRecordBeautifyPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
