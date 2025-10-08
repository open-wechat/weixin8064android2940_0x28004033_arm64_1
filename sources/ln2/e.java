package ln2;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import pu4.p;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class e extends c {

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f298838e;

    /* renamed from: f, reason: collision with root package name */
    public final View f298839f;

    /* renamed from: g, reason: collision with root package name */
    public final View f298840g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f f298841h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, View itemView) {
        super(fVar, itemView);
        o.g(itemView, "itemView");
        this.f298841h = fVar;
        this.f298838e = (ImageView) itemView.findViewById(R.id.eca);
        this.f298839f = itemView.findViewById(R.id.ecb);
        this.f298840g = itemView.findViewById(R.id.ecc);
    }

    @Override // ln2.c
    public void h(int i16, dw3 info) {
        o.g(info, "info");
        super.h(i16, info);
        fj0.d dVar = p.f330820a;
        gj0.c cVarA = p.f330820a.a(new pu4.a(info));
        ImageView imageView = this.f298838e;
        o.d(imageView);
        cVarA.c(imageView);
        f fVar = this.f298841h;
        if (i16 == fVar.f298843e && fVar.f298845g) {
            View view = this.f298839f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/sticker/StickerEffectAdapter$StickerViewHolder", "update", "(ILcom/tencent/mm/protocal/protobuf/LensInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/video/sticker/StickerEffectAdapter$StickerViewHolder", "update", "(ILcom/tencent/mm/protocal/protobuf/LensInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f298840g;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/sticker/StickerEffectAdapter$StickerViewHolder", "update", "(ILcom/tencent/mm/protocal/protobuf/LensInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/video/sticker/StickerEffectAdapter$StickerViewHolder", "update", "(ILcom/tencent/mm/protocal/protobuf/LensInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.f298839f;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/video/sticker/StickerEffectAdapter$StickerViewHolder", "update", "(ILcom/tencent/mm/protocal/protobuf/LensInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/video/sticker/StickerEffectAdapter$StickerViewHolder", "update", "(ILcom/tencent/mm/protocal/protobuf/LensInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f298840g;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/video/sticker/StickerEffectAdapter$StickerViewHolder", "update", "(ILcom/tencent/mm/protocal/protobuf/LensInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/video/sticker/StickerEffectAdapter$StickerViewHolder", "update", "(ILcom/tencent/mm/protocal/protobuf/LensInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
