package xm2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.finder.video.FinderRecordPluginLayout;

/* loaded from: classes13.dex */
public final class u4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderRecordPluginLayout f425220d;

    public u4(FinderRecordPluginLayout finderRecordPluginLayout) {
        this.f425220d = finderRecordPluginLayout;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        int i17 = FinderRecordPluginLayout.K;
        this.f425220d.D(false);
    }
}
