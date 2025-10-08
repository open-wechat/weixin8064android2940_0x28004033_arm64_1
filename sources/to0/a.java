package to0;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class a extends ro0.c {

    /* renamed from: d */
    public final TextView f366116d;

    /* renamed from: e */
    public final ImageView f366117e;

    /* renamed from: f */
    public final View f366118f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.q8t);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f366116d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.h5w);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f366117e = (ImageView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.qa0);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f366118f = viewFindViewById3;
    }

    @Override // ro0.c
    public void h(Object obj, int i16) {
        xo0.a data = (xo0.a) obj;
        kotlin.jvm.internal.o.g(data, "data");
        xo0.b bVar = data.f425688a;
        boolean z16 = bVar.f425692b;
        ImageView imageView = this.f366117e;
        TextView textView = this.f366116d;
        int i17 = data.f425689b;
        if (z16) {
            imageView.setImageDrawable(js4.m.a(imageView.getContext()).getDrawable(i17, null));
            textView.setText(js4.m.a(imageView.getContext()).getText(R.string.mtv));
        } else {
            imageView.setImageDrawable(js4.m.a(imageView.getContext()).getDrawable(i17, null));
            textView.setText(bVar.f425691a.f29926e);
        }
        if (data.f425690c) {
            textView.setTextColor(js4.m.a(textView.getContext()).getColor(R.color.ag9, null));
            View view = this.f366118f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/canvas/CanvasAspectRatioAdapter$AspectRatioHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/models/CanvasAspectRatioInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/canvas/CanvasAspectRatioAdapter$AspectRatioHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/models/CanvasAspectRatioInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        textView.setTextColor(js4.m.a(textView.getContext()).getColor(R.color.ac_, null));
        View view2 = this.f366118f;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/canvas/CanvasAspectRatioAdapter$AspectRatioHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/models/CanvasAspectRatioInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/canvas/CanvasAspectRatioAdapter$AspectRatioHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/models/CanvasAspectRatioInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
