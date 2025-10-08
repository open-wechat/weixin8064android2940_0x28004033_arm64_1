package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;
import wq4.al2;

/* loaded from: classes2.dex */
public final class h6 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f96730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tv0.a f96731e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f96732f;

    public h6(MMActivity mMActivity, tv0.a aVar, al2 al2Var) {
        this.f96730d = mMActivity;
        this.f96731e = aVar;
        this.f96732f = al2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        tv0.a aVar = this.f96731e;
        if (i17 != -1) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Vc(ah0.v.Y(((tv0.f) aVar).f367121a.getString(0)), 2, 2L, "", 0L, this.f96732f);
            return;
        }
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("SendMsgUsernames");
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>(0);
        }
        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(stringArrayListExtra, ";");
        MMActivity mMActivity = this.f96730d;
        tw4.e1.S(mMActivity, mMActivity.getString(R.string.f46532yi));
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        long jY = ah0.v.Y(((tv0.f) aVar).f367121a.getString(0));
        kotlin.jvm.internal.o.d(strC1);
        f3Var.Vc(jY, 2, 1L, strC1, stringArrayListExtra.size(), this.f96732f);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "[shareAlbumToSnsTimeLine] " + ((tv0.f) aVar).f367121a.getString(1) + " to " + stringArrayListExtra, null);
    }
}
