package ki3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.plugin.doodle.PhotoDoodlePlugin;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class v0 implements View.OnClickListener, r2 {

    /* renamed from: d */
    public final ui3.z f290292d;

    /* renamed from: e */
    public boolean f290293e;

    /* renamed from: f */
    public final PhotoDoodlePlugin f290294f;

    /* renamed from: g */
    public final ImageView f290295g;

    public v0(ViewGroup viewGroup, ui3.z status) {
        kotlin.jvm.internal.o.g(viewGroup, "viewGroup");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290292d = status;
        View viewFindViewById = viewGroup.findViewById(R.id.d27);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        PhotoDoodlePlugin photoDoodlePlugin = (PhotoDoodlePlugin) viewFindViewById;
        this.f290294f = photoDoodlePlugin;
        photoDoodlePlugin.setStatus(status);
        View viewFindViewById2 = viewGroup.findViewById(R.id.d7o);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.f290295g = imageView;
        imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_duddle, -1));
        imageView.setOnClickListener(this);
    }

    public final void a() {
        boolean z16 = this.f290293e;
        PhotoDoodlePlugin photoDoodlePlugin = this.f290294f;
        if (z16) {
            photoDoodlePlugin.setVisibility(0);
        } else {
            photoDoodlePlugin.setVisibility(4);
        }
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditPhotoPencilPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = !this.f290293e;
        this.f290293e = z16;
        ui3.z zVar = this.f290292d;
        ImageView imageView = this.f290295g;
        if (z16) {
            yi3.h hVar = yi3.h.f437076a;
            yi3.h.c(hVar, "KEY_CLICK_DOODLE_COUNT_INT", 0, 2, null);
            hVar.b(7);
            imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_duddle, imageView.getResources().getColor(R.color.aaq)));
            ui3.z.p(zVar, ui3.y.B1, null, 2, null);
        } else {
            ui3.z.p(zVar, ui3.y.F1, null, 2, null);
            imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_duddle, -1));
        }
        a();
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditPhotoPencilPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void reset() {
        this.f290293e = false;
        a();
        ui3.z.p(this.f290292d, ui3.y.F1, null, 2, null);
        ImageView imageView = this.f290295g;
        imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_duddle, -1));
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290295g.setVisibility(i16);
    }
}
