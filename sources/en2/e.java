package en2;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.plugin.view.RecordTypeSelectView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e extends c2 {

    /* renamed from: d */
    public final Context f222216d;

    /* renamed from: e */
    public final /* synthetic */ RecordTypeSelectView f222217e;

    public e(RecordTypeSelectView recordTypeSelectView, Context context) {
        o.g(context, "context");
        this.f222217e = recordTypeSelectView;
        this.f222216d = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f222217e.f123018e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 viewHolder, int i16) {
        o.g(viewHolder, "viewHolder");
        View view = viewHolder.itemView;
        o.e(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        RecordTypeSelectView recordTypeSelectView = this.f222217e;
        textView.setText((CharSequence) recordTypeSelectView.f123018e.get(i16));
        float fMeasureText = textView.getPaint().measureText((String) recordTypeSelectView.f123018e.get(i16));
        Context context = this.f222216d;
        float fH = fMeasureText + is4.a.h(context, R.dimen.d7);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ((RecyclerView.LayoutParams) layoutParams).setMarginStart(i16 == 0 ? (is4.a.B(context) - ((int) fH)) / 2 : 0);
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        o.e(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ((RecyclerView.LayoutParams) layoutParams2).setMarginEnd(i16 == getItemCount() + (-1) ? (is4.a.B(context) - ((int) fH)) / 2 : 0);
        textView.setAlpha(i16 == recordTypeSelectView.f123019f ? 1.0f : 0.5f);
        textView.setTag(Integer.valueOf(i16));
        textView.setOnClickListener(new c(recordTypeSelectView, i16));
        if (recordTypeSelectView.f123024n) {
            if (i16 == recordTypeSelectView.f123019f) {
                textView.setTypeface(Typeface.DEFAULT_BOLD);
            } else {
                textView.setTypeface(Typeface.DEFAULT);
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        return new d(LayoutInflater.from(this.f222216d).inflate(R.layout.b82, parent, false));
    }
}
