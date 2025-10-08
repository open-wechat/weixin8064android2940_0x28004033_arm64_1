package jx4;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.chatting.j3;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.r1;
import ej.m;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f284600d;

    /* renamed from: e */
    public final /* synthetic */ List f284601e;

    /* renamed from: f */
    public final /* synthetic */ Activity f284602f;

    /* renamed from: g */
    public final /* synthetic */ i1 f284603g;

    /* renamed from: h */
    public final /* synthetic */ d3 f284604h;

    /* renamed from: i */
    public final /* synthetic */ di5.a f284605i;

    /* renamed from: m */
    public final /* synthetic */ m f284606m;

    public f(j jVar, List list, Activity activity, i1 i1Var, d3 d3Var, di5.a aVar, m mVar) {
        this.f284600d = jVar;
        this.f284601e = list;
        this.f284602f = activity;
        this.f284603g = i1Var;
        this.f284604h = d3Var;
        this.f284605i = aVar;
        this.f284606m = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/sheet/ForwardBottomSheetHelper$tryDecorateBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f284600d;
        if (jVar != null) {
            jVar.b(3);
        }
        if (j3.s(this.f284601e)) {
            Activity activity = this.f284602f;
            r1 r1Var = new r1(activity);
            r1Var.g(activity.getString(R.string.nah));
            r1Var.a(true);
            r1Var.m(R.string.o7t);
            r1Var.b(new e(this.f284602f, this.f284603g, this.f284601e, this.f284604h, this.f284600d, this.f284605i, this.f284606m));
            r1Var.o();
        } else {
            g.f284607a.a(this.f284602f, this.f284603g, this.f284601e, this.f284604h, this.f284600d, this.f284605i, this.f284606m);
        }
        this.f284603g.t();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/sheet/ForwardBottomSheetHelper$tryDecorateBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
