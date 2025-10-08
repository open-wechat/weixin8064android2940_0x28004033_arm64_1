package ki3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g1 implements r2, View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f290054d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f290055e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f290056f;

    /* renamed from: g, reason: collision with root package name */
    public final ViewGroup f290057g;

    /* renamed from: h, reason: collision with root package name */
    public final f1 f290058h;

    public g1(ViewGroup view, ui3.z status) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290054d = view;
        this.f290055e = status;
        this.f290056f = (ViewGroup) view.findViewById(R.id.ghn);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.cmw);
        this.f290057g = viewGroup;
        Button button = (Button) view.findViewById(R.id.cmt);
        Button button2 = (Button) view.findViewById(R.id.cmv);
        ImageView imageView = (ImageView) view.findViewById(R.id.f40617cn1);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.cmz);
        this.f290058h = f1.f290036e;
        viewGroup.setVisibility(4);
        view.findViewById(R.id.d6p);
        imageView.setImageDrawable(gk.e(view.getContext(), R.raw.undo_normal, -1));
        imageView2.setImageDrawable(gk.e(view.getContext(), R.raw.icons_filled_refresh, -1));
        button.setOnClickListener(this);
        button2.setOnClickListener(this);
        imageView.setOnClickListener(this);
        imageView2.setOnClickListener(this);
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        if (this.f290058h != f1.f290035d) {
            return false;
        }
        ui3.z.p(this.f290055e, ui3.y.K1, null, 2, null);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditVideoControlContainerPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        ViewGroup viewGroup = this.f290057g;
        ViewGroup viewGroup2 = this.f290056f;
        ui3.z zVar = this.f290055e;
        if (numValueOf != null && numValueOf.intValue() == R.id.cmt) {
            viewGroup2.setVisibility(0);
            viewGroup.setVisibility(4);
            ui3.z.p(zVar, ui3.y.K1, null, 2, null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.cmv) {
            viewGroup2.setVisibility(0);
            viewGroup.setVisibility(4);
            ui3.z.p(zVar, ui3.y.L1, null, 2, null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.f40617cn1) {
            ui3.z.p(zVar, ui3.y.N1, null, 2, null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.cmz) {
            ui3.z.p(zVar, ui3.y.M1, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditVideoControlContainerPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290054d.setVisibility(i16);
    }
}
