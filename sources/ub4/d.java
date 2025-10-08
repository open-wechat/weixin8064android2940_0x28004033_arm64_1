package ub4;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f371893d;

    public d(r rVar) {
        this.f371893d = rVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorCaptionPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r rVar = this.f371893d;
        rVar.f371974x++;
        if (rVar.f371972v) {
            EditorPanelHolder editorPanelHolder = rVar.f371959f;
            if (!(editorPanelHolder.f146767h != null)) {
                if (!(rVar.D().F != null)) {
                    rVar.D().setVideoPauseListener(new h(rVar));
                    rVar.D().setVideoSeekListener(new i(rVar));
                    rVar.D().setStartTransListener(new j(rVar));
                    rVar.D().setClearTransListener(new k(rVar));
                    rVar.D().setDismissListener(new l(rVar));
                    rVar.D().setItemClickListener(new m(rVar));
                }
                EditorPanelHolder.k(editorPanelHolder, rVar.D(), null, 2, null);
                editorPanelHolder.setOnVisibleChangeCallback(new q(rVar));
            }
            editorPanelHolder.setShow(true);
        } else {
            rVar.f371972v = true;
            rVar.E(0);
            rVar.G(0);
            r.z(rVar, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorCaptionPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
