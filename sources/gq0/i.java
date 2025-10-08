package gq0;

import android.content.DialogInterface;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.CaptionView;
import zp0.n0;

/* loaded from: classes6.dex */
public final class i implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptionView f255317d;

    public i(CaptionView captionView) {
        this.f255317d = captionView;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        cq0.a aVar = this.f255317d.f65249r;
        if (aVar != null) {
            ((n0) aVar).b(true);
        }
    }
}
