package k82;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import wq4.no1;

/* loaded from: classes3.dex */
public final class h1 extends c2 {

    /* renamed from: d */
    public final List f287167d;

    /* renamed from: e */
    public final /* synthetic */ l1 f287168e;

    public h1(l1 l1Var, List itemList) {
        kotlin.jvm.internal.o.g(itemList, "itemList");
        this.f287168e = l1Var;
        this.f287167d = itemList;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f287167d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        f1 holder = (f1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = holder.f287157d;
        v(textView);
        TextView textView2 = holder.f287158e;
        v(textView2);
        List list = this.f287167d;
        textView2.setTextSize(list.size() > 5 ? 15.0f : 17.0f);
        textView.setTextSize(list.size() <= 5 ? 17.0f : 15.0f);
        textView2.setText(String.valueOf(((no1) list.get(i16)).getInteger(0)));
        holder.itemView.setOnClickListener(new g1(this.f287168e, this, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f287168e.f287195a).inflate(R.layout.as6, (ViewGroup) null);
        kotlin.jvm.internal.o.d(viewInflate);
        return new f1(this, viewInflate);
    }

    public final void v(TextView textView) {
        try {
            textView.setTypeface(Typeface.createFromAsset(this.f287168e.f287195a.getAssets(), "fonts/SF-Pro-Display-BoldItalic.otf"));
        } catch (Exception e16) {
            m2.e("GiftBatchSelectToastWidget", "setLiveGiftTypeFace error", e16);
        }
    }
}
