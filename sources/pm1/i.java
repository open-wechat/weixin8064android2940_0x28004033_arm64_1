package pm1;

import android.content.res.Resources;
import com.tencent.mm.plugin.card.sharecard.ui.CardConsumeSuccessUI;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardConsumeSuccessUI f328752d;

    public i(CardConsumeSuccessUI cardConsumeSuccessUI) {
        this.f328752d = cardConsumeSuccessUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        int i16 = CardConsumeSuccessUI.G;
        this.f328752d.Q6();
    }
}
