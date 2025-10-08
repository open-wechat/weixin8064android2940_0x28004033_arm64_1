package cc4;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes13.dex */
public final class d extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        itemView.setOnClickListener(null);
    }

    @Override // cc4.c
    public void h(c1 trackInfo) {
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

    @Override // cc4.c
    public void j(c1 trackInfo, boolean z16) {
        kotlin.jvm.internal.o.g(trackInfo, "trackInfo");
    }
}
