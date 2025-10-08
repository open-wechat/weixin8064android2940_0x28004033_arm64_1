package cc4;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes10.dex */
public final class o extends n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, View itemView) {
        super(rVar, itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        itemView.setOnClickListener(null);
    }

    @Override // cc4.n
    public void h(a trackInfo) {
        kotlin.jvm.internal.o.g(trackInfo, "trackInfo");
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (layoutParams == null) {
            this.itemView.setLayoutParams(new ViewGroup.LayoutParams(trackInfo.f22829c, -1));
            return;
        }
        int i16 = layoutParams.width;
        int i17 = trackInfo.f22829c;
        if (i16 != i17) {
            layoutParams.width = i17;
            this.itemView.setLayoutParams(layoutParams);
        }
    }
}
