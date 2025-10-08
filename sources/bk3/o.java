package bk3;

import com.tencent.mm.plugin.recordvideo.ui.editor.MusicLrcView;
import oh5.f0;

/* loaded from: classes12.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicLrcView f16850d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicLrcView f16851e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(MusicLrcView musicLrcView, MusicLrcView musicLrcView2) {
        super(1);
        this.f16850d = musicLrcView;
        this.f16851e = musicLrcView2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MusicLrcView view = (MusicLrcView) obj;
        kotlin.jvm.internal.o.g(view, "view");
        MusicLrcView musicLrcView = this.f16850d;
        int iA = musicLrcView.a();
        int i16 = iA - ((musicLrcView.f146816h * 3) / 4);
        int i17 = musicLrcView.rndDuration;
        int i18 = (i16 * i17) / iA;
        if (i18 > 0) {
            i17 = i18;
        }
        float f16 = i16 / i17;
        MusicLrcView musicLrcView2 = this.f16851e;
        view.setRndDuration((int) ((musicLrcView2.a() - ((musicLrcView2.f146816h * 3) / 4)) / f16));
        return f0.f319900a;
    }
}
