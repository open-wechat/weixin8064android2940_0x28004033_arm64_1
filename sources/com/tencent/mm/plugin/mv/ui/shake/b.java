package com.tencent.mm.plugin.mv.ui.shake;

import android.os.Bundle;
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
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ iv0.r f142117d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f142118e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MusicMainUINew f142119f;

    public b(MusicMainUINew musicMainUINew, iv0.r rVar, int i16) {
        this.f142119f = musicMainUINew;
        this.f142117d = rVar;
        this.f142118e = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/shake/MusicMainUINew$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = MusicMainUINew.I;
        MusicMainUINew musicMainUINew = this.f142119f;
        musicMainUINew.L6(this.f142117d, false);
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_not_add_floatball_exit", true);
        h9 h9VarKa = ((k8) ((i9) n0.c(i9.class))).Ka();
        AppCompatActivity context = musicMainUINew.getContext();
        vc0 vc0Var = vc0.TingScene_Shake;
        ((u7) h9VarKa).A(context, false, null, null, null, bundle, vc0Var, null);
        if (musicMainUINew.f142093o != null) {
            ((b6) ((g9) n0.c(g9.class))).sa(musicMainUINew.f142093o, vc0Var, this.f142118e);
        }
        musicMainUINew.f142098t = true;
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/shake/MusicMainUINew$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
