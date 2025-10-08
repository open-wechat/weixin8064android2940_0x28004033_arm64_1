package com.tencent.mm.ui.contact;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MaskLayout;

/* loaded from: classes7.dex */
public class s3 extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Context f194225d;

    /* renamed from: e, reason: collision with root package name */
    public final String f194226e;

    public s3(Context context, String str) {
        super(context);
        this.f194225d = context;
        this.f194226e = str;
        View viewInflate = View.inflate(getContext(), R.layout.f44837a90, this);
        View viewFindViewById = findViewById(R.id.dgy);
        viewInflate.setOnClickListener(new q3(this));
        viewFindViewById.setOnTouchListener(new r3(this));
        com.tencent.mm.storage.d3 d3VarQ = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).q(str);
        if (d3VarQ == null || ((int) d3VarQ.f61774x2) <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EnterpriseBizViewItem", "contact is null, %s", str);
            return;
        }
        MaskLayout maskLayout = (MaskLayout) viewFindViewById.findViewById(R.id.ajy);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) maskLayout.getContentView(), str);
        if (d3VarQ.l1() == 0 || nt0.x7.b() == null) {
            maskLayout.setMaskBitmap(null);
        } else {
            String strB = ((o24.d) nt0.x7.b()).b(d3VarQ.l1(), false);
            if (strB != null) {
                maskLayout.b(bu0.j1.b(strB, 1.5f), tw4.s8.SUBSCRIPT_DRAWABLE_DIRECTION_BOTTOM_RIGHT);
            } else {
                maskLayout.setMaskBitmap(null);
            }
        }
        ((TextView) findViewById(R.id.dgz)).setText(d3VarQ.k2());
    }
}
