package j72;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f278271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o1 f278272e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f278273f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(Bitmap bitmap, o1 o1Var, ImageView imageView) {
        super(0);
        this.f278271d = bitmap;
        this.f278272e = o1Var;
        this.f278273f = imageView;
    }

    @Override // di5.a
    public Object invoke() {
        o1 o1Var = this.f278272e;
        Bitmap bitmap = this.f278271d;
        if (bitmap != null) {
            View viewFindViewById = o1Var.f278288a.findViewById(R.id.df6);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$updateMetaInfo$1$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$updateMetaInfo$1$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            this.f278273f.setImageBitmap(bitmap);
        } else {
            View viewFindViewById2 = o1Var.f278288a.findViewById(R.id.df6);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$updateMetaInfo$1$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$updateMetaInfo$1$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            m2.e(o1Var.f278290c, "load foreground failed", null);
        }
        return oh5.f0.f319900a;
    }
}
