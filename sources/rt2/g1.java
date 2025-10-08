package rt2;

import android.app.Activity;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.autogen.events.LivePhotoUseStateEvent;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.plugin.gallery.ui.uic.ImagePreviewEventUIC;
import com.tencent.mm.sdk.platformtools.m2;
import dl.aj;
import qt2.b5;

/* loaded from: classes10.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LivePhotoUseStateEvent f349440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewEventUIC f349441e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(LivePhotoUseStateEvent livePhotoUseStateEvent, ImagePreviewEventUIC imagePreviewEventUIC) {
        super(0);
        this.f349440d = livePhotoUseStateEvent;
        this.f349441e = imagePreviewEventUIC;
    }

    @Override // di5.a
    public Object invoke() {
        c2 adapter;
        StringBuilder sb6 = new StringBuilder("mediaId: ");
        LivePhotoUseStateEvent livePhotoUseStateEvent = this.f349440d;
        sb6.append(livePhotoUseStateEvent.f51823g.f212320a);
        sb6.append(" isUseLivePhoto:");
        aj ajVar = livePhotoUseStateEvent.f51823g;
        sb6.append(ajVar.f212321b);
        sb6.append(" scene: ");
        sb6.append(ajVar.f212322c);
        m2.j("MicroMsg.ImagePreviewEventUIC", sb6.toString(), null);
        ImagePreviewEventUIC imagePreviewEventUIC = this.f349441e;
        imagePreviewEventUIC.getClass();
        if (ajVar.f212322c == 1) {
            Activity context = imagePreviewEventUIC.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.gallery.ui.ImagePreviewUI");
            RecyclerView recyclerView = ((ImagePreviewUI) context).f130177g;
            b5 b5Var = (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) ? null : (b5) adapter;
            if (b5Var != null && !TextUtils.isEmpty(ajVar.f212323d)) {
                int iIndexOf = b5Var.f339744h.indexOf(ajVar.f212323d);
                m2.j("MicroMsg.ImagePreviewEventUIC", "notifyMediaDataChange index: " + iIndexOf, null);
                if (iIndexOf >= 0) {
                    b5Var.notifyItemChanged(iIndexOf);
                    Activity context2 = imagePreviewEventUIC.getContext();
                    kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.plugin.gallery.ui.ImagePreviewUI");
                    ((ImagePreviewUI) context2).Y6();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
