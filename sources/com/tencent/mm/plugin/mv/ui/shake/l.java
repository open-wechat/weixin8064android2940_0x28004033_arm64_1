package com.tencent.mm.plugin.mv.ui.shake;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import f74.b6;
import f74.k8;
import f74.u7;
import gf5.vc0;
import java.util.ArrayList;
import vj.g9;
import vj.h9;
import vj.i9;

/* loaded from: classes9.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMainUINew f142137d;

    public l(MusicMainUINew musicMainUINew) {
        this.f142137d = musicMainUINew;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/shake/MusicMainUINew$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MusicMainUINew musicMainUINew = this.f142137d;
        musicMainUINew.E = true;
        d0 d0Var = d0.f142125a;
        d0.f142126b.f57403q = 0L;
        d0Var.a(252);
        if (musicMainUINew.f142092n != null) {
            if (!((k8) ((i9) n0.c(i9.class))).hb(musicMainUINew.f142092n.f272608e)) {
                musicMainUINew.L6(musicMainUINew.f142092n, false);
            }
        }
        h9 h9VarKa = ((k8) ((i9) n0.c(i9.class))).Ka();
        AppCompatActivity context = musicMainUINew.getContext();
        vc0 vc0Var = vc0.TingScene_Shake;
        ((u7) h9VarKa).A(context, false, null, null, null, null, vc0Var, null);
        if (musicMainUINew.f142093o != null) {
            ((b6) ((g9) n0.c(g9.class))).ma(musicMainUINew.f142093o, vc0Var);
        }
        musicMainUINew.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/shake/MusicMainUINew$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
