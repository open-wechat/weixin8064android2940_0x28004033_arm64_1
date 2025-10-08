package bb3;

import com.tencent.mm.plugin.mv.ui.MusicMvMakerPreviewUI;
import com.tencent.mm.plugin.mv.ui.uic.t6;

/* loaded from: classes7.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMakerPreviewUI f14009d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f14010e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MusicMvMakerPreviewUI musicMvMakerPreviewUI, int i16) {
        super(0);
        this.f14009d = musicMvMakerPreviewUI;
        this.f14010e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        MusicMvMakerPreviewUI activity = this.f14009d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((t6) d05.z.f207384a.a(activity).a(t6.class)).C3(this.f14010e);
        return oh5.f0.f319900a;
    }
}
