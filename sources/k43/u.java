package k43;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.n3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class u extends l implements i {

    /* renamed from: d, reason: collision with root package name */
    public View f286271d;

    /* renamed from: e, reason: collision with root package name */
    public final n3 f286272e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f286273f;

    /* renamed from: g, reason: collision with root package name */
    public long f286274g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f286272e = new n3(activity);
    }

    @Override // k43.i
    public void G1(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        t tVar = new t(this);
        View view = this.f286271d;
        if (view == null) {
            return;
        }
        view.animate().setDuration(200L).setInterpolator(new AccelerateDecelerateInterpolator()).alpha(0.0f).setListener(new r(this)).start();
        contentView.animate().setDuration(200L).setInterpolator(new DecelerateInterpolator(1.2f)).alpha(0.0f).setListener(new s(tVar)).start();
    }

    @Override // k43.l
    public int I3() {
        return R.layout.e9z;
    }

    @Override // k43.i
    public void Q1(float f16) {
        View view = this.f286271d;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(f16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/media/PageAnimationComponent", "setBgAlpha", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/media/PageAnimationComponent", "setBgAlpha", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f286274g = System.currentTimeMillis();
    }

    @Override // k43.l, com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        this.f286271d = contentView.findViewById(R.id.ght);
    }

    @Override // k43.i
    public void r3(View contentView, int i16, int i17) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        Intent intent = getActivity().getIntent();
        if (intent == null || this.f286271d == null || this.f286273f) {
            return;
        }
        this.f286273f = true;
        int intExtra = intent.getIntExtra("img_gallery_top", 0);
        int intExtra2 = intent.getIntExtra("img_gallery_left", 0);
        int intExtra3 = intent.getIntExtra("img_gallery_width", 0);
        int intExtra4 = intent.getIntExtra("img_gallery_height", 0);
        if (intExtra == 0 && intExtra2 == 0 && intExtra3 == 0 && intExtra4 == 0) {
            m2.e("MediaGallery.PageAnimationComponent", "get image location info failed", null);
            return;
        }
        n3 n3Var = this.f286272e;
        n3Var.e(intExtra2, intExtra, intExtra3, intExtra4);
        n3Var.f197277f = i16;
        n3Var.f197278g = i17;
        n3Var.c(contentView, this.f286271d, new q(this));
    }
}
