package tb4;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;

/* loaded from: classes3.dex */
public final class c4 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final View f363059f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f363060g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(View layout, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363059f = layout;
        View viewFindViewById = layout.findViewById(R.id.f40766d81);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.f363060g = imageView;
        imageView.setImageDrawable(gk.e(layout.getContext(), R.raw.icons_filled_crop, is4.a.d(layout.getContext(), R.color.a9z)));
        imageView.setOnClickListener(new b4(status));
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f363060g.setVisibility(i16);
    }
}
