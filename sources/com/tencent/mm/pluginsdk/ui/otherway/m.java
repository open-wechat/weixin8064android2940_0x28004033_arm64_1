package com.tencent.mm.pluginsdk.ui.otherway;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import tw4.t4;
import wq4.us5;

/* loaded from: classes6.dex */
public final class m implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f180545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f180546e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f180547f;

    public m(t tVar, String str, di5.l lVar) {
        this.f180545d = tVar;
        this.f180546e = str;
        this.f180547f = lVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        t tVar = this.f180545d;
        ArrayList arrayList = tVar.f180570f;
        String str = this.f180546e;
        arrayList.removeIf(new l(str));
        String str2 = tVar.f180568d;
        m2.j("MicroMsg.OpenByOtherMMKV", "removeShortCupApp: " + str + ", " + str2, null);
        if (!x8.K0(str) && !x8.K0(str2)) {
            r4 r4VarI = r4.I("recent_use_app_mmkv", 2, null);
            us5 us5Var = new us5();
            byte[] bArrJ = r4VarI.j("shortcut:" + str2);
            if (bArrJ != null) {
                us5Var.parseFrom(bArrJ);
            }
            LinkedList linkedList = us5Var.f411930d;
            if (linkedList != null) {
                linkedList.remove(str);
            }
            r4VarI.D("shortcut:" + str2, us5Var.toByteArray());
        }
        this.f180547f.invoke(Integer.valueOf(i16));
    }
}
