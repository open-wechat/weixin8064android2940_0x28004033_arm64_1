package db3;

import android.view.View;
import bv4.n0;
import da3.b1;
import da3.e1;
import da3.q0;
import java.util.ArrayList;
import wq4.vh4;
import y50.h0;

/* loaded from: classes9.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f209764d;

    public a0(b0 b0Var) {
        this.f209764d = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$initSongInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z80.e eVar = (z80.e) n0.c(z80.e.class);
        b0 b0Var = this.f209764d;
        vh4 vh4Var = (vh4) ((y80.e) eVar).ya(b0Var.f209769e, 7, vh4.class);
        if (vh4Var != null) {
            vh4Var.f412542y = 3;
        }
        iv0.m.j();
        ((x50.c0) ((h0) n0.c(h0.class))).getClass();
        q0.b(true);
        if (((h0) n0.c(h0.class)) != null) {
            b1 b1Var = b1.f209429a;
            e1 e1Var = b1.f209430b;
            if (e1Var != null) {
                e1Var.f209449x = false;
            }
        }
        b0Var.f209769e.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$initSongInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
