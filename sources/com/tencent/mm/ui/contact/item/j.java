package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class j implements c {

    /* renamed from: a */
    public final boolean f193960a;

    /* renamed from: b */
    public final /* synthetic */ m f193961b;

    public j(m mVar, boolean z16) {
        this.f193961b = mVar;
        this.f193960a = z16;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = is4.a.D(context) ? LayoutInflater.from(context).inflate(R.layout.ck7, viewGroup, false) : LayoutInflater.from(context).inflate(R.layout.ck6, viewGroup, false);
        i iVar = (i) ((oh5.n) this.f193961b.D).getValue();
        kotlin.jvm.internal.o.e(iVar, "null cannot be cast to non-null type com.tencent.mm.ui.contact.item.ChatroomMemberDataItem.ChatroomMemberViewHolder");
        View viewFindViewById = viewInflate.findViewById(R.id.a_4);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        iVar.f193955b = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.mie);
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.CheckBox");
        iVar.f193956c = (CheckBox) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.odf);
        kotlin.jvm.internal.o.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        iVar.f193957d = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.cut);
        kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        iVar.f193958e = (TextView) viewFindViewById4;
        iVar.f193954a = viewInflate.findViewById(R.id.mjc);
        viewInflate.setTag(iVar);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, d dVar) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x001d  */
    @Override // com.tencent.mm.ui.contact.item.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.content.Context r6, com.tencent.mm.ui.contact.item.b r7, com.tencent.mm.ui.contact.item.d r8, boolean r9, boolean r10) {
        /*
            r5 = this;
            boolean r6 = r7 instanceof com.tencent.mm.ui.contact.item.i
            if (r6 == 0) goto L98
            boolean r6 = r8 instanceof com.tencent.mm.ui.contact.item.m
            if (r6 == 0) goto L98
            com.tencent.mm.ui.contact.item.m r8 = (com.tencent.mm.ui.contact.item.m) r8
            java.lang.String r6 = r8.f193896y
            r0 = 1
            r1 = 0
            if (r6 == 0) goto L1d
            int r6 = r6.length()
            if (r6 <= 0) goto L18
            r6 = r0
            goto L19
        L18:
            r6 = r1
        L19:
            if (r6 != r0) goto L1d
            r6 = r0
            goto L1e
        L1d:
            r6 = r1
        L1e:
            if (r6 == 0) goto L42
            r6 = r7
            com.tencent.mm.ui.contact.item.i r6 = (com.tencent.mm.ui.contact.item.i) r6
            android.widget.ImageView r2 = r6.f193955b
            if (r2 != 0) goto L28
            goto L2d
        L28:
            java.lang.String r3 = r8.f193896y
            r2.setTag(r3)
        L2d:
            java.lang.Class<rt.z> r2 = rt.z.class
            bv4.m r2 = bv4.n0.c(r2)
            rt.z r2 = (rt.z) r2
            android.widget.ImageView r6 = r6.f193955b
            java.lang.String r3 = r8.f193896y
            r4 = 1036831949(0x3dcccccd, float:0.1)
            com.tencent.mm.feature.avatar.w r2 = (com.tencent.mm.feature.avatar.w) r2
            r2.ma(r6, r3, r4)
            goto L4f
        L42:
            r6 = r7
            com.tencent.mm.ui.contact.item.i r6 = (com.tencent.mm.ui.contact.item.i) r6
            android.widget.ImageView r6 = r6.f193955b
            if (r6 == 0) goto L4f
            r2 = 2131232145(0x7f080591, float:1.808039E38)
            r6.setImageResource(r2)
        L4f:
            com.tencent.mm.ui.contact.item.i r7 = (com.tencent.mm.ui.contact.item.i) r7
            android.widget.CheckBox r6 = r7.f193956c
            if (r6 == 0) goto L8a
            boolean r2 = r5.f193960a
            if (r2 == 0) goto L82
            r6.setVisibility(r1)
            r2 = 2131235060(0x7f0810f4, float:1.8086303E38)
            r6.setBackgroundResource(r2)
            if (r9 == 0) goto L7b
            r6.setChecked(r0)
            r6.setEnabled(r1)
            boolean r9 = com.tencent.mm.ui.oj.C()
            if (r9 == 0) goto L74
            r9 = 2131689984(0x7f0f0200, float:1.9008999E38)
            goto L77
        L74:
            r9 = 2131689983(0x7f0f01ff, float:1.9008997E38)
        L77:
            r6.setBackgroundResource(r9)
            goto L8a
        L7b:
            r6.setChecked(r10)
            r6.setEnabled(r0)
            goto L8a
        L82:
            if (r6 != 0) goto L85
            goto L8a
        L85:
            r9 = 8
            r6.setVisibility(r9)
        L8a:
            java.lang.CharSequence r6 = r8.f193895x
            android.widget.TextView r9 = r7.f193957d
            com.tencent.mm.plugin.fts.ui.e3.a(r6, r9)
            java.lang.CharSequence r6 = r8.F
            android.widget.TextView r7 = r7.f193958e
            com.tencent.mm.plugin.fts.ui.e3.a(r6, r7)
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.item.j.c(android.content.Context, com.tencent.mm.ui.contact.item.b, com.tencent.mm.ui.contact.item.d, boolean, boolean):void");
    }
}
