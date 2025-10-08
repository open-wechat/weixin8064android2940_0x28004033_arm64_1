package bb3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.MusicMvPostUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class z0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvPostUI f14075d;

    public z0(MusicMvPostUI musicMvPostUI) {
        this.f14075d = musicMvPostUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/MusicMvPostUI$onCreate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = MusicMvPostUI.f142067o;
        MusicMvPostUI musicMvPostUI = this.f14075d;
        musicMvPostUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) musicMvPostUI, 1, false);
        i1Var.l(musicMvPostUI.getContext().getResources().getColor(R.color.f35359a0));
        i1Var.s(true);
        i1Var.f198461i = new s0(musicMvPostUI);
        i1Var.f198469q = new t0(musicMvPostUI, i1Var);
        i1Var.f198453d = u0.f14060d;
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/MusicMvPostUI$onCreate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
