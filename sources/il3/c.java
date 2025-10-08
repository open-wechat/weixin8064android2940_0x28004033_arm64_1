package il3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f270824d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f270825e;

    public c(List datas, Context context) {
        o.g(datas, "datas");
        o.g(context, "context");
        this.f270824d = datas;
        this.f270825e = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f270824d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        b holder = (b) h3Var;
        o.g(holder, "holder");
        CharSequence charSequence = (CharSequence) this.f270824d.get(i16);
        TextView textView = holder.f270823d;
        textView.setText(charSequence);
        int i17 = i16 % 2;
        Context context = this.f270825e;
        if (i17 == 0) {
            textView.setBackgroundColor(context.getResources().getColor(R.color.aar));
        } else {
            textView.setBackgroundColor(context.getResources().getColor(R.color.aaw));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f270825e).inflate(R.layout.cfi, (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        return new b(this, viewInflate);
    }
}
