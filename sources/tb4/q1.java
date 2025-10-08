package tb4;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class q1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s1 f363280d;

    /* renamed from: e */
    public final /* synthetic */ ui3.z f363281e;

    public q1(s1 s1Var, ui3.z zVar) {
        this.f363280d = s1Var;
        this.f363281e = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPhotoPencilPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s1 s1Var = this.f363280d;
        boolean z16 = !s1Var.f363312m;
        s1Var.f363312m = z16;
        if (z16) {
            yi3.h hVar = yi3.h.f437076a;
            yi3.h.c(hVar, "KEY_CLICK_DOODLE_COUNT_INT", 0, 2, null);
            hVar.b(7);
            ImageView imageView = s1Var.f363310h;
            imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_duddle, imageView.getResources().getColor(R.color.aaq)));
            ui3.z.p(this.f363281e, ui3.y.B1, null, 2, null);
            uc4.n nVar = s1Var.f363309g;
            if (!nVar.f372136f) {
                nVar.f372136f = true;
                EditorPanelHolder editorPanelHolder = nVar.f372131a;
                editorPanelHolder.setCloseTouchOutside(false);
                editorPanelHolder.setOutsideTouchable(true);
                nVar.a().setRadiusNormalInner(is4.a.b(nVar.b().getContext(), 10));
                nVar.a().setRadiusNormalOuter(nVar.b().getResources().getDimension(R.dimen.c9));
                nVar.a().setRadiusSelectInner(nVar.a().getRadiusNormalOuter());
                nVar.a().setRadiusSelectOuter(nVar.b().getResources().getDimension(R.dimen.cn));
                nVar.a().setColorList(uc4.n.f372130h);
                nVar.a().setSelected(2);
                nVar.a().setColorSelectedCallback(new uc4.g(nVar));
                ((ImageView) ((oh5.n) nVar.f372134d).getValue()).setOnClickListener(new uc4.h(nVar));
                ((ImageView) ((oh5.n) nVar.f372135e).getValue()).setOnClickListener(new uc4.i(nVar));
            }
            s1Var.f363308f.setShow(true);
            uc4.f fVar = nVar.f372137g;
            if (fVar != null) {
                int f147140i = nVar.a().getF147140i();
                Bundle bundle = new Bundle();
                bundle.putInt("EDIT_PHOTO_DOODLE_PENCIL_INDEX_INT", f147140i);
                ((r1) fVar).f363299a.l(ui3.y.I1, bundle);
            }
        } else {
            s1Var.z();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPhotoPencilPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
