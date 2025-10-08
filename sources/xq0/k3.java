package xq0;

import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;

/* loaded from: classes6.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f426466d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(s3 s3Var) {
        super(0);
        this.f426466d = s3Var;
    }

    @Override // di5.a
    public Object invoke() {
        gb4.b bVar = gb4.b.f237161a;
        s3 s3Var = this.f426466d;
        int iJ = bVar.j(s3Var.f426701e, s3Var.f426700d);
        s3 s3Var2 = this.f426466d;
        AudioCacheInfo audioCacheInfo = s3Var2.f426700d;
        if (audioCacheInfo != null) {
            Bundle bundleA = s3Var2.a();
            po0.b bVar2 = s3Var2.f426698b.f329122b;
            bVar.d(audioCacheInfo, "bgm_panel_song", "bgm_play_end", bundleA, iJ, bVar2 != null ? bVar2.o() : 0L);
        }
        s3 s3Var3 = this.f426466d;
        di5.l lVar = s3Var3.f426702f;
        if (lVar != null) {
            lVar.invoke(s3Var3.f426700d);
        }
        return oh5.f0.f319900a;
    }
}
