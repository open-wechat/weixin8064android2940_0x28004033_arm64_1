package ki3;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class p1 extends a implements View.OnClickListener {

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f290192f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(ImageView view, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290192f = view;
        view.setImageDrawable(gk.e(view.getContext(), R.raw.icons_filled_close2, -1));
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditWebViewScreenshotBackPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ui3.z.p(this.f289929d, ui3.y.C, null, 2, null);
        yi3.h hVar = yi3.h.f437076a;
        hVar.b(11);
        hVar.d(12);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditWebViewScreenshotBackPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290192f.setVisibility(i16);
    }
}
