package lb1;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public final class i2 implements i0 {

    /* renamed from: a */
    public final Context f297147a;

    /* renamed from: b */
    public final h0 f297148b;

    /* renamed from: c */
    public final int f297149c;

    /* renamed from: d */
    public final View f297150d;

    /* renamed from: e */
    public final y f297151e;

    /* renamed from: f */
    public final TextView f297152f;

    /* renamed from: g */
    public final View f297153g;

    /* renamed from: h */
    public final TextView f297154h;

    public i2(Context mContext, h0 h0Var) {
        SpannableString spannableStringK9;
        kotlin.jvm.internal.o.g(mContext, "mContext");
        this.f297147a = mContext;
        this.f297148b = h0Var;
        this.f297149c = 3;
        View viewInflate = View.inflate(mContext, R.layout.fu, null);
        this.f297150d = viewInflate;
        RecyclerView recyclerView = viewInflate != null ? (RecyclerView) viewInflate.findViewById(R.id.kut) : null;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(mContext));
        }
        y yVar = new y(mContext, new ArrayList(), new g2(this));
        this.f297151e = yVar;
        if (recyclerView != null) {
            recyclerView.setAdapter(yVar);
        }
        TextView textView = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.kuk) : null;
        this.f297152f = textView;
        if (textView != null) {
            textView.setOnClickListener(new h2(this));
        }
        this.f297153g = viewInflate != null ? viewInflate.findViewById(R.id.kus) : null;
        TextView textView2 = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.kur) : null;
        if (textView2 != null) {
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (textView2 != null) {
            if (h0Var != null) {
                b2 b2Var = (b2) h0Var;
                spannableStringK9 = l1.f297216a.a().k9(b2Var.f297093a, b2Var.f297094b, b2Var.f297095c);
            } else {
                spannableStringK9 = null;
            }
            textView2.setText(spannableStringK9);
        }
        this.f297154h = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.kul) : null;
    }

    public void a(boolean z16, List phoneItems) {
        kotlin.jvm.internal.o.g(phoneItems, "phoneItems");
        y yVar = this.f297151e;
        if (yVar != null) {
            yVar.f297322g = z16;
        }
        if (yVar != null) {
            yVar.notifyDataSetChanged();
        }
        if (yVar != null) {
            yVar.f297322g = z16;
            yVar.f297320e = (ArrayList) phoneItems;
            yVar.notifyDataSetChanged();
        }
        View view = this.f297153g;
        int i16 = this.f297149c;
        TextView textView = this.f297152f;
        if (z16 || phoneItems.size() >= i16) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberManagerView", "updateView", "(ZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberManagerView", "updateView", "(ZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (view != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberManagerView", "updateView", "(ZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberManagerView", "updateView", "(ZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        TextView textView2 = this.f297154h;
        if (z16) {
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
        } else if (phoneItems.size() >= i16) {
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(0);
        } else {
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
        }
    }
}
