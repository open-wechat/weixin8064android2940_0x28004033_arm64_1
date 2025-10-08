package cl3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.plugin.repairer.ui.RepairerMagicBootsUI;

/* loaded from: classes.dex */
public final class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMagicBootsUI f24811d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaMagicPkgInfo f24812e;

    public f2(RepairerMagicBootsUI repairerMagicBootsUI, WxaMagicPkgInfo wxaMagicPkgInfo) {
        this.f24811d = repairerMagicBootsUI;
        this.f24812e = wxaMagicPkgInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RepairerMagicBootsUI repairerMagicBootsUI = this.f24811d;
        c2 c2Var = repairerMagicBootsUI.f;
        if (c2Var == null) {
            kotlin.jvm.internal.o.o("listAdapter");
            throw null;
        }
        ((t6) ((com.tencent.mm.plugin.magicbrush.j4) bv4.n0.c(com.tencent.mm.plugin.magicbrush.j4.class))).getClass();
        c2Var.f24777d = u33.j.f().i();
        c2 c2Var2 = repairerMagicBootsUI.f;
        if (c2Var2 == null) {
            kotlin.jvm.internal.o.o("listAdapter");
            throw null;
        }
        c2Var2.notifyDataSetChanged();
        AppCompatActivity context = repairerMagicBootsUI.getContext();
        StringBuilder sb6 = new StringBuilder("check succ pkg:");
        WxaMagicPkgInfo wxaMagicPkgInfo = this.f24812e;
        sb6.append(wxaMagicPkgInfo.f139145d);
        sb6.append(",version:");
        sb6.append(wxaMagicPkgInfo.f139153o);
        co.a.makeText(context, sb6.toString(), 1).show();
    }
}
