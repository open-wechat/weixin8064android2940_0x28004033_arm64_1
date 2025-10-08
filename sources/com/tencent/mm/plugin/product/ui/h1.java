package com.tencent.mm.plugin.product.ui;

import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public class h1 implements v {

    /* renamed from: a */
    public final /* synthetic */ MallProductUI f144492a;

    public h1(MallProductUI mallProductUI) {
        this.f144492a = mallProductUI;
    }

    @Override // com.tencent.mm.plugin.product.ui.v
    public void a(int i16, int i17, String str) {
        LinkedList linkedList;
        MallProductUI mallProductUI = this.f144492a;
        if (i16 != 0 || i17 != 0) {
            if (i17 != -10010003) {
                mallProductUI.f144389e = str;
                mallProductUI.showDialog(-10001);
                return;
            }
            mallProductUI.setContentViewVisibility(0);
            mallProductUI.f144443f.setVisibility(8);
            mallProductUI.f144444g.setVisibility(0);
            List list = mallProductUI.f144457w.f310900c;
            if (list == null || list.size() <= 0) {
                return;
            }
            mallProductUI.f144455u.f144555e = list;
            return;
        }
        nf3.t tVar = mallProductUI.f144457w.f310899b;
        if (tVar == null) {
            mallProductUI.showOptionMenu(false);
        } else {
            mallProductUI.showOptionMenu(true);
            mallProductUI.setContentViewVisibility(0);
            mallProductUI.f144443f.setVisibility(0);
            mallProductUI.f144444g.setVisibility(8);
            of3.c cVar = tVar.f310949e;
            if (cVar != null) {
                mallProductUI.f144446i.setText(cVar.f319313d);
                TextView textView = mallProductUI.f144447m;
                of3.c cVar2 = tVar.f310949e;
                textView.setText(nf3.h.c(cVar2.f319316g, cVar2.f319317h, cVar2.f319329w));
                mallProductUI.f144448n.setText(nf3.h.b(r3.f319315f, tVar.f310949e.f319329w));
            }
            if (mallProductUI.f144457w.g() <= 0) {
                mallProductUI.f144456v.setEnabled(false);
                mallProductUI.f144456v.setText(R.string.gs3);
            } else if (mallProductUI.f144457w.f310899b.f310948d <= 0) {
                mallProductUI.f144456v.setEnabled(false);
                mallProductUI.f144456v.setText(R.string.gs2);
            } else {
                mallProductUI.f144456v.setEnabled(true);
                if (x8.K0(tVar.f310954j)) {
                    mallProductUI.f144456v.setText(R.string.grr);
                } else {
                    mallProductUI.f144456v.setText(tVar.f310954j);
                }
            }
            of3.c cVar3 = tVar.f310949e;
            if (cVar3 == null || (linkedList = cVar3.f319328v) == null || linkedList.size() <= 0) {
                mallProductUI.f144452r.setVisibility(8);
            } else {
                mallProductUI.f144452r.setVisibility(0);
                mallProductUI.f144453s.c(tVar.f310949e.f319328v);
                mallProductUI.f144453s.notifyDataSetChanged();
            }
            of3.c cVar4 = tVar.f310949e;
            if (cVar4 == null || x8.K0(cVar4.f319320n)) {
                mallProductUI.f144451q.setVisibility(8);
                mallProductUI.f144449o.setVisibility(8);
            } else {
                mallProductUI.f144451q.setVisibility(0);
                mallProductUI.f144449o.setVisibility(0);
                mallProductUI.f144449o.setText(tVar.f310949e.f319320n);
            }
            if (x8.K0(tVar.f310955k)) {
                mallProductUI.f144450p.setVisibility(8);
            } else {
                mallProductUI.f144450p.setVisibility(0);
                mallProductUI.f144450p.setText(tVar.f310955k);
            }
            mallProductUI.showOptionMenu(true);
            if (!x8.K0(mallProductUI.f144457w.f310908k)) {
                s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
                o oVar = new o(mallProductUI.f144457w.f310908k);
                ((r20.e) fVar).getClass();
                mallProductUI.f144445h.setImageBitmap(yy0.w0.d(oVar));
                ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(mallProductUI);
            }
        }
        Button button = mallProductUI.f144456v;
        if (button != null) {
            button.postDelayed(new g1(this), 200L);
        }
    }
}
