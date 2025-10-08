package ia4;

import com.tencent.mm.plugin.transvoice.ui.LanguageChoiceLayout;

/* loaded from: classes7.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f268960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LanguageChoiceLayout f268961e;

    public j(LanguageChoiceLayout languageChoiceLayout, int i16) {
        this.f268961e = languageChoiceLayout;
        this.f268960d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f268961e.f165432g.animate().translationY(0.0f).setDuration(200L).setListener(null).withEndAction(new i(this)).start();
    }
}
