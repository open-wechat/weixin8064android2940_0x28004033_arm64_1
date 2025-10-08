package qz2;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.widget.MMLabelPanel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class o extends c {

    /* renamed from: g, reason: collision with root package name */
    public final String f341216g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f341217h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f341216g = "MicroMsg.MyLabelPanel";
        this.f341217h = oh5.h.a(new n(this));
    }

    @Override // qz2.c
    public String D3() {
        return this.f341216g;
    }

    @Override // qz2.c
    public void E3() {
        super.E3();
        View viewI3 = I3();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewI3, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/label/MyLabelPanel", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewI3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewI3, "com/tencent/mm/plugin/label/ui/label/MyLabelPanel", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById = I3().findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((TextView) viewFindViewById).setText(R.string.nxt);
        oh5.g gVar = this.f341217h;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/label/MyLabelPanel", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/label/ui/label/MyLabelPanel", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((View) value2).setOnClickListener(new l(this));
        B3().setNeedNewLebal(true);
        MMLabelPanel mMLabelPanelB3 = B3();
        mMLabelPanelB3.U = R.layout.e19;
        mMLabelPanelB3.V = null;
        mMLabelPanelB3.x();
        mMLabelPanelB3.postInvalidate();
        B3().setClickNewLebalCallBack(new m(this));
    }

    @Override // qz2.c
    public void F3(ArrayList selectedList) {
        kotlin.jvm.internal.o.g(selectedList, "selectedList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = C3().f341206f.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (selectedList.contains(str)) {
                arrayList.add(str);
            } else {
                arrayList2.add(str);
            }
        }
        arrayList.addAll(arrayList2);
        B3().r(selectedList, arrayList);
        B3().v(this.f341191e, this.f341190d, "3", 33926);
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
            ie0.a.d(viewI3, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/label/MyLabelPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewI3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewI3, "com/tencent/mm/plugin/label/ui/label/MyLabelPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewI32 = I3();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewI32, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/label/MyLabelPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewI32.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewI32, "com/tencent/mm/plugin/label/ui/label/MyLabelPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public View I3() {
        View viewFindViewById = findViewById(R.id.tb8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    @Override // qz2.c
    /* renamed from: J3, reason: merged with bridge method [inline-methods] */
    public MMLabelPanel B3() {
        View viewFindViewById = I3().findViewById(R.id.tb7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (MMLabelPanel) viewFindViewById;
    }
}
