package qz2;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.widget.MMLabelPanel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.l3;
import gl.d2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import lt4.d0;
import lt4.u;
import lt4.u0;
import ph5.n0;
import ph5.p0;

/* loaded from: classes.dex */
public final class r extends c {

    /* renamed from: g */
    public final String f341220g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f341220g = "MicroMsg.RecommendLabelPanel";
    }

    @Override // qz2.c
    public String D3() {
        return this.f341220g;
    }

    @Override // qz2.c
    public void E3() throws Throwable {
        List listT;
        super.E3();
        View viewI3 = I3();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewI3, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/label/RecommendLabelPanel", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewI3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewI3, "com/tencent/mm/plugin/label/ui/label/RecommendLabelPanel", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById = I3().findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((TextView) viewFindViewById).setText(R.string.nxw);
        B3().e();
        B3().setMaxLineLimit(2);
        String str = this.f341190d;
        if (str != null) {
            l3 l3VarAa = kz2.r.aa();
            if (l3VarAa != null) {
                LinkedList linkedList = new LinkedList();
                lt4.a aVar = d2.f248862s;
                linkedList.add(aVar.u());
                linkedList.add(d2.f248860q.u());
                d0 d0VarH = d2.f248857n.h(d2.f248859p);
                u uVar = (u) new u0(aVar.z()).d(aVar.q(0));
                uVar.f(d2.f248861r.i(0));
                d0VarH.f300465d = uVar;
                d0VarH.f300467f = linkedList;
                List listL = d0VarH.a().l(l3VarAa.f183596d);
                listT = n0.T(((ArrayList) listL).isEmpty() ? new ArrayList() : new ArrayList(listL));
            } else {
                listT = null;
            }
            StringBuilder sb6 = new StringBuilder("load labelsByLastUse: ");
            sb6.append(listT != null ? Integer.valueOf(listT.size()) : null);
            m2.j(this.f341220g, sb6.toString(), null);
            if (listT == null || listT.isEmpty()) {
                listT = p0.f327427d;
            }
            if (true ^ listT.isEmpty()) {
                B3().r(C3().f341204d, n0.I0(listT, 5));
                B3().v(this.f341191e, str, "2", 33926);
                View viewI32 = I3();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewI32, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/label/RecommendLabelPanel", "initRecommendLabels", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewI32.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewI32, "com/tencent/mm/plugin/label/ui/label/RecommendLabelPanel", "initRecommendLabels", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    @Override // qz2.c
    public void F3(ArrayList selectedList) {
        kotlin.jvm.internal.o.g(selectedList, "selectedList");
        B3().setTagsSelected(selectedList);
    }

    @Override // qz2.c
    public void G3(String keyword, List list) {
        kotlin.jvm.internal.o.g(keyword, "keyword");
        if (list != null) {
            View viewI3 = I3();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewI3, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/label/RecommendLabelPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewI3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewI3, "com/tencent/mm/plugin/label/ui/label/RecommendLabelPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        boolean z16 = B3().getTagCount() > 0;
        View viewI32 = I3();
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(viewI32, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/label/RecommendLabelPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewI32.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewI32, "com/tencent/mm/plugin/label/ui/label/RecommendLabelPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public View I3() {
        View viewFindViewById = findViewById(R.id.tb9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    @Override // qz2.c
    /* renamed from: J3 */
    public MMLabelPanel B3() {
        View viewFindViewById = I3().findViewById(R.id.tb7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (MMLabelPanel) viewFindViewById;
    }
}
