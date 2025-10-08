package se2;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.a34;

/* loaded from: classes3.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f355029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f355030e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a34 f355031f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(Bitmap bitmap, l1 l1Var, a34 a34Var) {
        super(0);
        this.f355029d = bitmap;
        this.f355030e = l1Var;
        this.f355031f = a34Var;
    }

    @Override // di5.a
    public Object invoke() {
        l1 l1Var = this.f355030e;
        Bitmap bitmap = this.f355029d;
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
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget$setProductInfoIfNeeded$1$2$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget$setProductInfoIfNeeded$1$2$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            m2.j(l1Var.f355051e, this.f355031f.getString(1) + " resource is null", null);
        }
        return oh5.f0.f319900a;
    }
}
