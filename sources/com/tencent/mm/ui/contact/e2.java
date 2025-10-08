package com.tencent.mm.ui.contact;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import wq4.ic5;

/* loaded from: classes.dex */
public class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f193751d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f193752e;

    public e2(f2 f2Var, int i16) {
        this.f193752e = f2Var;
        this.f193751d = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Runnable runnable;
        pv0.o oVarH = pv0.o.h();
        f2 f2Var = this.f193752e;
        ContactRemarkInfoModUI contactRemarkInfoModUI = f2Var.f193769a;
        String str = contactRemarkInfoModUI.f193459u;
        LinkedList linkedList = contactRemarkInfoModUI.f193468y;
        int i16 = this.f193751d;
        String strD = oVarH.d(str, ((wq4.t4) linkedList.get(i16)).f410450d);
        f2Var.f193769a.H.add(i16, strD);
        if (i16 < f2Var.f193769a.K.size()) {
            ((ic5) f2Var.f193769a.K.get(i16)).set(2, strD);
        }
        if (i16 == 0 && ((wq4.t4) f2Var.f193769a.f193468y.get(i16)).f410451e == null) {
            f2Var.f193769a.F.add(strD);
            f2Var.f193769a.f193471z.remove(i16);
        }
        ContactRemarkInfoModUI contactRemarkInfoModUI2 = f2Var.f193769a;
        contactRemarkInfoModUI2.W6(contactRemarkInfoModUI2.H, 0);
        ContactRemarkInfoModUI contactRemarkInfoModUI3 = f2Var.f193769a;
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "checkRunPendingAddRecommendImage() called remarkImageDownloadCount:%s", Integer.valueOf(contactRemarkInfoModUI3.L1));
        if (contactRemarkInfoModUI3.L1 != 0 || (runnable = contactRemarkInfoModUI3.I1) == null) {
            return;
        }
        runnable.run();
        contactRemarkInfoModUI3.I1 = null;
    }
}
