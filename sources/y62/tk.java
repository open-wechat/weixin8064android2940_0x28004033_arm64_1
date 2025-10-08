package y62;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class tk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f431821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wk f431822e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f431823f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk(Bitmap bitmap, wk wkVar, ImageView imageView) {
        super(0);
        this.f431821d = bitmap;
        this.f431822e = wkVar;
        this.f431823f = imageView;
    }

    @Override // di5.a
    public Object invoke() {
        wk wkVar = this.f431822e;
        Bitmap bitmap = this.f431821d;
        if (bitmap != null) {
            View view = wkVar.f432077n;
            View viewFindViewById = view != null ? view.findViewById(R.id.r29) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList);
                View view2 = viewFindViewById;
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveMileStoneLotteryResultController$showLotteryResult$3$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/controller/LiveMileStoneLotteryResultController$showLotteryResult$3$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            this.f431823f.setImageBitmap(bitmap);
        } else {
            View view3 = wkVar.f432077n;
            View viewFindViewById2 = view3 != null ? view3.findViewById(R.id.r29) : null;
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList2);
                View view4 = viewFindViewById2;
                ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveMileStoneLotteryResultController$showLotteryResult$3$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/controller/LiveMileStoneLotteryResultController$showLotteryResult$3$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            com.tencent.mm.sdk.platformtools.m2.e(wkVar.f432076m, "load foreground failed", null);
        }
        return oh5.f0.f319900a;
    }
}
