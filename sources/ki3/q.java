package ki3;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class q extends a implements View.OnClickListener {

    /* renamed from: f */
    public final ImageView f290196f;

    /* renamed from: g */
    public boolean f290197g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ImageView view, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290196f = view;
        view.setImageDrawable(gk.e(view.getContext(), R.raw.icons_filled_previous2, -1));
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditBackToRecordPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ui3.z.p(this.f289929d, ui3.y.C, null, 2, null);
        yi3.h hVar = yi3.h.f437076a;
        hVar.b(11);
        hVar.d(12);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditBackToRecordPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290196f.setVisibility(i16);
    }

    public void z(int i16) {
        boolean z16 = this.f290197g;
        ImageView imageView = this.f290196f;
        if (z16) {
            imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_back, imageView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8)));
        } else {
            imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_previous2, i16));
        }
    }
}
