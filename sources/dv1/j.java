package dv1;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import cv1.n;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import wq4.dw3;
import yu1.r;

/* loaded from: classes10.dex */
public final class j extends h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, View itemView) {
        super(lVar, itemView);
        o.g(itemView, "itemView");
    }

    @Override // dv1.h
    public void h(int i16, dw3 info) {
        o.g(info, "info");
        yu1.l lVar = r.f439752p;
        if (o.b(info, r.f439755s)) {
            View view = this.itemView;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/ui/adapter/StickerAdapter$MoreStickerViewHolder", "update", "(ILcom/tencent/mm/protocal/protobuf/LensInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emojicapture/ui/adapter/StickerAdapter$MoreStickerViewHolder", "update", "(ILcom/tencent/mm/protocal/protobuf/LensInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.itemView;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emojicapture/ui/adapter/StickerAdapter$MoreStickerViewHolder", "update", "(ILcom/tencent/mm/protocal/protobuf/LensInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/emojicapture/ui/adapter/StickerAdapter$MoreStickerViewHolder", "update", "(ILcom/tencent/mm/protocal/protobuf/LensInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ImageView imageView = this.f216482d;
        o.f(imageView, "<get-icon>(...)");
        n.d(imageView, R.raw.icons_filled_more, imageView.getContext().getResources().getColor(R.color.FG_0));
        this.f216483e.setText(R.string.bv7);
    }
}
