package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CreateAvatarUI f174770d;

    public i(CreateAvatarUI createAvatarUI) {
        this.f174770d = createAvatarUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/CreateAvatarUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f174770d, 1, false);
        i1Var.f198461i = new tw4.o4() { // from class: com.tencent.mm.plugin.webview.ui.tools.i$$a
            @Override // tw4.o4
            public final void onCreateMMMenu(tw4.g4 g4Var) {
                CreateAvatarUI createAvatarUI = this.f174771d.f174770d;
                g4Var.f(1, createAvatarUI.getContext().getResources().getString(R.string.lsr));
                g4Var.f(0, createAvatarUI.getContext().getResources().getString(R.string.lsq));
            }
        };
        i1Var.f198469q = new tw4.t4() { // from class: com.tencent.mm.plugin.webview.ui.tools.i$$b
            @Override // tw4.t4
            public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
                i iVar = this.f174772d;
                iVar.getClass();
                int itemId = menuItem.getItemId();
                CreateAvatarUI createAvatarUI = iVar.f174770d;
                if (itemId != 0) {
                    if (itemId != 1) {
                        return;
                    }
                    ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
                    com.tencent.mm.pluginsdk.ui.tools.g7.d(createAvatarUI, 4, 1, 5, null);
                    return;
                }
                String str = createAvatarUI.f173537i;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateAvatarUI", "doGetRandomAvatar appid: %s", str);
                rg0.j1.d().g(new com.tencent.mm.plugin.webview.model.a1(str));
                createAvatarUI.f173550y = System.currentTimeMillis();
            }
        };
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/CreateAvatarUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
