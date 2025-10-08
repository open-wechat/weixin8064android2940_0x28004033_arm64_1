package kb3;

import com.tencent.mm.plugin.mv.ui.widget.MvTracksEditView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvTracksEditView f288254d;

    public w(MvTracksEditView mvTracksEditView) {
        this.f288254d = mvTracksEditView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MvTracksEditView mvTracksEditView = this.f288254d;
        mvTracksEditView.f143190d.C0();
        m2.j("MicroMsg.MvTracksEditView", "stopDragging: " + mvTracksEditView.getDraggingIndex(), null);
        o oVar = mvTracksEditView.f143193g;
        oVar.notifyItemRangeChanged(0, oVar.getItemCount());
    }
}
