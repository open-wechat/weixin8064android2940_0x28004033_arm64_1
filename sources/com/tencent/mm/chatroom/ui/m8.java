package com.tencent.mm.chatroom.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class m8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SeeAccessVerifyInfoUI f61386d;

    public m8(SeeAccessVerifyInfoUI seeAccessVerifyInfoUI) {
        this.f61386d = seeAccessVerifyInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/SeeAccessVerifyInfoUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SeeAccessVerifyInfoUI seeAccessVerifyInfoUI = this.f61386d;
        seeAccessVerifyInfoUI.F = tw4.e1.P(seeAccessVerifyInfoUI.getContext(), seeAccessVerifyInfoUI.getString(R.string.yv), seeAccessVerifyInfoUI.getString(R.string.c8), true, false, null);
        if (com.tencent.mm.storage.d3.h4(seeAccessVerifyInfoUI.f60984v)) {
            o60.y yVar = (o60.y) bv4.n0.c(o60.y.class);
            String str = seeAccessVerifyInfoUI.f60978p;
            String str2 = seeAccessVerifyInfoUI.f60984v;
            String str3 = seeAccessVerifyInfoUI.f60986x;
            LinkedList linkedList = new LinkedList(com.tencent.mm.sdk.platformtools.x8.O1(seeAccessVerifyInfoUI.f60973h, ","));
            ((n60.i) yVar).getClass();
            qx0.a aVar = new qx0.a(str, str2, str3, linkedList);
            aVar.f66560i = true;
            aVar.j().m(seeAccessVerifyInfoUI).s(new k8(this));
        } else {
            km.d dVar = new km.d(seeAccessVerifyInfoUI.f60983u, seeAccessVerifyInfoUI.f60978p, seeAccessVerifyInfoUI.f60984v, seeAccessVerifyInfoUI.f60986x, new LinkedList(com.tencent.mm.sdk.platformtools.x8.P1(seeAccessVerifyInfoUI.f60973h.split(","))));
            dVar.f66560i = true;
            dVar.j().m(seeAccessVerifyInfoUI).s(new l8(this));
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/SeeAccessVerifyInfoUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
