package qz0;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public class c2 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f340984a;

    public c2(d2 d2Var) {
        this.f340984a = d2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (z16) {
            d2 d2Var = this.f340984a;
            String className = d2Var.f340990d.getContext().getComponentName().getClassName();
            if (className.startsWith("com.tencent.mm.plugin.account")) {
                className = className.substring("com.tencent.mm.plugin.account".length());
            }
            vm4.l lVar = (vm4.l) bv4.n0.c(vm4.l.class);
            AppCompatActivity context = d2Var.f340990d.getContext();
            gf4.g gVar = (gf4.g) lVar;
            gVar.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("realname_verify_process_jump_activity", className);
            bundle.putString("realname_verify_process_jump_plugin", "account");
            gVar.fa(context, bundle);
        }
    }
}
