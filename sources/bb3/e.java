package bb3;

import com.tencent.mm.plugin.mv.ui.MusicMvMakerPreviewUI;

/* loaded from: classes7.dex */
public final class e implements d74.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicMvMakerPreviewUI f14017a;

    public e(MusicMvMakerPreviewUI musicMvMakerPreviewUI) {
        this.f14017a = musicMvMakerPreviewUI;
    }

    @Override // d74.u
    public void a(int i16, r64.a targetMedia) {
        kotlin.jvm.internal.o.g(targetMedia, "targetMedia");
        ah0.v.V(new d(this.f14017a, i16));
    }
}
