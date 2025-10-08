package q52;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker;
import com.tencent.mm.sdk.platformtools.m2;
import d80.f2;
import f12.o2;

/* loaded from: classes2.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f333197d;

    /* renamed from: e */
    public final /* synthetic */ String f333198e;

    /* renamed from: f */
    public final /* synthetic */ long f333199f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, String str, long j16) {
        super(0);
        this.f333197d = hVar;
        this.f333198e = str;
        this.f333199f = j16;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        boolean z16;
        h hVar = this.f333197d;
        String str = this.f333198e;
        long j16 = this.f333199f;
        hVar.getClass();
        String strT = ah0.v.t(j16);
        String strD = j9.f96800a.d("audio_".concat(strT));
        if (!hVar.c(strD)) {
            if (((o2) ((jb0.v) bv4.n0.c(jb0.v.class))).sa(str, strD)) {
                ((f2) ((e80.y0) bv4.n0.c(e80.y0.class))).getClass();
                e80.x0 x0VarA = MultiMediaVideoChecker.f147146a.a(strD);
                if (x0VarA == null || x0VarA.f219713d == 0) {
                    m2.j("FinderAudioExtractor", "[extractAudioTrack] info is null, feedId=".concat(strT), null);
                } else {
                    m2.j("FinderAudioExtractor", "[extractAudioTrack] extract success, length=" + ((up4.a.f(strD) / 1024.0f) / 1024.0f) + "M feedId=" + strT, null);
                    hVar.f333214g = strD;
                }
            } else {
                m2.j("FinderAudioExtractor", "[extractAudioTrack] extract fail, feedId=".concat(strT), null);
            }
            z16 = false;
            hVar.f333211d = true;
            ah0.v.V(new e(hVar, z16));
            return oh5.f0.f319900a;
        }
        m2.j("FinderAudioExtractor", "[extractAudioTrack] exist, length=" + ((up4.a.f(strD) / 1024.0f) / 1024.0f) + "M feedId=" + strT, null);
        hVar.f333214g = strD;
        z16 = true;
        hVar.f333211d = true;
        ah0.v.V(new e(hVar, z16));
        return oh5.f0.f319900a;
    }
}
