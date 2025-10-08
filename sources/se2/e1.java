package se2;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.aw2;
import wq4.xr1;

/* loaded from: classes3.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f355013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f355014e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xr1 f355015f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(Bitmap bitmap, l1 l1Var, xr1 xr1Var) {
        super(0);
        this.f355013d = bitmap;
        this.f355014e = l1Var;
        this.f355015f = xr1Var;
    }

    @Override // di5.a
    public Object invoke() {
        l1 l1Var = this.f355014e;
        Bitmap bitmap = this.f355013d;
        if (bitmap != null) {
            ImageView imageView = l1Var.f355066t;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
            View viewFindViewById = l1Var.f355048b.findViewById(R.id.l76);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget$setGameInfoIfNeeded$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget$setGameInfoIfNeeded$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            String str = l1Var.f355051e;
            StringBuilder sb6 = new StringBuilder();
            aw2 aw2Var = (aw2) this.f355015f.getCustom(3);
            sb6.append(aw2Var != null ? aw2Var.getString(0) : null);
            sb6.append(" resource is null");
            m2.j(str, sb6.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
