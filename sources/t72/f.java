package t72;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;
import tw4.h4;

/* loaded from: classes2.dex */
public final class f implements o55.n {
    public f(o55.r rVar) {
    }

    @Override // o55.n
    public final View a(Context context, MenuItem menuItem) {
        TextView textView;
        f0 f0Var = null;
        View viewInflate = View.inflate(context, R.layout.e4b, null);
        View viewFindViewById = viewInflate.findViewById(R.id.h5n);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById;
        weImageView.setImageDrawable(menuItem.getIcon());
        if (((Boolean) a20.f118939a.z().p()).booleanValue()) {
            CharSequence title = ((h4) menuItem).getTitle();
            if (title != null) {
                if (!(title.length() > 0)) {
                    title = null;
                }
                if (title != null && (textView = (TextView) viewInflate.findViewById(R.id.o3b)) != null) {
                    textView.setText(title);
                    textView.setVisibility(0);
                    f0Var = f0.f319900a;
                }
            }
            if (f0Var == null) {
                viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                viewInflate.setPadding(viewInflate.getPaddingLeft(), (int) ((viewInflate.getMeasuredHeight() - weImageView.getMeasuredHeight()) / 2.0f), viewInflate.getPaddingRight(), viewInflate.getPaddingBottom());
                View viewFindViewById2 = viewInflate.findViewById(R.id.o3b);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/danmaku/FinderLiveFeedDanmakuPopupHelper$show$1$1", "create", "(Landroid/content/Context;Landroid/view/MenuItem;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/convert/danmaku/FinderLiveFeedDanmakuPopupHelper$show$1$1", "create", "(Landroid/content/Context;Landroid/view/MenuItem;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        int i16 = ((h4) menuItem).f367665u;
        if (i16 != 0) {
            weImageView.setIconColor(i16);
        }
        return viewInflate;
    }
}
