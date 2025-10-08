package w25;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.view.ChatRoomPreviewHalfScreen;
import d05.j0;
import d35.l2;
import d35.w2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import nt0.s1;
import nt0.t1;
import nt0.w1;
import nt0.x1;
import p53.u0;
import r53.i3;
import rg0.j1;
import s25.j;
import x90.x;

/* loaded from: classes.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f388684d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f388685e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f388686f;

    public f(g gVar, s0 s0Var, j jVar) {
        this.f388684d = gVar;
        this.f388685e = s0Var;
        this.f388686f = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/mvvm/item/extension/conversation/SelectChatroomConversationListItemExtension$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f388685e.f20431e;
        o.f(context, "getContext(...)");
        String userName = this.f388686f.f351530f;
        this.f388684d.getClass();
        m2.j("MicroMsg.SelectChatroomConversationListItemExtension", "goToRoomMember() called with: roomId = " + userName, null);
        ((t1) ((ao1.e) n0.c(ao1.e.class))).getClass();
        List listM = s1.m(userName);
        if (!x8.L0(listM)) {
            Intent intent = new Intent();
            o.g(userName, "userName");
            ((o53.a) ((u0) n0.c(u0.class))).getClass();
            String string = ((w90.e) ((x) n0.c(x.class))).Ia(context, x1.c(userName), is4.a.h(context, R.dimen.f36708ia)).toString();
            if (string == null) {
                string = "";
            }
            intent.putExtra("titile", string);
            j0.a(intent, d35.b.class);
            j0.a(intent, z25.c.class);
            j0.a(intent, w2.class);
            j0.a(intent, l2.class);
            intent.putExtra("KEY_NEED_SEAR_HEADER", false);
            String strS = w1.s();
            o.d(listM);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listM.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str = (String) next;
                o.d(str);
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
                if (d3VarN != null && d3VarN.u2()) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                if (!((String) next2).equals(strS)) {
                    arrayList3.add(next2);
                }
            }
            intent.putExtra("custom_contact", x8.c1(arrayList3, ","));
            j15.c cVar = new j15.c();
            cVar.f276078a.f276079a = context;
            cVar.d(intent);
            cVar.e(true);
            cVar.a("com.tencent.mm.ui.mvvm.MvvmContactListUI");
            cVar.b(ChatRoomPreviewHalfScreen.class);
            cVar.f();
        }
        ie0.a.h(this, "com/tencent/mm/ui/mvvm/item/extension/conversation/SelectChatroomConversationListItemExtension$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
