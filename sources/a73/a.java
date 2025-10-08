package a73;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.mmsight.ui.progressbar.MMSightProgressBar;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class a extends q3 {

    /* renamed from: a */
    public final /* synthetic */ MMSightProgressBar f1475a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(MMSightProgressBar mMSightProgressBar, Looper looper) {
        super(looper);
        this.f1475a = mMSightProgressBar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what == 233) {
            this.f1475a.getClass();
        }
    }
}
