package ls0;

import com.tencent.maas.camstudio.MJCamMusicVolumeDesc;

/* loaded from: classes15.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f300149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJCamMusicVolumeDesc f300150e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(f2 f2Var, MJCamMusicVolumeDesc mJCamMusicVolumeDesc) {
        super(1);
        this.f300149d = f2Var;
        this.f300150e = mJCamMusicVolumeDesc;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l it = (di5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f300149d.f299566d.Q(this.f300150e, new i1(it));
        return oh5.f0.f319900a;
    }
}
