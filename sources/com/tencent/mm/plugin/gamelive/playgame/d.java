package com.tencent.mm.plugin.gamelive.playgame;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import c75.x;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.v1;

/* loaded from: classes3.dex */
public class d implements x {

    /* renamed from: d */
    public final /* synthetic */ c f133636d;

    public d(c cVar) {
        this.f133636d = cVar;
    }

    @Override // c75.x
    public void y1(c2 c2Var, View view, int i16, h3 h3Var) {
        View view2;
        f fVar = (f) ((s0) h3Var).f20435i;
        c cVar = this.f133636d;
        e eVar = cVar.f133632f;
        String str = fVar.f133637d;
        a aVar = (a) eVar;
        v1 v1Var = aVar.f133606a;
        if (v1Var == null || (view2 = v1Var.f198618f) == null) {
            m2.e("GameLivePlayGameAnchorInviteWidget", "null", null);
        } else {
            int i17 = fVar.f133638e;
            aVar.f133618m = i17;
            aVar.f133617l.f133575d = i17;
            ((TextView) view2.findViewById(R.id.krq)).setText(str);
        }
        cVar.d();
    }
}
