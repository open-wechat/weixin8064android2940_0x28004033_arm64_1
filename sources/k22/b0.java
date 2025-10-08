package k22;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.v71;

/* loaded from: classes3.dex */
public final class b0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final s f285811e;

    public b0(s sVar) {
        this.f285811e = sVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.dlo;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        l22.e item = (l22.e) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        m2.j("Finder.FinderPoiSearchConvert", "onBindViewHolder type=" + i17 + ", pos=" + i16, null);
        v71 v71Var = item.f295304d;
        String string = v71Var.getString(1);
        if (!(string == null || string.length() == 0)) {
            Editable.Factory factory = Editable.Factory.getInstance();
            String string2 = v71Var.getString(1);
            if (string2 == null) {
                string2 = "";
            }
            Editable editableNewEditable = factory.newEditable(string2);
            EditText editText = (EditText) holder.n(R.id.qvu);
            if (editText != null) {
                editText.setText(editableNewEditable);
            }
        }
        View viewN = holder.n(R.id.qvr);
        if (viewN == null) {
            return;
        }
        int i18 = item.f295306f ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiSearchConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/activity/poi/data/FinderPoiLbsItemData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiSearchConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/activity/poi/data/FinderPoiLbsItemData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        m2.j("Finder.FinderPoiSearchConvert", "onCreateViewHolder type=" + i16, null);
        View viewN = holder.n(R.id.qvx);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiSearchConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiSearchConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        EditText editText = (EditText) holder.n(R.id.qvu);
        WeImageView weImageView = (WeImageView) holder.n(R.id.qvy);
        if (weImageView != null) {
            weImageView.setOnClickListener(new t(editText, holder));
        }
        if (editText != null) {
            editText.setOnClickListener(new u(this));
        }
        if (editText != null) {
            editText.addTextChangedListener(new w(editText, holder, this));
        }
        View viewN2 = holder.n(R.id.qvr);
        if (viewN2 != null) {
            viewN2.setOnClickListener(new a0(holder));
        }
    }
}
