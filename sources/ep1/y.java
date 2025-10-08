package ep1;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.edittext.PasterEditText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.g45;

/* loaded from: classes7.dex */
public class y extends androidx.recyclerview.widget.c2 implements View.OnClickListener, TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final List f222912d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f222913e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f222914f;

    /* renamed from: g, reason: collision with root package name */
    public w f222915g;

    /* renamed from: h, reason: collision with root package name */
    public TextWatcher f222916h;

    public y(Context context, List list) {
        this.f222914f = context;
        this.f222912d = list;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.f222916h.afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        this.f222916h.beforeTextChanged(charSequence, i16, i17, i18);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        boolean z16 = this.f222913e;
        List list = this.f222912d;
        return z16 ? list.size() + 1 : list.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        x xVar = (x) h3Var;
        xVar.itemView.setTag(Integer.valueOf(i16));
        List list = this.f222912d;
        int size = list.size();
        LinearLayout linearLayout = xVar.f222886f;
        TextView textView = xVar.f222887g;
        if (i16 == size) {
            textView.setText(R.string.b_j);
            linearLayout.setContentDescription(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kdy, this.f222914f.getString(R.string.b_j)));
        } else {
            textView.setText(((g45) list.get(i16)).f399619d);
            linearLayout.setContentDescription(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kdy, ((g45) list.get(i16)).f399619d));
        }
        if (i16 == 0) {
            View view = xVar.f222888h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/collect/model/CollectQrCodeUsageAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/collect/model/CollectQrCodeUsageAdapter$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/collect/model/CollectQrCodeUsageAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/collect/model/CollectQrCodeUsageAdapter$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        xVar.f222885e.setVisibility(4);
        xVar.f222884d.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/collect/model/CollectQrCodeUsageAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f222915g;
        if (wVar != null) {
            wVar.a(view, ((Integer) view.getTag()).intValue());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/collect/model/CollectQrCodeUsageAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        View viewInflate = LayoutInflater.from(this.f222914f).inflate(R.layout.f44754zd, viewGroup, false);
        viewInflate.setOnClickListener(this);
        ((PasterEditText) viewInflate.findViewById(R.id.c3k)).addTextChangedListener(this);
        return new x(this, viewInflate);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        this.f222916h.onTextChanged(charSequence, i16, i17, i18);
    }
}
