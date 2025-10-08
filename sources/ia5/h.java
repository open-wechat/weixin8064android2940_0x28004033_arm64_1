package ia5;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.wepicker.view.PickerTextView;
import di5.l;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class h extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f269018d;

    /* renamed from: e, reason: collision with root package name */
    public final int f269019e;

    /* renamed from: f, reason: collision with root package name */
    public final int f269020f;

    /* renamed from: g, reason: collision with root package name */
    public final int f269021g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f269022h;

    /* renamed from: i, reason: collision with root package name */
    public final float f269023i;

    /* renamed from: m, reason: collision with root package name */
    public int f269024m;

    /* renamed from: n, reason: collision with root package name */
    public final l f269025n;

    public h(List array, int i16, int i17, int i18, boolean z16, float f16, int i19, l lVar) {
        o.g(array, "array");
        this.f269018d = array;
        this.f269019e = i16;
        this.f269020f = i17;
        this.f269021g = i18;
        this.f269022h = z16;
        this.f269023i = f16;
        this.f269024m = i19;
        this.f269025n = lVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return (this.f269018d.size() + this.f269019e) - 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        o.g(holder, "holder");
        View view = holder.itemView;
        o.e(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        int i17 = this.f269019e;
        CharSequence charSequence = "";
        if (!(i16 >= 0 && i16 < i17 / 2)) {
            if (!(i16 < getItemCount() && getItemCount() - (i17 / 2) <= i16)) {
                charSequence = (CharSequence) this.f269018d.get(i16 - (i17 / 2));
            }
        }
        textView.setText(charSequence);
        holder.itemView.setOnClickListener(new f(this, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        Context context = parent.getContext();
        o.f(context, "getContext(...)");
        PickerTextView pickerTextView = new PickerTextView(context, null, 0, 6, null);
        pickerTextView.setLayoutParams(new RecyclerView.LayoutParams(-1, this.f269024m));
        pickerTextView.setGravity(17);
        int i17 = this.f269021g;
        pickerTextView.setTextColor(i17);
        pickerTextView.setTextSize(0, this.f269023i);
        pickerTextView.setPTextSelectColor(this.f269020f);
        pickerTextView.setPTextColor(i17);
        pickerTextView.setPTextSelectMedium(this.f269022h);
        return new g(pickerTextView);
    }
}
