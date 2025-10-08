package com.tencent.mm.ui.contact;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public class l3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m3 f194067d;

    public l3(m3 m3Var) {
        this.f194067d = m3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m3 m3Var = this.f194067d;
        List list = m3Var.f194078d.f194146h;
        if (list != null && list.contains("wework")) {
            m3Var.f194078d.f194146h.clear();
            m3Var.f194078d.f194146h.add("wework");
        }
        if (m3Var.f194078d.f194144f.size() > 0 || m3Var.f194078d.f194146h.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EnterpriseBizView", "biz list size = %s", Integer.valueOf(m3Var.f194078d.f194144f.size()));
            p3 p3Var = m3Var.f194078d;
            if (p3Var.f194143e == null) {
                View.inflate(p3Var.getContext(), R.layout.a8z, m3Var.f194078d);
                p3 p3Var2 = m3Var.f194078d;
                p3Var2.f194143e = (LinearLayout) p3Var2.findViewById(R.id.cg7);
            }
            m3Var.f194078d.f194143e.removeAllViews();
            if (m3Var.f194078d.f194146h.size() > 0) {
                for (int i16 = 0; i16 < m3Var.f194078d.f194146h.size(); i16++) {
                    i8 i8Var = new i8(m3Var.f194078d.getContext(), (String) m3Var.f194078d.f194146h.get(i16));
                    m3Var.f194078d.f194143e.addView(i8Var);
                    if (i16 == m3Var.f194078d.f194146h.size() - 1 && m3Var.f194078d.f194144f.size() == 0) {
                        View viewFindViewById = i8Var.findViewById(R.id.dgy);
                        int paddingLeft = viewFindViewById.getPaddingLeft();
                        viewFindViewById.setBackground(lk.d(m3Var.f194078d.f194142d, R.attr.f35164gp));
                        viewFindViewById.findViewById(R.id.f40821dh0).setBackground(null);
                        viewFindViewById.setPadding(paddingLeft, 0, 0, 0);
                    } else {
                        i8Var.findViewById(R.id.dgy).setBackground(null);
                        i8Var.findViewById(R.id.dgy).findViewById(R.id.f40821dh0).setBackground(lk.d(m3Var.f194078d.f194142d, R.attr.f35164gp));
                    }
                }
            }
            if (m3Var.f194078d.f194144f.size() > 0) {
                m3Var.f194078d.f194145g = new HashMap();
                for (int i17 = 0; i17 < m3Var.f194078d.f194144f.size(); i17++) {
                    String str = (String) m3Var.f194078d.f194144f.get(i17);
                    s3 s3Var = new s3(m3Var.f194078d.getContext(), str);
                    m3Var.f194078d.f194143e.addView(s3Var);
                    m3Var.f194078d.f194145g.put(str, s3Var);
                    if (i17 == m3Var.f194078d.f194144f.size() - 1) {
                        View viewFindViewById2 = s3Var.findViewById(R.id.dgy);
                        int paddingLeft2 = viewFindViewById2.getPaddingLeft();
                        viewFindViewById2.setBackgroundResource(R.drawable.bfj);
                        viewFindViewById2.findViewById(R.id.dgz).setBackground(null);
                        viewFindViewById2.setPadding(paddingLeft2, 0, 0, 0);
                    } else {
                        s3Var.findViewById(R.id.dgy).setBackground(null);
                        View viewFindViewById3 = s3Var.findViewById(R.id.dgy).findViewById(R.id.dgz);
                        int paddingRight = viewFindViewById3.getPaddingRight();
                        viewFindViewById3.setBackgroundResource(R.drawable.bfj);
                        viewFindViewById3.setPadding(0, 0, paddingRight, 0);
                    }
                }
            }
            p3 p3Var3 = m3Var.f194078d;
            p3Var3.f194147i.a(p3Var3.getEnterpriseFriendCount());
        }
    }
}
