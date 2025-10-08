package g24;

import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.GregorianCalendar;
import java.util.List;
import wk5.n0;

/* loaded from: classes4.dex */
public final class g extends h {
    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f235259d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        long timeInMillis;
        f holder = (f) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f235259d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        String str = (String) obj;
        if (kotlin.jvm.internal.o.b(str, "")) {
            return;
        }
        u14.a aVar = u14.b.f368961a;
        try {
            List listB0 = n0.b0(str, new String[]{"-"}, false, 0, 6, null);
            timeInMillis = new GregorianCalendar(Integer.parseInt((String) listB0.get(0)), Integer.parseInt((String) listB0.get(1)) - 1, Integer.parseInt((String) listB0.get(2))).getTimeInMillis();
        } catch (Exception e16) {
            u14.a aVar2 = u14.b.f368961a;
            m2.n("MicroMsg.StoryTimeUtil", e16, e16.getMessage(), new Object[0]);
            timeInMillis = 0;
        }
        CharSequence charSequence = DateFormat.format(a3.f181960a.getString(R.string.jms), timeInMillis);
        kotlin.jvm.internal.o.f(charSequence, "format(...)");
        List listB02 = n0.b0(charSequence, new String[]{":"}, false, 0, 6, null);
        int size = listB02.size();
        TextView textView = holder.f235254e;
        if (size == 3) {
            textView.setText(((String) listB02.get(1)) + ((String) listB02.get(2)));
        }
        ah0.v.c(textView);
        holder.f235253d.setBackground(null);
        holder.f235255f.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.cwl, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new f(this, viewInflate);
    }
}
