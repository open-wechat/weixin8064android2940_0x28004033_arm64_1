package dv1;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.ui.capture.StickerSelectFrame;
import kotlin.jvm.internal.o;
import pu4.p;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class d extends a {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f216472d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f216473e;

    /* renamed from: f, reason: collision with root package name */
    public final StickerSelectFrame f216474f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, View itemView) {
        super(fVar, itemView);
        o.g(itemView, "itemView");
        this.f216472d = (ImageView) itemView.findViewById(R.id.da9);
        this.f216473e = (TextView) itemView.findViewById(R.id.da_);
        this.f216474f = (StickerSelectFrame) itemView.findViewById(R.id.dae);
        itemView.setOnClickListener(new c(this, fVar));
    }

    @Override // dv1.a
    public void h(int i16, dw3 info) {
        o.g(info, "info");
        fj0.d dVar = p.f330820a;
        gj0.c cVarA = p.f330820a.a(new pu4.a(info));
        ImageView imageView = this.f216472d;
        o.d(imageView);
        cVarA.c(imageView);
        this.f216473e.setText(info.f397706f);
        this.f216474f.a(info.f397704d);
    }
}
