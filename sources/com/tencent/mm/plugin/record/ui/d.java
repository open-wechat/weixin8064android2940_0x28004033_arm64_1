package com.tencent.mm.plugin.record.ui;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ vz1.s1 f146150d;

    public d(e eVar, vz1.s1 s1Var) {
        this.f146150d = s1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = com.tencent.mm.plugin.record.ui.viewWrappers.t.f146358c;
        vz1.s1 s1Var = this.f146150d;
        View view = (View) ((HashMap) map).get(s1Var.field_dataId);
        if (view == null) {
            return;
        }
        rh3.b bVar = (rh3.b) view.getTag();
        String strB = oh3.z0.b(bVar);
        if (bVar.f345980a.T.equals(s1Var.field_dataId)) {
            int i16 = s1Var.field_status;
            String str = s1Var.field_dataId;
            s1Var.E0();
            s1Var.F0();
            ImageView imageView = (ImageView) view.findViewById(R.id.nhn);
            MMPinProgressBtn mMPinProgressBtn = (MMPinProgressBtn) view.findViewById(R.id.lbi);
            com.tencent.mm.plugin.sight.decode.model.a aVar = (com.tencent.mm.plugin.sight.decode.model.a) view.findViewById(R.id.h88);
            imageView.setVisibility(8);
            mMPinProgressBtn.setVisibility(8);
            m2.j("MicroMsg.FavRecordAdapter", "setVideoPath " + strB, null);
            aVar.setCanPlay(true);
            aVar.c(strB, false, 0);
        }
    }
}
