package xq0;

import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class x9 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public int f426834d;

    /* renamed from: e */
    public final ij0.i f426835e;

    /* renamed from: f */
    public final ArrayList f426836f;

    /* renamed from: g */
    public di5.l f426837g;

    /* renamed from: h */
    public u9 f426838h;

    public x9(int i16) {
        this.f426834d = i16;
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f426835e = fVar.a();
        this.f426836f = new ArrayList();
    }

    public abstract boolean A(int i16);

    public abstract boolean C(int i16);

    public abstract com.tencent.mm.protobuf.g F(int i16);

    public void G(int i16, fa holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View view = holder.f426365h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingTemplateAdapter", "onBindViewHolderUpdateSelection", "(ILcom/tencent/mm/mj_publisher/finder/shoot_composing/TemplateNormalViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingTemplateAdapter", "onBindViewHolderUpdateSelection", "(ILcom/tencent/mm/mj_publisher/finder/shoot_composing/TemplateNormalViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        holder.f426364g.setVisibility(8);
        holder.f426363f.setVisibility(8);
    }

    public void H(String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        u9 u9Var = this.f426838h;
        if (kotlin.jvm.internal.o.b(u9Var != null ? u9Var.f426763a : null, templateId)) {
            this.f426838h = null;
        }
        Iterator it = this.f426836f.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (kotlin.jvm.internal.o.b(((hi3.o) it.next()).f261957b, templateId)) {
                break;
            } else {
                i16++;
            }
        }
        if (i16 >= 0) {
            notifyItemChanged(x(i16), v9.f426782d);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingImproveRecordMaasTemplateAdapter", "onTemplateDownloadFinished: templateId not found: ".concat(templateId), null);
        }
    }

    public final void I(int i16) {
        String strY = y(i16);
        if (strY == null) {
            return;
        }
        com.tencent.mm.protobuf.g gVarF = F(i16);
        js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.l6(m7Var, strY, null), 3, null);
        Map mapDa = m7Var.da();
        mapDa.put("template_id", strY);
        mapDa.put("template_tab_id", 0);
        mapDa.put("template_position", Integer.valueOf(i16));
        try {
            if (gVarF != null) {
                String strEncodeToString = Base64.encodeToString(gVarF.f181696a, 2);
                kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
                mapDa.put("template_session_buffer", strEncodeToString);
            } else {
                mapDa.put("template_session_buffer", "");
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingImproveRecordMaasTemplateAdapter", "encodeToString templateSessionBuffer exception: " + e16, null);
            mapDa.put("template_session_buffer", "");
        }
        if (kotlin.jvm.internal.o.b(strY, "kEmptyTemplateId")) {
            mapDa.put("template_type", 4);
        } else {
            mapDa.put("template_type", 3);
        }
        mapDa.put("template_is_favorite", Boolean.valueOf(C(i16)));
        mapDa.put("template_is_aigc", Boolean.valueOf(A(i16)));
        mapDa.put("view_id", "sc_template_expose");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("sc_template_expose", null, mapDa, 6, false);
    }

    public void J(String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        if (this.f426838h != null) {
            H(templateId);
        }
        int i16 = 0;
        this.f426838h = new u9(templateId, 0);
        Iterator it = this.f426836f.iterator();
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (kotlin.jvm.internal.o.b(((hi3.o) it.next()).f261957b, templateId)) {
                break;
            } else {
                i16++;
            }
        }
        if (i16 >= 0) {
            notifyItemChanged(x(i16), v9.f426782d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r23, int r24, java.util.List r25) {
        /*
            r22 = this;
            r0 = r22
            r1 = r24
            r2 = r25
            r3 = r23
            xq0.fa r3 = (xq0.fa) r3
            java.lang.String r4 = "holder"
            kotlin.jvm.internal.o.g(r3, r4)
            java.lang.String r4 = "payloads"
            kotlin.jvm.internal.o.g(r2, r4)
            boolean r4 = r25.isEmpty()
            android.widget.TextView r5 = r3.f426363f
            if (r4 == 0) goto L2b
            r0.onBindViewHolder(r3, r1)
            android.view.View r1 = r3.itemView
            java.lang.CharSequence r2 = r5.getText()
            r1.setContentDescription(r2)
            goto Lea
        L2b:
            xq0.v9 r4 = xq0.v9.f426782d
            boolean r4 = r2.contains(r4)
            if (r4 == 0) goto Ldf
            xq0.u9 r1 = r0.f426838h
            r2 = 8
            r4 = 0
            android.widget.ProgressBar r6 = r3.f426364g
            if (r1 == 0) goto L91
            java.lang.String r7 = r3.f426361d
            java.lang.String r1 = r1.f426763a
            boolean r1 = kotlin.jvm.internal.o.b(r1, r7)
            if (r1 == 0) goto L91
            android.view.View r1 = r3.f426365h
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.ThreadLocal r7 = je0.c.f279565a
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            r3.add(r7)
            java.util.Collections.reverse(r3)
            java.lang.Object[] r8 = r3.toArray()
            java.lang.String r9 = "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingTemplateAdapter"
            java.lang.String r10 = "onBindViewHolderUpdateDownloadProgress"
            java.lang.String r11 = "(ILcom/tencent/mm/mj_publisher/finder/shoot_composing/TemplateNormalViewHolder;)V"
            java.lang.String r12 = "android/view/View_EXEC_"
            java.lang.String r13 = "setVisibility"
            java.lang.String r14 = "(I)V"
            r7 = r1
            ie0.a.d(r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.Object r3 = r3.get(r4)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r1.setVisibility(r3)
            java.lang.String r8 = "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingTemplateAdapter"
            java.lang.String r9 = "onBindViewHolderUpdateDownloadProgress"
            java.lang.String r10 = "(ILcom/tencent/mm/mj_publisher/finder/shoot_composing/TemplateNormalViewHolder;)V"
            java.lang.String r11 = "android/view/View_EXEC_"
            java.lang.String r12 = "setVisibility"
            java.lang.String r13 = "(I)V"
            ie0.a.f(r7, r8, r9, r10, r11, r12, r13)
            r6.setVisibility(r4)
            goto Ldb
        L91:
            android.view.View r1 = r3.f426365h
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.ThreadLocal r7 = je0.c.f279565a
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
            r3.add(r7)
            java.util.Collections.reverse(r3)
            java.lang.Object[] r15 = r3.toArray()
            java.lang.String r16 = "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingTemplateAdapter"
            java.lang.String r17 = "onBindViewHolderUpdateDownloadProgress"
            java.lang.String r18 = "(ILcom/tencent/mm/mj_publisher/finder/shoot_composing/TemplateNormalViewHolder;)V"
            java.lang.String r19 = "android/view/View_EXEC_"
            java.lang.String r20 = "setVisibility"
            java.lang.String r21 = "(I)V"
            r14 = r1
            ie0.a.d(r14, r15, r16, r17, r18, r19, r20, r21)
            java.lang.Object r3 = r3.get(r4)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r1.setVisibility(r3)
            java.lang.String r15 = "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingTemplateAdapter"
            java.lang.String r16 = "onBindViewHolderUpdateDownloadProgress"
            java.lang.String r17 = "(ILcom/tencent/mm/mj_publisher/finder/shoot_composing/TemplateNormalViewHolder;)V"
            java.lang.String r18 = "android/view/View_EXEC_"
            java.lang.String r19 = "setVisibility"
            java.lang.String r20 = "(I)V"
            ie0.a.f(r14, r15, r16, r17, r18, r19, r20)
            r6.setVisibility(r2)
        Ldb:
            r5.setVisibility(r2)
            goto Lea
        Ldf:
            xq0.v9 r4 = xq0.v9.f426783e
            boolean r2 = r2.contains(r4)
            if (r2 == 0) goto Lea
            r0.G(r1, r3)
        Lea:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.x9.onBindViewHolder(androidx.recyclerview.widget.h3, int, java.util.List):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddf, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new fa(viewInflate);
    }

    public final void v(int i16, fa holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        hi3.o oVar = (hi3.o) ph5.n0.Y(this.f426836f, i16);
        if (oVar == null) {
            return;
        }
        int iX = x(i16);
        String str = oVar.f261957b;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        holder.f426361d = str;
        TextView textView = holder.f426363f;
        String str2 = oVar.f261958c;
        textView.setText(str2);
        String str3 = oVar.f261961f;
        boolean z16 = str3.length() > 0;
        MMRoundCornerImageView mMRoundCornerImageView = holder.f426362e;
        if (z16) {
            fj0.e.f229622b.c(str3, mMRoundCornerImageView, this.f426835e);
        } else {
            mMRoundCornerImageView.setImageBitmap(fv4.a.a(mMRoundCornerImageView.getContext().getResources(), R.raw.icons_filled_template_loading, 0.0f));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingImproveRecordMaasTemplateAdapter", "bindNormalTemplate onBindViewHolder >> " + i16 + ' ' + str3 + ", " + str2 + ' ' + holder.f426361d, null);
        holder.itemView.setOnClickListener(new w9(this, iX));
        G(iX, holder);
    }

    public abstract int w(int i16);

    public abstract int x(int i16);

    public abstract String y(int i16);
}
