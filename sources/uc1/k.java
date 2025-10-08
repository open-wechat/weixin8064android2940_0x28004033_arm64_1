package uc1;

import android.text.format.DateUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.o;
import wq4.m37;
import wq4.n37;
import wq4.o37;

/* loaded from: classes4.dex */
public final class k extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f372055d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final SimpleDateFormat f372056e;

    /* renamed from: f, reason: collision with root package name */
    public final SimpleDateFormat f372057f;

    public k() {
        Locale locale = Locale.US;
        this.f372056e = new SimpleDateFormat("HH:mm", locale);
        this.f372057f = new SimpleDateFormat("MM/dd HH:mm", locale);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f372055d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        l holder = (l) h3Var;
        o.g(holder, "holder");
        ArrayList arrayList = this.f372055d;
        try {
            m37 m37Var = (m37) arrayList.get(i16);
            o.d(m37Var);
            TextView textView = holder.f372058d;
            if (textView != null) {
                n37 n37Var = m37Var.f404637e;
                textView.setText(n37Var != null ? n37Var.f405360e : null);
            }
            TextView textView2 = holder.f372060f;
            if (textView2 != null) {
                long j16 = m37Var.f404638f * 1000;
                textView2.setText(DateUtils.isToday(j16) ? this.f372056e.format(new Date(j16)) : this.f372057f.format(new Date(j16)));
            }
            TextView textView3 = holder.f372059e;
            if (textView3 != null) {
                o37 o37Var = m37Var.f404636d;
                String str = o37Var != null ? o37Var.f406231e : null;
                if (str == null || str.length() == 0) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setVisibility(0);
                    textView3.setText(textView3.getContext().getString(R.string.a49, str));
                }
            }
            View view = holder.f372061g;
            if (view == null) {
                return;
            }
            int i17 = i16 != arrayList.size() - 1 ? 4 : 0;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i17));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ui/privacy/use_record/PrivacyUseRecordAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/appbrand/ui/privacy/use_record/PrivacyUseRecordViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/privacy/use_record/PrivacyUseRecordAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/appbrand/ui/privacy/use_record/PrivacyUseRecordViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrandPrivacyUseRecordPage", "onBindViewHolder, get useRecord fail since " + e16 + ", position: " + i16, null);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        return new l(parent);
    }

    public final void v(List fetchedUseRecordList) {
        o.g(fetchedUseRecordList, "fetchedUseRecordList");
        ArrayList arrayList = this.f372055d;
        int size = arrayList.size();
        int size2 = fetchedUseRecordList.size();
        m2.j("MicroMsg.AppBrandPrivacyUseRecordPage", "appendFetchedUseRecordList, posInsert: " + size + ", insertCount: " + size2, null);
        arrayList.addAll(fetchedUseRecordList);
        notifyItemRangeInserted(size, size2);
    }
}
