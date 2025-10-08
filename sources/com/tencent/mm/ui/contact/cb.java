package com.tencent.mm.ui.contact;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class cb extends c4 {

    /* renamed from: h */
    public final int f193712h;

    /* renamed from: i */
    public final r53.i3 f193713i;

    public cb(Context context, List list, List list2, boolean z16) {
        super(context, list, list2, z16);
        this.f193712h = ((Activity) context).getIntent().getIntExtra("CONTACT_INFO_UI_SOURCE", 10);
        this.f193713i = (r53.i3) rg0.j1.s(r53.i3.class);
    }

    @Override // com.tencent.mm.ui.contact.c4
    public int a() {
        return R.layout.bin;
    }

    @Override // com.tencent.mm.ui.contact.c4
    public int c(com.tencent.mm.storage.d3 d3Var) {
        iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
        String strH1 = d3Var.h1();
        ((hw.a) iVar).getClass();
        List listM = nt0.s1.m(strH1);
        int i16 = 0;
        int i17 = 0;
        while (true) {
            LinkedList linkedList = (LinkedList) listM;
            if (i16 >= linkedList.size()) {
                return i17;
            }
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) this.f193713i).fa().n((String) linkedList.get(i16), true);
            if (d3VarN != null) {
                String strH12 = d3VarN.h1();
                boolean z16 = !TextUtils.isEmpty(strH12) && strH12.contains("@openim");
                if (d3VarN.u2() && !z16 && !nt0.w1.K(d3VarN.h1())) {
                    i17++;
                }
            }
            i16++;
        }
    }

    @Override // com.tencent.mm.ui.contact.c4, android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        View view2 = super.getView(i16, view, viewGroup);
        ((j4) view2.getTag()).f194040e.setOnClickListener(new bb(this, (com.tencent.mm.storage.d3) this.f193703e.get(i16)));
        return view2;
    }
}
