package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import com.tencent.mm.ui.qc;
import java.util.ArrayList;
import wq4.vi2;

/* loaded from: classes.dex */
public final class c6 implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vi2 f96583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ us4.n f96584e;

    public c6(vi2 vi2Var, us4.n nVar) {
        this.f96583d = vi2Var;
        this.f96584e = nVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>(0);
        }
        us4.n nVar = this.f96584e;
        vi2 vi2Var = this.f96583d;
        if (i17 != -1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "share finderObject " + vi2Var.getString(7) + " cancel", null);
            nVar.a(Boolean.FALSE);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "share finderObject " + vi2Var.getString(7) + " to " + stringArrayListExtra, null);
        nVar.a(Boolean.TRUE);
    }
}
