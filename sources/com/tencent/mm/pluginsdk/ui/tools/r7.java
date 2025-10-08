package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes4.dex */
public class r7 implements com.tencent.mm.plugin.sight.decode.model.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoSightView f181409a;

    public r7(VideoSightView videoSightView) {
        this.f181409a = videoSightView;
    }

    @Override // com.tencent.mm.plugin.sight.decode.model.k
    public void a(com.tencent.mm.plugin.sight.decode.model.s sVar, int i16) {
        r3 r3Var;
        VideoSightView videoSightView = this.f181409a;
        if (-1 == i16) {
            r3 r3Var2 = videoSightView.L;
            if (r3Var2 != null) {
                r3Var2.onError(0, 0);
                return;
            }
            return;
        }
        if (i16 != 0 || (r3Var = videoSightView.L) == null) {
            return;
        }
        r3Var.onCompletion();
    }
}
