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
public final class l0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f297214d;

    /* renamed from: e */
    public final ArrayList f297215e;

    public l0(String appId, Context context, ArrayList phoneItems) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(phoneItems, "phoneItems");
        this.f297214d = context;
        this.f297215e = phoneItems;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f297215e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        boolean z16;
        j0 holder = (j0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f297215e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        PhoneItem phoneItem = (PhoneItem) obj;
        TextView textView = holder.f297158e;
        textView.setText(phoneItem.f82303e);
        String str = phoneItem.f82302d;
        int length = str.length();
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                z16 = true;
                break;
            } else {
                if (!Character.isDigit(str.charAt(i17))) {
                    z16 = false;
                    break;
                }
                i17++;
            }
        }
        if (z16) {
            StringBuilder sb6 = new StringBuilder();
            int length2 = str.length() - 1;
            for (int i18 = 0; i18 < length2; i18++) {
                sb6.append(str.charAt(i18));
                sb6.append(' ');
            }
            sb6.append(str.charAt(length2));
            String string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            textView.setContentDescription(string);
        }
        boolean z17 = phoneItem.f82309n;
        l0 l0Var = holder.f297157d;
        TextView textView2 = holder.f297159f;
        if (z17) {
            textView2.setText(l0Var.f297214d.getString(R.string.a3x));
        } else {
            textView2.setText("");
        }
        int i19 = phoneItem.f82310o ? 0 : 8;
        ImageView imageView = holder.f297160g;
        imageView.setVisibility(i19);
        if (phoneItem.f82310o) {
            imageView.setContentDescription(l0Var.f297214d.getString(R.string.g6m));
        }
        if (phoneItem.f82310o) {
            return;
        }
        holder.itemView.setOnClickListener(new k0(this, phoneItem));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.ft, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new j0(this, viewInflate);
    }
}
