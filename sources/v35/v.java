package v35;

import android.app.Activity;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import nt0.n8;
import rg0.j1;

/* loaded from: classes7.dex */
public final class v extends a {

    /* renamed from: f, reason: collision with root package name */
    public final pt0.g f378102f = new u(this);

    @Override // v35.l
    public int h() {
        int i16 = u35.a.f369701g;
        return u35.a.f369710s;
    }

    @Override // v35.l
    public List i(nx4.c context, nx4.p talkerInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talkerInfo, "talkerInfo");
        Activity activityG = this.f186947d.g();
        com.tencent.mm.ui.conversation.banner.i iVar = com.tencent.mm.ui.conversation.banner.i.CHATTING_SECURITY_BANNER_V2;
        Object[] objArr = new Object[3];
        objArr[0] = talkerInfo.f315289a;
        String str = talkerInfo.f315290b;
        if (str == null) {
            str = "";
        }
        objArr[1] = str;
        objArr[2] = Boolean.valueOf(talkerInfo.f315292d);
        yp4.a aVarA = com.tencent.mm.ui.conversation.banner.j.a(activityG, iVar, objArr);
        Objects.toString(aVarA);
        if (aVarA == null || ((yp4.b) aVarA).f438413h == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(new u35.j(aVarA));
        return linkedList;
    }

    @Override // v35.l
    public t35.c l(int i16, nx4.c ui6, com.tencent.mm.ui.tipsbar.d tipsBarContext) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        return new t35.z(ui6, tipsBarContext, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        n8.b().p().a(this.f378102f);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        if (j1.b().m()) {
            pt0.f fVarP = n8.b().p();
            ((ArrayList) fVarP.f330578a).remove(this.f378102f);
        }
    }
}
