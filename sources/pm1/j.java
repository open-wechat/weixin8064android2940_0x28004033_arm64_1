package pm1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.card.sharecard.ui.CardConsumeSuccessUI;

/* loaded from: classes13.dex */
public class j implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardConsumeSuccessUI f328753d;

    public j(CardConsumeSuccessUI cardConsumeSuccessUI) {
        this.f328753d = cardConsumeSuccessUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        int i17 = CardConsumeSuccessUI.G;
        CardConsumeSuccessUI cardConsumeSuccessUI = this.f328753d;
        cardConsumeSuccessUI.M6(0);
        cardConsumeSuccessUI.finish();
    }
}
