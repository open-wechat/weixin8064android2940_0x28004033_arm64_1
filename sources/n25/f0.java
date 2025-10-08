package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.autogen.events.OpenNoteFromSessionEvent;
import dl.un;
import java.util.ArrayList;
import vz1.g4;
import vz1.s3;
import wq4.vl0;

/* loaded from: classes7.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ sx4.c f308444d;

    /* renamed from: e */
    public final /* synthetic */ Context f308445e;

    /* renamed from: f */
    public final /* synthetic */ qn4.c f308446f;

    public f0(sx4.c cVar, Context context, qn4.c cVar2) {
        this.f308444d = cVar;
        this.f308445e = context;
        this.f308446f = cVar2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ChattingNoteView$onUpdateViewModel$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sx4.c cVar = this.f308444d;
        long j16 = cVar.getLong(cVar.f25376d + 0);
        Context context = this.f308445e;
        if (j16 > 0) {
            OpenNoteFromSessionEvent openNoteFromSessionEvent = new OpenNoteFromSessionEvent();
            un unVar = openNoteFromSessionEvent.f51947g;
            unVar.f214266c = context;
            unVar.f214264a = cVar.getLong(cVar.f25376d + 0);
            openNoteFromSessionEvent.f51947g.f214269f = cVar.getString(cVar.f25376d + 1);
            un unVar2 = openNoteFromSessionEvent.f51947g;
            unVar2.f214267d = false;
            bn4.b bVarM = this.f308446f.m();
            unVar2.f214265b = bVarM != null ? bVarM.getString(bVarM.f17155e + 43) : null;
            openNoteFromSessionEvent.f51947g.f214270g = 6;
            openNoteFromSessionEvent.e();
        } else if (cVar.k() > 0) {
            ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(cVar.k()), new vl0());
        }
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingNoteView$onUpdateViewModel$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
