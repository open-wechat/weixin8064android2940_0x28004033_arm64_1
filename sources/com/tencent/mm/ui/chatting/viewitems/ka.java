package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes3.dex */
public final class ka extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191635s;

    /* JADX WARN: Removed duplicated region for block: B:5:0x000a  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View B(android.view.LayoutInflater r5, android.view.View r6) {
        /*
            r4 = this;
            if (r6 == 0) goto La
            java.lang.Object r0 = r6.getTag()
            boolean r0 = r0 instanceof com.tencent.mm.ui.chatting.viewitems.ja
            if (r0 != 0) goto L48
        La:
            com.tencent.mm.ui.chatting.viewitems.zi r6 = new com.tencent.mm.ui.chatting.viewitems.zi
            r0 = 2131493723(0x7f0c035b, float:1.8610934E38)
            r6.<init>(r5, r0)
            java.lang.Class<t75.k> r5 = t75.k.class
            bv4.m r5 = bv4.n0.c(r5)
            t75.k r5 = (t75.k) r5
            t75.l r5 = (t75.l) r5
            r5.Ca()
            in.w r5 = new in.w
            r5.<init>()
            r0 = 0
            r5.f271199c = r0
            com.tencent.mm.ui.chatting.viewitems.ja r0 = new com.tencent.mm.ui.chatting.viewitems.ja
            r0.<init>()
            r0.create(r6)
            r6.setTag(r0)
            android.widget.FrameLayout r1 = r0.f191564c
            if (r1 == 0) goto L46
            android.content.Context r2 = r6.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            android.view.View r2 = r5.a(r2)
            r1.addView(r2)
        L46:
            r0.f191565d = r5
        L48:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.ka.B(android.view.LayoutInflater, android.view.View):android.view.View");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        Object tag = view != null ? view.getTag() : null;
        gt gtVar = tag instanceof gt ? (gt) tag : null;
        int iC = gtVar != null ? gtVar.c() : 0;
        if (g4Var == null) {
            return true;
        }
        nx4.c cVar = this.f191635s;
        kotlin.jvm.internal.o.d(cVar);
        g4Var.c(iC, 100, 0, cVar.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f191635s = cVar;
        ja jaVar = g0Var instanceof ja ? (ja) g0Var : null;
        if (jaVar == null) {
            return;
        }
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var != null ? i8Var.j() : null, "msg", null);
        String str2 = mapC != null ? (String) mapC.get(".msg.appmsg.introductioninfo") : null;
        a05.b bVar = new a05.b();
        if (str2 == null) {
            str2 = "";
        }
        bVar.fromXml(str2);
        a05.d dVar = new a05.d();
        ArrayList arrayList = new ArrayList();
        LinkedList<a05.a> linkedListK = bVar.k();
        if (linkedListK != null) {
            for (a05.a aVar : linkedListK) {
                a05.c cVar2 = new a05.c();
                cVar2.f102d = aVar.getTitle();
                cVar2.f103e = aVar.m();
                cVar2.f104f = aVar.k();
                arrayList.add(cVar2);
            }
        }
        dVar.f105d = arrayList;
        yw0.n nVar = jaVar.f191565d;
        if (nVar != null) {
            nVar.b(dVar);
        }
        View view = jaVar.f191563b;
        if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFunctionGuideList$AppMsgFunctionGuideListHolder", "updateView$app_release", "(Lcom/tencent/mm/ui/chatting/welcome/ChattingFunctionGuideListViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFunctionGuideList$AppMsgFunctionGuideListHolder", "updateView$app_release", "(Lcom/tencent/mm/ui/chatting/welcome/ChattingFunctionGuideListViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = jaVar.userTV;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = jaVar.timeTV;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }
}
