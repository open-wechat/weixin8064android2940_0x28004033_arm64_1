package ki3;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class u0 implements View.OnClickListener, r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f290283d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f290284e;

    public u0(ImageView view, ui3.z status) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290283d = view;
        this.f290284e = status;
        view.setVisibility(0);
        view.setImageDrawable(gk.e(view.getContext(), R.raw.icons_filled_clip, -1));
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditPhotoCropPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ui3.z.p(this.f290284e, ui3.y.A1, null, 2, null);
        yi3.h hVar = yi3.h.f437076a;
        hVar.b(10);
        yi3.h.c(hVar, "KEY_CLICK_CROP_COUNT_INT", 0, 2, null);
        ImageView imageView = this.f290283d;
        imageView.announceForAccessibility(is4.a.r(imageView.getContext(), R.string.f45933gv));
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditPhotoCropPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290283d.setVisibility(i16);
    }
}
