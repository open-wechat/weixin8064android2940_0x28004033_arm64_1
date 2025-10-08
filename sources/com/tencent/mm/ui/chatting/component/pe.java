package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.SeeAccessVerifyInfoUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

@ym.c(exportInterface = hx4.a1.class)
/* loaded from: classes7.dex */
public class pe extends a implements hx4.a1, a63.m {

    /* renamed from: e */
    public jz4.e f187948e;

    /* renamed from: f */
    public jz4.g f187949f;

    /* renamed from: g */
    public jz4.p f187950g;

    /* renamed from: h */
    public z53.d f187951h;

    /* renamed from: i */
    public jz4.n f187952i;

    /* renamed from: m */
    public fp3.f f187953m;

    /* renamed from: n */
    public jz4.a f187954n;

    /* renamed from: o */
    public jz4.c f187955o;

    /* renamed from: p */
    public jz4.b f187956p;

    /* renamed from: q */
    public com.tencent.mm.ui.tools.m5 f187957q;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        jz4.e eVar = this.f187948e;
        if (eVar != null) {
            eVar.c();
            this.f187948e = null;
        }
        jz4.g gVar = this.f187949f;
        if (gVar != null) {
            gVar.c();
            this.f187949f = null;
        }
        jz4.p pVar = this.f187950g;
        if (pVar != null) {
            pVar.c();
            this.f187950g = null;
        }
        z53.d dVar = this.f187951h;
        if (dVar != null) {
            dVar.c();
            this.f187951h = null;
        }
        jz4.n nVar = this.f187952i;
        if (nVar != null) {
            nVar.c();
            this.f187952i = null;
        }
        fp3.f fVar = this.f187953m;
        if (fVar != null) {
            fVar.c();
            this.f187953m = null;
        }
        jz4.a aVar = this.f187954n;
        if (aVar != null) {
            aVar.c();
            this.f187954n = null;
        }
        jz4.c cVar = this.f187955o;
        if (cVar != null) {
            cVar.c();
            this.f187955o = null;
        }
        jz4.b bVar = this.f187956p;
        if (bVar != null) {
            bVar.c();
            this.f187956p = null;
        }
    }

    public void i0(String str, String str2, String str3, String str4, String str5, String str6, LinkedList linkedList, LinkedList linkedList2, LinkedList linkedList3, LinkedList linkedList4, LinkedList linkedList5, com.tencent.mm.storage.i8 i8Var) {
        Intent intent = new Intent(this.f186947d.g(), (Class<?>) SeeAccessVerifyInfoUI.class);
        intent.putExtra("msgLocalId", i8Var.getMsgId());
        intent.putExtra("msgSvrId", i8Var.P0());
        intent.putExtra("msgTalker", i8Var.V0());
        intent.putExtra("invitertitle", this.f186947d.q().getString(R.string.bv, Integer.valueOf(linkedList.size())));
        intent.putExtra("inviterusername", str);
        intent.putExtra("chatroom", str5);
        intent.putExtra("inviterappid", str2);
        intent.putExtra("inviterdescid", str3);
        intent.putExtra("invitationreason", str4);
        intent.putExtra("ticket", str6);
        intent.putExtra(gl.d4.COL_USERNAME, com.tencent.mm.sdk.platformtools.x8.c1(linkedList, ","));
        intent.putExtra("nickname", com.tencent.mm.sdk.platformtools.x8.c1(linkedList2, ","));
        intent.putExtra("descid", com.tencent.mm.sdk.platformtools.x8.c1(linkedList3, ","));
        intent.putExtra("appid", com.tencent.mm.sdk.platformtools.x8.c1(linkedList4, ","));
        intent.putExtra("headimgurl", com.tencent.mm.sdk.platformtools.x8.c1(linkedList5, ","));
        nx4.c cVar = this.f186947d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/NewXmlSysMsgComponent", "dealApproveAddChatRoomMember", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedList;Ljava/util/LinkedList;Ljava/util/LinkedList;Ljava/util/LinkedList;Ljava/util/LinkedList;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cVar.W((Intent) arrayList.get(0));
        ie0.a.f(cVar, "com/tencent/mm/ui/chatting/component/NewXmlSysMsgComponent", "dealApproveAddChatRoomMember", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedList;Ljava/util/LinkedList;Ljava/util/LinkedList;Ljava/util/LinkedList;Ljava/util/LinkedList;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void j0(View view, LinkedList linkedList, String str) {
        if (this.f187957q == null) {
            this.f187957q = new com.tencent.mm.ui.tools.m5(this.f186947d.g());
        }
        this.f187957q.a(view, new me(this), new oe(this, linkedList, str), null);
    }

    public final void k0(long j16, LinkedList linkedList, int i16) {
        if (!((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).f187075r) {
            ((g2) ((hx4.n) this.f186947d.f315255c.a(hx4.n.class))).j0(j16, linkedList, 1, i16);
            return;
        }
        com.tencent.mm.ui.chatting.component.biz.a aVar = (com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class));
        aVar.getClass();
        bu0.x2.ya().G0(aVar.o0());
        LinkedList linkedList2 = new LinkedList();
        List listF0 = aVar.f187066f.F0();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (listF0 != null && listF0.contains(str)) {
                linkedList2.add(str);
            }
        }
        String string = null;
        if (linkedList2.size() == 0) {
            if (linkedList.size() == 1) {
                tw4.e1.x(aVar.f186947d.g(), aVar.f186947d.q().getString(R.string.i4k), null, aVar.f186947d.q().getString(R.string.i4l), new com.tencent.mm.ui.chatting.component.biz.f(aVar));
                return;
            } else {
                tw4.e1.x(aVar.f186947d.g(), aVar.f186947d.q().getString(R.string.i4g), null, aVar.f186947d.q().getString(R.string.i4l), new com.tencent.mm.ui.chatting.component.biz.g(aVar));
                return;
            }
        }
        Resources resourcesQ = aVar.f186947d.q();
        Object[] objArr = new Object[1];
        if (linkedList2.size() > 0) {
            StringBuilder sb6 = new StringBuilder(aVar.f187066f.E0((String) linkedList2.get(0)));
            for (int i17 = 1; i17 < linkedList2.size(); i17++) {
                sb6.append(aVar.f186947d.g().getString(R.string.b08));
                sb6.append(aVar.f187066f.E0((String) linkedList2.get(i17)));
            }
            string = sb6.toString();
        }
        objArr[0] = string;
        tw4.e1.B(aVar.f186947d.g(), resourcesQ.getString(R.string.i4e, objArr), null, aVar.f186947d.q().getString(R.string.i4m), aVar.f186947d.q().getString(R.string.sg), true, new com.tencent.mm.ui.chatting.component.biz.h(aVar, linkedList2), new com.tencent.mm.ui.chatting.component.biz.i(aVar));
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        this.f187950g = new jz4.p(this);
        this.f187949f = new jz4.g(this);
        this.f187948e = new jz4.e(this);
        this.f187951h = new z53.d(this);
        this.f187952i = new jz4.n(this);
        this.f187953m = new fp3.f(this);
        this.f187954n = new jz4.a(this);
        this.f187955o = new jz4.c(this);
        this.f187956p = new jz4.b(this);
    }
}
