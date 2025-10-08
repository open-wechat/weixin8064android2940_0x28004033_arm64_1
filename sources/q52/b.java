package q52;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class b extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ h f333189d;

    /* renamed from: e */
    public final /* synthetic */ ii3.q0 f333190e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar, ii3.q0 q0Var) {
        super(2);
        this.f333189d = hVar;
        this.f333190e = q0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f333189d.f333211d = true;
        m2.j("FinderAudioExtractor", "[downloadImgBgm] success:" + zBooleanValue + " isFileLegal:" + this.f333189d.c(((AudioCacheInfo) this.f333190e).f146500i) + " filePath:" + ((String) obj2) + '}', null);
        h hVar = this.f333189d;
        hVar.getClass();
        ah0.v.V(new e(hVar, zBooleanValue));
        return oh5.f0.f319900a;
    }
}
