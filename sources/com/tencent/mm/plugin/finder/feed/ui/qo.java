package com.tencent.mm.plugin.finder.feed.ui;

import android.net.Uri;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class qo implements pp4.b0 {

    /* renamed from: a */
    public final /* synthetic */ SelectLocalFileRouterUI f104672a;

    /* renamed from: b */
    public final /* synthetic */ Uri f104673b;

    public qo(SelectLocalFileRouterUI selectLocalFileRouterUI, Uri uri) {
        this.f104672a = selectLocalFileRouterUI;
        this.f104673b = uri;
    }

    @Override // pp4.b0
    public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        kotlin.jvm.internal.o.d(strArr);
        boolean z16 = !(strArr.length == 0);
        SelectLocalFileRouterUI selectLocalFileRouterUI = this.f104672a;
        if (!z16 || iArr[0] != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderSelectLocalFileUI", "requestStoragePermission failed", null);
            tw4.e1.B(selectLocalFileRouterUI.getContext(), selectLocalFileRouterUI.getContext().getString(R.string.hhe), "", selectLocalFileRouterUI.getContext().getString(R.string.g6z), selectLocalFileRouterUI.getContext().getString(R.string.hh9), false, new oo(selectLocalFileRouterUI), new po(selectLocalFileRouterUI));
        } else {
            int i17 = SelectLocalFileRouterUI.f103903q;
            selectLocalFileRouterUI.O6(this.f104673b);
            com.tencent.mm.sdk.platformtools.m2.j("FinderSelectLocalFileUI", "requestStoragePermission success", null);
        }
    }
}
