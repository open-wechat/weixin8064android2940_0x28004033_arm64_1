package jc4;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.sight.base.ABAPrams;
import com.tencent.mm.plugin.sight.base.AdaptiveAdjustBitrate;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a */
    public AdaptiveAdjustBitrate f279136a;

    /* renamed from: b */
    public ABAPrams f279137b;

    /* renamed from: c */
    public boolean f279138c;

    /* renamed from: d */
    public int f279139d;

    /* renamed from: e */
    public int f279140e;

    /* renamed from: f */
    public int f279141f;

    /* renamed from: g */
    public int f279142g;

    /* renamed from: h */
    public int f279143h;

    /* renamed from: i */
    public float f279144i;

    /* renamed from: j */
    public int f279145j;

    /* renamed from: k */
    public String f279146k = "";

    /* renamed from: l */
    public int f279147l;

    public final void a(VideoTransPara videoTransPara) {
        int i16 = this.f279143h;
        if (i16 == 90 || i16 == 270) {
            if (videoTransPara != null) {
                videoTransPara.f66753d = this.f279140e;
            }
            if (videoTransPara != null) {
                videoTransPara.f66754e = this.f279139d;
            }
        } else {
            if (videoTransPara != null) {
                videoTransPara.f66753d = this.f279139d;
            }
            if (videoTransPara != null) {
                videoTransPara.f66754e = this.f279140e;
            }
        }
        if (videoTransPara != null) {
            videoTransPara.f66756g = this.f279141f;
        }
        if (videoTransPara != null) {
            videoTransPara.M = this.f279144i;
        }
        if (videoTransPara == null) {
            return;
        }
        videoTransPara.N = this.f279145j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:164:0x009b, code lost:
    
        if ((r1 != null && r1.f152615f == 4) != false) goto L170;
     */
    /* JADX WARN: Removed duplicated region for block: B:147:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b() {
        /*
            Method dump skipped, instructions count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jc4.a.b():int");
    }
}
