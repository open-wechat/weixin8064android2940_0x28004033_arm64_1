package hl;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class f1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262613a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f262614b;

    /* renamed from: c, reason: collision with root package name */
    public CheckBox f262615c;

    public f1(View view) {
        this.f262613a = view;
    }

    public CheckBox a() {
        if (this.f262615c == null) {
            this.f262615c = (CheckBox) this.f262613a.findViewById(R.id.sku);
        }
        return this.f262615c;
    }

    public TextView b() {
        if (this.f262614b == null) {
            this.f262614b = (TextView) this.f262613a.findViewById(R.id.f43582u24);
        }
        return this.f262614b;
    }
}
