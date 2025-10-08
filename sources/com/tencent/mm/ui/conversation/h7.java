package com.tencent.mm.ui.conversation;

import android.content.res.Resources;
import com.tencent.mm.ui.nk;

/* loaded from: classes9.dex */
public class h7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f194848d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f194849e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MainUI f194850f;

    public h7(MainUI mainUI, boolean z16) {
        this.f194850f = mainUI;
        this.f194849e = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException, ClassNotFoundException {
        MainUI mainUI = this.f194850f;
        if (mainUI.f194433o == null) {
            return;
        }
        int i16 = nk.i(mainUI.getContext(), -1);
        int iA = qo4.l1.a(mainUI.f194433o.getContext());
        if (i16 <= 0 || iA <= 0) {
            if (this.f194848d < 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "[trySetListViewMargin] try getStatusHeight again!", null);
                mainUI.f194433o.post(this);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MainUI", "[trySetListViewMargin] try getStatusHeight finally!", null);
            }
            this.f194848d++;
        } else if (i16 != mainUI.f194433o.getPaddingTop()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "[initListViewPadding] now:%s old:%s", Integer.valueOf(i16), Integer.valueOf(mainUI.f194433o.getPaddingTop()));
            if (this.f194849e) {
                iA = 0;
            }
            mainUI.Z(iA, i16);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "[trySetListViewMargin] has try more once! it's right! statusHeight:%s", Integer.valueOf(i16));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "[trySetListViewMargin] tryCount:%s statusHeight:%s", Integer.valueOf(this.f194848d), Integer.valueOf(i16));
    }
}
