package oi3;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.plugin.filter.PhotoFilterPlugin;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import ki3.r2;
import kotlin.jvm.internal.o;
import ui3.y;
import ui3.z;
import yd0.h;

/* loaded from: classes6.dex */
public final class a implements View.OnClickListener, r2 {

    /* renamed from: d, reason: collision with root package name */
    public final z f319975d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f319976e;

    /* renamed from: f, reason: collision with root package name */
    public final PhotoFilterPlugin f319977f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f319978g;

    public a(ViewGroup viewGroup, z status) {
        o.g(viewGroup, "viewGroup");
        o.g(status, "status");
        this.f319975d = status;
        View viewFindViewById = viewGroup.findViewById(R.id.e4i);
        o.f(viewFindViewById, "findViewById(...)");
        PhotoFilterPlugin photoFilterPlugin = (PhotoFilterPlugin) viewFindViewById;
        this.f319977f = photoFilterPlugin;
        photoFilterPlugin.setStatus(status);
        View viewFindViewById2 = viewGroup.findViewById(R.id.d7i);
        o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.f319978g = imageView;
        imageView.setVisibility(0);
        imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_outlined_filters, -1));
        imageView.setOnClickListener(this);
    }

    @Override // ki3.r2
    public String name() {
        return "plugin_filter";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/filter/EditPhotoFilterPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = !this.f319976e;
        this.f319976e = z16;
        ImageView imageView = this.f319978g;
        if (z16) {
            imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_outlined_filters, imageView.getResources().getColor(R.color.f35367a7)));
        } else {
            z.p(this.f319975d, y.P1, null, 2, null);
            imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_outlined_filters, -1));
        }
        boolean z17 = this.f319976e;
        PhotoFilterPlugin photoFilterPlugin = this.f319977f;
        if (z17) {
            photoFilterPlugin.setVisibility(0);
        } else {
            photoFilterPlugin.setVisibility(4);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/filter/EditPhotoFilterPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void release() {
        h hVar = yd0.c.f434833c;
        if (hVar != null) {
            q3 q3Var = hVar.f434841a;
            q3Var.removeCallbacksAndMessages(null);
            Handler handler = hVar.f434843c;
            if (handler == null) {
                o.o("callbackHandler");
                throw null;
            }
            handler.removeCallbacksAndMessages(null);
            q3Var.post(new yd0.g(hVar));
        }
        yd0.c.f434834d = false;
    }

    @Override // ki3.r2
    public void reset() {
        this.f319976e = false;
        this.f319977f.setVisibility(4);
        z.p(this.f319975d, y.P1, null, 2, null);
        ImageView imageView = this.f319978g;
        imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_outlined_filters, -1));
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f319978g.setVisibility(i16);
    }
}
