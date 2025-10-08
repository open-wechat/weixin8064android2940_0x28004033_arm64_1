package tb4;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e1 extends ki3.a implements View.OnClickListener {

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f363086f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f363087g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(ViewGroup parent, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363086f = parent;
        ImageView imageView = (ImageView) parent.findViewById(R.id.f40766d81);
        this.f363087g = imageView;
        imageView.setImageDrawable(gk.e(parent.getContext(), R.raw.icons_filled_scissor, -1));
        imageView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/MultiEditCropPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Bundle bundle = new Bundle();
        this.f289929d.l(ui3.y.f373232p0, bundle);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditCropPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f363087g.setVisibility(i16);
    }
}
