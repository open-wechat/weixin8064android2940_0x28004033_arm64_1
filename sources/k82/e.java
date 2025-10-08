package k82;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.finder.live.gift.widget.FinderRandomAnimTextView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import java.util.List;

/* loaded from: classes3.dex */
public final class e extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f287131d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderRandomAnimTextView f287132e;

    public e(FinderRandomAnimTextView finderRandomAnimTextView, List itemList) {
        kotlin.jvm.internal.o.g(itemList, "itemList");
        this.f287132e = finderRandomAnimTextView;
        this.f287131d = itemList;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f287131d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View view = holder.itemView;
        TextView textView = view instanceof TextView ? (TextView) view : null;
        if (textView != null) {
            textView.setText("x" + ((String) this.f287131d.get(i16)));
            FinderRandomAnimTextView finderRandomAnimTextView = this.f287132e;
            textView.setTextSize(1, finderRandomAnimTextView.Y1);
            textView.setTextColor(-1);
            textView.setIncludeFontPadding(false);
            try {
                textView.setTypeface(Typeface.createFromAsset(finderRandomAnimTextView.getContext().getAssets(), "fonts/SF-Pro-Display-BoldItalic.otf"));
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        Context context = this.f287132e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new d(new FinderLiveGiftTextView(context));
    }
}
