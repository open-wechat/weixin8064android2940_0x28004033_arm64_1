package xc4;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.voiceprint.ui.VoiceCreateUI;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;

/* loaded from: classes13.dex */
public class t implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public int f422452d = 71;

    /* renamed from: e, reason: collision with root package name */
    public String f422453e = null;

    /* renamed from: f, reason: collision with root package name */
    public int f422454f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f422455g = 0;

    /* renamed from: h, reason: collision with root package name */
    public s f422456h;

    public t(s sVar) {
        this.f422456h = null;
        n8.e().a(611, this);
        n8.e().a(612, this);
        this.f422456h = sVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Resources.NotFoundException, ClassNotFoundException {
        s sVar;
        if (i16 != 0 && i17 != 0) {
            if (i17 != -34) {
                s sVar2 = this.f422456h;
                if (sVar2 != null) {
                    VoiceCreateUI voiceCreateUI = (VoiceCreateUI) sVar2;
                    voiceCreateUI.f166110i.setErr(R.string.k9u);
                    voiceCreateUI.f166110i.c();
                    voiceCreateUI.R6();
                    return;
                }
                return;
            }
            s sVar3 = this.f422456h;
            if (sVar3 != null) {
                VoiceCreateUI voiceCreateUI2 = (VoiceCreateUI) sVar3;
                if (x8.K0(str)) {
                    str = voiceCreateUI2.getString(R.string.k9n);
                }
                voiceCreateUI2.f166110i.setErr(str);
                voiceCreateUI2.f166110i.c();
                voiceCreateUI2.R6();
                return;
            }
            return;
        }
        if (n1Var.getType() == 611) {
            e eVar = (e) n1Var;
            this.f422454f = eVar.f422401g;
            String str2 = eVar.f422400f;
            this.f422453e = str2;
            boolean z16 = x8.f182599a;
            s sVar4 = this.f422456h;
            if (sVar4 != null) {
                int i18 = this.f422452d;
                if (i18 == 71) {
                    VoiceCreateUI voiceCreateUI3 = (VoiceCreateUI) sVar4;
                    voiceCreateUI3.P6();
                    voiceCreateUI3.f166114p = str2;
                    voiceCreateUI3.K6();
                    voiceCreateUI3.f166110i.d();
                    voiceCreateUI3.f166110i.setTipText(str2);
                    voiceCreateUI3.f166107f.setEnabled(true);
                } else if (i18 == 72) {
                    VoiceCreateUI voiceCreateUI4 = (VoiceCreateUI) sVar4;
                    voiceCreateUI4.f166114p = str2;
                    voiceCreateUI4.K6();
                    voiceCreateUI4.f166110i.d();
                    voiceCreateUI4.f166110i.setTipText(str2);
                    voiceCreateUI4.f166107f.setEnabled(true);
                }
            }
        }
        if (n1Var.getType() == 612) {
            i iVar = (i) n1Var;
            int i19 = iVar.f422419n;
            boolean z17 = (i19 == 72 && iVar.f422420o == 0) || i19 == 71;
            if (z17) {
                this.f422455g = iVar.f422418m;
                s sVar5 = this.f422456h;
                if (sVar5 != null) {
                    ((VoiceCreateUI) sVar5).Q6(true, i19);
                }
            } else {
                s sVar6 = this.f422456h;
                if (sVar6 != null) {
                    ((VoiceCreateUI) sVar6).Q6(false, i19);
                }
            }
            if (z17 && i19 == 71 && (sVar = this.f422456h) != null) {
                String str3 = this.f422453e;
                VoiceCreateUI voiceCreateUI5 = (VoiceCreateUI) sVar;
                voiceCreateUI5.f166114p = str3;
                voiceCreateUI5.K6();
                voiceCreateUI5.f166110i.d();
                voiceCreateUI5.f166110i.setTipText(str3);
                voiceCreateUI5.f166107f.setEnabled(true);
            }
        }
    }
}
