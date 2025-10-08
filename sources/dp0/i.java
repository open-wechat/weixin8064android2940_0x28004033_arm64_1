package dp0;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import gp0.n;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import oq0.p;

/* loaded from: classes6.dex */
public final class i extends ro0.c {

    /* renamed from: d, reason: collision with root package name */
    public View f215267d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f215268e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f215269f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(View view) {
        super(view);
        o.g(view, "view");
    }

    @Override // ro0.c
    public void h(Object obj, int i16) {
        n data = (n) obj;
        o.g(data, "data");
        View viewFindViewById = this.itemView.findViewById(R.id.aai);
        o.f(viewFindViewById, "findViewById(...)");
        this.f215267d = viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f41871q80);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f215268e = (ImageView) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.f43617qb4);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f215269f = (TextView) viewFindViewById3;
        if (data.f255129d) {
            View view = this.f215267d;
            if (view == null) {
                o.o("background");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/SortSegmentsAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/SegmentData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/SortSegmentsAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/SegmentData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = this.f215267d;
            if (view2 == null) {
                o.o("background");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/SortSegmentsAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/SegmentData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/SortSegmentsAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/SegmentData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        p pVar = data.f255127b;
        if (pVar != null) {
            ImageView imageView = this.f215268e;
            if (imageView == null) {
                o.o("ivThumbnail");
                throw null;
            }
            imageView.setRotation(pVar.f321410b);
            ImageView imageView2 = this.f215268e;
            if (imageView2 == null) {
                o.o("ivThumbnail");
                throw null;
            }
            imageView2.setImageBitmap(pVar.f321409a);
        }
        TextView textView = this.f215269f;
        if (textView != null) {
            textView.setText(String.valueOf(data.f255128c));
        } else {
            o.o("tvOrder");
            throw null;
        }
    }
}
