package fu4;

import android.app.Activity;
import com.tencent.mm.ui.widget.dialog.e2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.c0;
import yt4.h0;

/* loaded from: classes8.dex */
public final class g implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f233688a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f233689b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f233690c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f233691d;

    public g(c0 c0Var, Activity activity, h0 h0Var, c0 c0Var2) {
        this.f233688a = c0Var;
        this.f233689b = activity;
        this.f233690c = h0Var;
        this.f233691d = c0Var2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        LinkedList linkedList;
        if (this.f233688a.f292771d) {
            return;
        }
        t tVar = t.f233727a;
        HashMap map = t.f233728b;
        StringBuilder sb6 = new StringBuilder();
        Activity activity = this.f233689b;
        sb6.append(activity);
        sb6.append('_');
        h0 h0Var = this.f233690c;
        sb6.append(h0Var.f439632d);
        oh5.l lVar = (oh5.l) map.get(sb6.toString());
        if (lVar != null && (linkedList = (LinkedList) lVar.f319908e) != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((di5.l) it.next()).invoke(Boolean.valueOf(this.f233691d.f292771d));
            }
        }
        t tVar2 = t.f233727a;
        t.f233728b.remove(activity + '_' + h0Var.f439632d);
    }
}
