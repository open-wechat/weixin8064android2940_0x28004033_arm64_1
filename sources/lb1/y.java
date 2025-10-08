package lb1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class y extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f297319d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f297320e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f297321f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f297322g;

    public y(Context context, ArrayList phoneItems, di5.l onPhoneItemRemove) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(phoneItems, "phoneItems");
        kotlin.jvm.internal.o.g(onPhoneItemRemove, "onPhoneItemRemove");
        this.f297319d = context;
        this.f297320e = phoneItems;
        this.f297321f = onPhoneItemRemove;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f297320e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        x holder = (x) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f297320e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        PhoneItem phoneItem = (PhoneItem) obj;
        holder.f297308f.setText(phoneItem.f82303e);
        boolean z16 = phoneItem.f82309n;
        y yVar = holder.f297306d;
        TextView textView = holder.f297309g;
        if (z16) {
            textView.setText(yVar.f297319d.getString(R.string.a3x));
        } else {
            textView.setText("");
        }
        boolean z17 = yVar.f297322g;
        ImageView imageView = holder.f297307e;
        if (!z17 || phoneItem.f82309n) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            imageView.setOnClickListener(new w(holder, phoneItem));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f44159ft, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new x(this, viewInflate);
    }
}
