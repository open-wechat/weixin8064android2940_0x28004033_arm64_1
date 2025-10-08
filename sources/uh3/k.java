package uh3;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;

/* loaded from: classes3.dex */
public final class k extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373017a;

    public k(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI) {
        this.f373017a = finderRedPacketCoverEditUI;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f373017a.getContext().getResources().getDimension(R.dimen.ak3));
    }
}
