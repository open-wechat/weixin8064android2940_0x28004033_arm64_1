package xc4;

import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.y9;
import com.tencent.mm.plugin.voiceprint.ui.VoiceLoginUI;
import com.tencent.mm.plugin.voiceprint.ui.VoicePrintCreateFinishUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;

/* loaded from: classes13.dex */
public class w implements u0 {

    /* renamed from: d */
    public String f422457d = null;

    /* renamed from: e */
    public v f422458e = null;

    /* renamed from: f */
    public int f422459f = -1;

    /* renamed from: g */
    public String f422460g = null;

    /* renamed from: h */
    public String f422461h = null;

    public w() {
        n8.e().a(y9.CTRL_INDEX, this);
        n8.e().a(616, this);
        n8.e().a(617, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Resources.NotFoundException {
        if (i16 != 0 && i17 != 0) {
            if (i17 == -34 && n1Var.getType() == 617) {
                v vVar = this.f422458e;
                if (vVar != null) {
                    VoiceLoginUI voiceLoginUI = (VoiceLoginUI) vVar;
                    Intent intent = new Intent(voiceLoginUI, (Class<?>) VoicePrintCreateFinishUI.class);
                    intent.putExtra("kscene_type", 76);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(voiceLoginUI, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceLoginUI", "onBlockedByLimit", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    voiceLoginUI.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(voiceLoginUI, "com/tencent/mm/plugin/voiceprint/ui/VoiceLoginUI", "onBlockedByLimit", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    voiceLoginUI.finish();
                    return;
                }
                return;
            }
            v vVar2 = this.f422458e;
            if (vVar2 != null) {
                VoiceLoginUI voiceLoginUI2 = (VoiceLoginUI) vVar2;
                Intent intent2 = new Intent(voiceLoginUI2, (Class<?>) VoicePrintCreateFinishUI.class);
                intent2.putExtra("kscene_type", 77);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(voiceLoginUI2, arrayList2.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceLoginUI", "onNetworkError", "(II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                voiceLoginUI2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(voiceLoginUI2, "com/tencent/mm/plugin/voiceprint/ui/VoiceLoginUI", "onNetworkError", "(II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                voiceLoginUI2.finish();
                return;
            }
            return;
        }
        if (n1Var.getType() == 618) {
            String str2 = ((h) n1Var).f422410f;
            this.f422457d = str2;
            if (!x8.K0(str2)) {
                n8.e().g(new l(73, this.f422457d));
            }
        }
        if (n1Var.getType() == 616) {
            l lVar = (l) n1Var;
            this.f422459f = lVar.f422427g;
            String str3 = lVar.f422426f;
            boolean z16 = x8.f182599a;
            v vVar3 = this.f422458e;
            if (vVar3 != null) {
                VoiceLoginUI voiceLoginUI3 = (VoiceLoginUI) vVar3;
                voiceLoginUI3.f166114p = str3;
                voiceLoginUI3.f166110i.d();
                voiceLoginUI3.f166110i.setTipText(str3);
                voiceLoginUI3.K6();
                voiceLoginUI3.f166107f.setEnabled(true);
            }
        }
        if (n1Var.getType() == 617) {
            o oVar = (o) n1Var;
            if (oVar.f422438n != 0) {
                v vVar4 = this.f422458e;
                if (vVar4 != null) {
                    ((VoiceLoginUI) vVar4).Q6(false);
                    return;
                }
                return;
            }
            this.f422460g = oVar.f422439o;
            v vVar5 = this.f422458e;
            if (vVar5 != null) {
                ((VoiceLoginUI) vVar5).Q6(true);
            }
        }
    }
}
