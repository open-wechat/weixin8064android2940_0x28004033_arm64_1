package vz4;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.autogen.events.OpenNoteFromSessionEvent;
import com.tencent.mm.storage.i8;
import dl.un;
import java.util.ArrayList;
import nt0.s9;

/* loaded from: classes7.dex */
public final class n0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f387714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f387715e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ju0.o f387716f;

    public n0(nx4.c cVar, i8 i8Var, ju0.o oVar) {
        this.f387714d = cVar;
        this.f387715e = i8Var;
        this.f387716f = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String xml;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemAppMsgNoteMvvm$Companion$fillNoteView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xn4.w wVar = this.f387716f.f284242g;
        iz4.e eVar = (iz4.e) bv4.n0.c(iz4.e.class);
        nx4.c cVar = this.f387714d;
        Activity activityG = cVar.g();
        i8 i8Var = this.f387715e;
        if (!((fn.e) eVar).Ia(activityG, i8Var.G, null)) {
            OpenNoteFromSessionEvent openNoteFromSessionEvent = new OpenNoteFromSessionEvent();
            openNoteFromSessionEvent.f51947g.f214266c = cVar.g();
            openNoteFromSessionEvent.f51947g.f214264a = i8Var.getMsgId();
            openNoteFromSessionEvent.f51947g.f214269f = i8Var.V0();
            openNoteFromSessionEvent.f51947g.f214267d = cVar.B();
            un unVar = openNoteFromSessionEvent.f51947g;
            if (wVar == null || (xml = wVar.toXml()) == null) {
                xml = "";
            }
            unVar.f214265b = xml;
            un unVar2 = openNoteFromSessionEvent.f51947g;
            unVar2.f214270g = 6;
            unVar2.f214272i = s9.q(i8Var);
            openNoteFromSessionEvent.f51947g.f214273j = i8Var.Y1();
            openNoteFromSessionEvent.e();
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemAppMsgNoteMvvm$Companion$fillNoteView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
