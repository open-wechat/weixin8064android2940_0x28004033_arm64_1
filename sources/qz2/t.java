package qz2;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.widget.MMLabelPanel;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import tw4.b7;

/* loaded from: classes.dex */
public final class t extends c {

    /* renamed from: g, reason: collision with root package name */
    public final String f341222g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f341222g = "MicroMsg.SearchLabelPanel";
    }

    @Override // qz2.c
    public String D3() {
        return this.f341222g;
    }

    @Override // qz2.c
    public void E3() {
        super.E3();
        View viewFindViewById = I3().findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((TextView) viewFindViewById).setText(R.string.nxy);
    }

    @Override // qz2.c
    public void G3(String keyword, List list) {
        boolean zContains;
        kotlin.jvm.internal.o.g(keyword, "keyword");
        if (list == null || list.isEmpty()) {
            View viewI3 = I3();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewI3, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/label/SearchLabelPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewI3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewI3, "com/tencent/mm/plugin/label/ui/label/SearchLabelPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewI32 = I3();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewI32, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/label/SearchLabelPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewI32.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewI32, "com/tencent/mm/plugin/label/ui/label/SearchLabelPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        B3().e();
        Iterator it = list.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            k kVarC3 = C3();
            if (str == null) {
                kVarC3.getClass();
                zContains = false;
            } else {
                zContains = kVarC3.f341204d.contains(str);
            }
            B3().d(str, zContains);
            if (str.equals(keyword)) {
                z16 = true;
            }
        }
        if (z16) {
            B3().setNeedNewLebal(false);
            return;
        }
        B3().setNeedNewLebal(true);
        MMLabelPanel mMLabelPanelB3 = B3();
        String string = getActivity().getString(R.string.nxv, keyword);
        mMLabelPanelB3.U = R.layout.e19;
        mMLabelPanelB3.V = string;
        mMLabelPanelB3.x();
        mMLabelPanelB3.postInvalidate();
        B3().setClickNewLebalCallBack(new s(this));
        MMLabelPanel mMLabelPanelB32 = B3();
        if (mMLabelPanelB32.P) {
            m2.j("MicroMsg.Label.MMLabelPanel", "addNeedNewLabel.", null);
            b7 b7Var = mMLabelPanelB32.R;
            if (b7Var == null || b7Var.f367585c == null) {
                mMLabelPanelB32.x();
            }
            mMLabelPanelB32.addView(mMLabelPanelB32.R.f367585c);
        }
    }

    public View I3() {
        View viewFindViewById = findViewById(R.id.tb_);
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
