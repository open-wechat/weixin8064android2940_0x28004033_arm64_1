package uq0;

import android.content.Context;
import android.widget.LinearLayout;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJSlidingTabLayout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class n extends LinearLayout {

    /* renamed from: d */
    public final List f374771d;

    public n(MJSlidingTabLayout mJSlidingTabLayout, Context context) {
        super(context);
        this.f374771d = new ArrayList();
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
        ((ArrayList) this.f374771d).clear();
    }
}
