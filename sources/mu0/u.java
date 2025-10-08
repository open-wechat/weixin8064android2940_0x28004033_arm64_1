package mu0;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public String f306955a;

    /* renamed from: b, reason: collision with root package name */
    public int f306956b;

    /* renamed from: c, reason: collision with root package name */
    public int f306957c;

    /* renamed from: d, reason: collision with root package name */
    public int f306958d;

    /* renamed from: e, reason: collision with root package name */
    public int f306959e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f306960f;

    /* renamed from: g, reason: collision with root package name */
    public v[] f306961g;

    /* renamed from: h, reason: collision with root package name */
    public int f306962h = -1;

    public VideoTransPara a(int i16) {
        VideoTransPara videoTransParaB = b(i16);
        if (videoTransParaB == null) {
            return null;
        }
        int i17 = videoTransParaB.f66755f;
        if (i17 <= 0) {
            videoTransParaB.f66759m = 1;
        } else {
            double d16 = videoTransParaB.f66759m / i17;
            if (d16 < 1.0d) {
                d16 = 1.0d;
            }
            videoTransParaB.f66759m = (int) Math.ceil(d16);
        }
        return videoTransParaB;
    }

    public VideoTransPara b(int i16) {
        v[] vVarArr = this.f306961g;
        VideoTransPara videoTransPara = null;
        if (vVarArr != null) {
            for (v vVar : vVarArr) {
                if (vVar != null && i16 >= vVar.f306963d && i16 <= vVar.f306964e) {
                    videoTransPara = new VideoTransPara();
                    videoTransPara.f66753d = vVar.f306965f;
                    videoTransPara.f66754e = vVar.f306966g;
                    videoTransPara.f66755f = vVar.f306967h;
                    videoTransPara.f66756g = vVar.f306968i;
                    videoTransPara.f66759m = this.f306957c;
                    videoTransPara.f66760n = this.f306956b;
                    videoTransPara.f66763q = this.f306958d;
                    videoTransPara.f66764r = this.f306959e;
                    videoTransPara.L = this.f306962h == 1;
                }
            }
        }
        return videoTransPara;
    }

    public boolean c() {
        if (x8.K0(this.f306955a)) {
            return true;
        }
        return b.a(this.f306955a);
    }

    public String toString() {
        return "[ busyTime " + this.f306955a + " audioBitrate " + this.f306956b + " iFrame " + this.f306957c + " profileIndex " + this.f306958d + " presetIndex " + this.f306959e + " isStepBr " + this.f306960f + " ]";
    }
}
