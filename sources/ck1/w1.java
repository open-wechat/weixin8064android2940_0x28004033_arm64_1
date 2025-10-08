package ck1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class w1 extends vw4.b {
    public w1(y1 y1Var) {
    }

    @Override // vw4.b
    public void a(View view, vw4.a aVar) {
        if (view == null || aVar == null || !(aVar instanceof x1)) {
            return;
        }
        ((x1) aVar).f24571a = (TextView) view.findViewById(R.id.o_y);
    }

    @Override // vw4.b
    public void b(Context context, vw4.a aVar, vw4.c cVar, Object... objArr) {
        if (context == null || aVar == null || cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ReadMoreBtnDataItem", "Context or ViewHolder or DataItem or DataItem.data is null.", null);
            return;
        }
        if (!(aVar instanceof x1)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ReadMoreBtnDataItem", "The ViewHolder is not a instance of MoreBtnViewHolder.", null);
        } else if (cVar instanceof y1) {
            ((x1) aVar).f24571a.setText(((y1) cVar).f24575d);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ReadMoreBtnDataItem", "The DataItem is not a instance of MoreBtnDataItem.", null);
        }
    }

    @Override // vw4.b
    public View c(Context context, ViewGroup viewGroup, View view) {
        return view == null ? View.inflate(context, R.layout.f45444cj0, null) : view;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    @Override // vw4.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(android.content.Context r11, android.view.View r12, vw4.c r13, java.lang.Object... r14) {
        /*
            r10 = this;
            r12 = 1
            if (r11 == 0) goto L7d
            if (r13 == 0) goto L7d
            r0 = 0
            if (r14 == 0) goto L19
            int r1 = r14.length
            r2 = 2
            if (r1 < r2) goto L19
            r14 = r14[r12]
            boolean r1 = r14 instanceof java.lang.Integer
            if (r1 == 0) goto L19
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r14 = r14.intValue()
            goto L1a
        L19:
            r14 = r0
        L1a:
            ck1.y1 r13 = (ck1.y1) r13
            android.content.Intent r1 = new android.content.Intent
            java.lang.Class<com.tencent.mm.plugin.brandservice.ui.BizSearchDetailPageUI> r2 = com.tencent.mm.plugin.brandservice.ui.BizSearchDetailPageUI.class
            r1.<init>(r11, r2)
            java.lang.String r2 = "keyword"
            java.lang.String r3 = r13.f24577f
            r1.putExtra(r2, r3)
            java.lang.String r2 = "businessType"
            long r3 = r13.f24576e
            r1.putExtra(r2, r3)
            java.lang.String r2 = "offset"
            int r13 = r13.f24578g
            r1.putExtra(r2, r13)
            java.lang.String r13 = "showEditText"
            r1.putExtra(r13, r12)
            java.lang.String r13 = "fromScene"
            r1.putExtra(r13, r14)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            r13.add(r1)
            java.util.Collections.reverse(r13)
            java.lang.Object[] r3 = r13.toArray()
            java.lang.String r4 = "com/tencent/mm/plugin/brandservice/ui/ReadMoreBtnDataItem$1"
            java.lang.String r5 = "onItemClick"
            java.lang.String r6 = "(Landroid/content/Context;Landroid/view/View;Lcom/tencent/mm/ui/base/sortview/BaseDataItem;[Ljava/lang/Object;)Z"
            java.lang.String r7 = "Undefined"
            java.lang.String r8 = "startActivity"
            java.lang.String r9 = "(Landroid/content/Intent;)V"
            r2 = r11
            ie0.a.d(r2, r3, r4, r5, r6, r7, r8, r9)
            java.lang.Object r13 = r13.get(r0)
            android.content.Intent r13 = (android.content.Intent) r13
            r11.startActivity(r13)
            java.lang.String r1 = "com/tencent/mm/plugin/brandservice/ui/ReadMoreBtnDataItem$1"
            java.lang.String r2 = "onItemClick"
            java.lang.String r3 = "(Landroid/content/Context;Landroid/view/View;Lcom/tencent/mm/ui/base/sortview/BaseDataItem;[Ljava/lang/Object;)Z"
            java.lang.String r4 = "Undefined"
            java.lang.String r5 = "startActivity"
            java.lang.String r6 = "(Landroid/content/Intent;)V"
            r0 = r11
            ie0.a.f(r0, r1, r2, r3, r4, r5, r6)
        L7d:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ck1.w1.d(android.content.Context, android.view.View, vw4.c, java.lang.Object[]):boolean");
    }
}
