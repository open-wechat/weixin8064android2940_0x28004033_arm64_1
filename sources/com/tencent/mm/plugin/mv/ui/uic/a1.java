package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f142205d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f142206e;

    public a1(Object obj, e1 e1Var) {
        this.f142205d = obj;
        this.f142206e = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String username;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvInfoUIC$mediaChangeListener$1$onChange$1$1$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderContact contact = ((FinderObject) this.f142205d).getContact();
        if (contact != null && (username = contact.getUsername()) != null) {
            this.f142206e.B3(username, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvInfoUIC$mediaChangeListener$1$onChange$1$1$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
