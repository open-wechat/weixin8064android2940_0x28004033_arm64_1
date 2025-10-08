package xc4;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.voiceprint.ui.VoiceUnLockUI;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;

/* loaded from: classes13.dex */
public class f0 implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public e0 f422403d;

    /* renamed from: e, reason: collision with root package name */
    public int f422404e = -1;

    /* renamed from: f, reason: collision with root package name */
    public String f422405f = null;

    public f0(e0 e0Var) {
        this.f422403d = null;
        n8.e().a(611, this);
        n8.e().a(613, this);
        this.f422403d = e0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Resources.NotFoundException {
        if (i16 != 0 && i17 != 0) {
            if (i17 == -34) {
                e0 e0Var = this.f422403d;
                if (e0Var != null) {
                    VoiceUnLockUI voiceUnLockUI = (VoiceUnLockUI) e0Var;
                    voiceUnLockUI.f166110i.setErr(R.string.k9n);
                    voiceUnLockUI.f166110i.c();
                    return;
                }
                return;
            }
            e0 e0Var2 = this.f422403d;
            if (e0Var2 != null) {
                VoiceUnLockUI voiceUnLockUI2 = (VoiceUnLockUI) e0Var2;
                voiceUnLockUI2.f166110i.setErr(R.string.k9u);
                voiceUnLockUI2.f166110i.c();
                return;
            }
            return;
        }
        if (n1Var.getType() == 611) {
            e eVar = (e) n1Var;
            this.f422404e = eVar.f422401g;
            String str2 = eVar.f422400f;
            this.f422405f = str2;
            boolean z16 = x8.f182599a;
            e0 e0Var3 = this.f422403d;
            if (e0Var3 != null) {
                VoiceUnLockUI voiceUnLockUI3 = (VoiceUnLockUI) e0Var3;
                voiceUnLockUI3.f166114p = str2;
                voiceUnLockUI3.f166110i.d();
                voiceUnLockUI3.f166110i.setTipText(str2);
                voiceUnLockUI3.K6();
                voiceUnLockUI3.f166107f.setEnabled(true);
            }
        }
        if (n1Var.getType() == 613) {
            if (((q) n1Var).f422451n == 0) {
                e0 e0Var4 = this.f422403d;
                if (e0Var4 != null) {
                    ((VoiceUnLockUI) e0Var4).Q6(true);
                    return;
                }
                return;
            }
            e0 e0Var5 = this.f422403d;
            if (e0Var5 != null) {
                ((VoiceUnLockUI) e0Var5).Q6(false);
            }
        }
    }
}
