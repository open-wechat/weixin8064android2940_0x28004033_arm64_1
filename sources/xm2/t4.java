package xm2;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.plugin.finder.video.FinderRecordPluginLayout;

/* loaded from: classes3.dex */
public final class t4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderRecordPluginLayout f425197d;

    public t4(FinderRecordPluginLayout finderRecordPluginLayout) {
        this.f425197d = finderRecordPluginLayout;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        FinderRecordPluginLayout finderRecordPluginLayout = this.f425197d;
        finderRecordPluginLayout.H = true;
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = finderRecordPluginLayout.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
