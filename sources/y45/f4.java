package y45;

import com.tencent.mm.plugin.setting.ui.setting.SettingsTranslateLanguageIntroduceUI;
import com.tencent.mm.plugin.setting.ui.setting.SettingsTranslateLanguageIntroduceUI$$c;
import com.tencent.mm.ui.widget.WeSwitch;

/* loaded from: classes3.dex */
public class f4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f429832d;

    public f4(g4 g4Var) {
        this.f429832d = g4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        WeSwitch weSwitch = this.f429832d.f429837a.f429849g;
        e4 e4Var = weSwitch.M;
        if (e4Var != null) {
            boolean z16 = weSwitch.f198119x;
            ((SettingsTranslateLanguageIntroduceUI$$c) e4Var).getClass();
            int i16 = SettingsTranslateLanguageIntroduceUI.f151293m;
            ((gn.s) ((ds2.w) bv4.n0.c(ds2.w.class))).getClass();
            gn.d.f254624a.e().C("enable_globally", z16);
        }
    }
}
