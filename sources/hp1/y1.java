package hp1;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;

/* loaded from: classes10.dex */
public class y1 implements s20.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f264138d;

    public y1(CollectMainUI collectMainUI) {
        this.f264138d = collectMainUI;
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        CollectMainUI collectMainUI;
        String str2;
        if (str == null || (str2 = (collectMainUI = this.f264138d).f90982r1) == null || !str.equals(str2)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollectMainUI", "cdnImageDownloadListener mchPhoto = %s notifyKey = %s", collectMainUI.f90982r1, str);
        collectMainUI.f7();
    }
}
