package tv2;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
public class f implements dm.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f367243d;

    public f(g gVar, a aVar) {
        this.f367243d = gVar;
    }

    @Override // dm.m
    public void e(String str, int i16, dm.g gVar) {
        this.f367243d.hashCode();
        x3.h(new e(this, str, i16));
    }

    @Override // dm.m
    public void f(String str, long j16, long j17) {
        this.f367243d.hashCode();
        x3.h(new d(this, str, j16, j17));
    }

    @Override // dm.m
    public void onDataAvailable(String str, long j16, long j17) {
        x3.h(new c(this, str, j16, j17));
    }

    @Override // dm.m
    public void onM3U8Ready(String str, String str2) {
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        x3.h(new b(this, str, j16, j17, videoInfo));
    }
}
