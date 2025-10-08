package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Context;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.e5;
import wq4.h5;

/* loaded from: classes13.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f145206d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f145207e;

    public e(b bVar, boolean z16) {
        this.f145206d = bVar;
        this.f145207e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ig3.f fVar;
        h5 h5Var;
        e5 e5Var;
        LinkedList linkedList;
        kg3.i iVar = (kg3.i) this.f145206d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = iVar.f289264a;
        Integer numValueOf = null;
        if (!this.f145207e) {
            com.tencent.mm.sdk.platformtools.m2.j("FeatureMsgUtil", "success item delete failed", null);
            r3Var.dismiss();
            Context context = iVar.f289268e.f289306d;
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = context.getString(R.string.n99);
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
            return;
        }
        r3Var.dismiss();
        kg3.t tVar = kg3.t.f289346a;
        kg3.f fVar2 = iVar.f289265b.f289295d;
        if (fVar2 == null || (fVar = fVar2.f289231c) == null) {
            fVar = ig3.f.f269926f;
        }
        if (fVar2 != null && (h5Var = fVar2.f289229a) != null && (e5Var = h5Var.f400534i) != null && (linkedList = e5Var.f397930e) != null) {
            numValueOf = Integer.valueOf(linkedList.size());
        }
        tVar.a(fVar, iVar.f289266c, iVar.f289267d, numValueOf);
    }
}
