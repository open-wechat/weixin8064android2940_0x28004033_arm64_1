package xm2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class t8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(FinderVideoLayout finderVideoLayout) {
        super(0);
        this.f425202d = finderVideoLayout;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f425202d.findViewById(R.id.f43697oz4);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderVideoLayout$videoTypeIv$2", "invoke", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/video/FinderVideoLayout$videoTypeIv$2", "invoke", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return viewFindViewById;
    }
}
