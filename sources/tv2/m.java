package tv2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.media.preview.GameVideoPreviewUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameVideoPreviewUI f367257d;

    public m(GameVideoPreviewUI gameVideoPreviewUI) {
        this.f367257d = gameVideoPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameVideoPreviewUI gameVideoPreviewUI = this.f367257d;
        com.tencent.mm.game.report.l.c(gameVideoPreviewUI.f131685e, 87, 8768, 0, 2, gameVideoPreviewUI.f131700w, vd0.a.a(gameVideoPreviewUI.f131696s, null));
        View viewInflate = LayoutInflater.from(gameVideoPreviewUI.getContext()).inflate(R.layout.bf_, (ViewGroup) null, false);
        o9.i iVar = new o9.i(gameVideoPreviewUI.getContext(), 0);
        iVar.setContentView(viewInflate);
        ((Button) viewInflate.findViewById(R.id.gmo)).setOnClickListener(new l(this, iVar));
        iVar.show();
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
