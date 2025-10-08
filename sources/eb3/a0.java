package eb3;

import com.tencent.mm.plugin.mv.ui.widget.MvTracksEditView;
import oh5.f0;

/* loaded from: classes9.dex */
public final /* synthetic */ class a0 extends kotlin.jvm.internal.m implements di5.l {
    public a0(Object obj) {
        super(1, obj, n.class, "onVideoProgressUpdate", "onVideoProgressUpdate(J)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        MvTracksEditView mvTracksEditView = ((n) this.receiver).f220115d;
        if (mvTracksEditView != null) {
            mvTracksEditView.setVideoProgress(jLongValue);
            return f0.f319900a;
        }
        kotlin.jvm.internal.o.o("tracksEditView");
        throw null;
    }
}
