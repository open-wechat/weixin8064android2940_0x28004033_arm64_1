package gq;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class i1 extends r0 {

    /* renamed from: f */
    public final dq.h f255212f;

    /* renamed from: g */
    public final TextView f255213g;

    /* renamed from: h */
    public final View f255214h;

    /* renamed from: i */
    public final View f255215i;

    /* renamed from: m */
    public final TextView f255216m;

    /* renamed from: n */
    public final ImageView f255217n;

    /* renamed from: o */
    public final View f255218o;

    /* renamed from: p */
    public final WeImageView f255219p;

    /* renamed from: q */
    public final ImageView f255220q;

    /* renamed from: r */
    public final int f255221r;

    /* renamed from: s */
    public zv4 f255222s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(View itemView, j0 j0Var, dq.h hVar) {
        super(itemView, j0Var);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f255212f = hVar;
        View viewFindViewById = itemView.findViewById(R.id.dd3);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f255213g = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.dd0);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f255214h = viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.plm);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f255215i = viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.dcz);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f255216m = (TextView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.dd1);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f255217n = (ImageView) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.dd2);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f255218o = viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.lr7);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f255219p = (WeImageView) viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(R.id.lo9);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f255220q = (ImageView) viewFindViewById8;
        this.f255221r = is4.a.b(itemView.getContext(), 12);
        itemView.setOnClickListener(null);
        viewFindViewById2.setOnClickListener(new f1(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x007d  */
    @Override // gq.r0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(dq.u0 r20) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gq.i1.h(dq.u0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean i() {
        /*
            r4 = this;
            wq4.zv4 r0 = r4.f255222s
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Lc
            int r3 = r0.f416409d
            if (r3 != 0) goto Lc
            r3 = r1
            goto Ld
        Lc:
            r3 = r2
        Ld:
            if (r3 != 0) goto L56
            if (r0 == 0) goto L22
            java.lang.String r0 = r0.f416415m
            if (r0 == 0) goto L22
            int r0 = r0.length()
            if (r0 <= 0) goto L1d
            r0 = r1
            goto L1e
        L1d:
            r0 = r2
        L1e:
            if (r0 != r1) goto L22
            r0 = r1
            goto L23
        L22:
            r0 = r2
        L23:
            if (r0 == 0) goto L56
            wq4.zv4 r0 = r4.f255222s
            if (r0 == 0) goto L3a
            java.lang.String r0 = r0.f416412g
            if (r0 == 0) goto L3a
            int r0 = r0.length()
            if (r0 <= 0) goto L35
            r0 = r1
            goto L36
        L35:
            r0 = r2
        L36:
            if (r0 != r1) goto L3a
            r0 = r1
            goto L3b
        L3a:
            r0 = r2
        L3b:
            if (r0 == 0) goto L56
            wq4.zv4 r0 = r4.f255222s
            if (r0 == 0) goto L52
            java.lang.String r0 = r0.f416414i
            if (r0 == 0) goto L52
            int r0 = r0.length()
            if (r0 <= 0) goto L4d
            r0 = r1
            goto L4e
        L4d:
            r0 = r2
        L4e:
            if (r0 != r1) goto L52
            r0 = r1
            goto L53
        L52:
            r0 = r2
        L53:
            if (r0 == 0) goto L56
            goto L57
        L56:
            r1 = r2
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gq.i1.i():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean j() {
        /*
            r4 = this;
            wq4.zv4 r0 = r4.f255222s
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Lc
            int r3 = r0.f416409d
            if (r3 != 0) goto Lc
            r3 = r1
            goto Ld
        Lc:
            r3 = r2
        Ld:
            if (r3 != 0) goto L3e
            if (r0 == 0) goto L22
            java.lang.String r0 = r0.f416410e
            if (r0 == 0) goto L22
            int r0 = r0.length()
            if (r0 <= 0) goto L1d
            r0 = r1
            goto L1e
        L1d:
            r0 = r2
        L1e:
            if (r0 != r1) goto L22
            r0 = r1
            goto L23
        L22:
            r0 = r2
        L23:
            if (r0 == 0) goto L3e
            wq4.zv4 r0 = r4.f255222s
            if (r0 == 0) goto L3a
            java.lang.String r0 = r0.f416411f
            if (r0 == 0) goto L3a
            int r0 = r0.length()
            if (r0 <= 0) goto L35
            r0 = r1
            goto L36
        L35:
            r0 = r2
        L36:
            if (r0 != r1) goto L3a
            r0 = r1
            goto L3b
        L3a:
            r0 = r2
        L3b:
            if (r0 == 0) goto L3e
            goto L3f
        L3e:
            r1 = r2
        L3f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gq.i1.j():boolean");
    }

    public final void k() {
        dq.r rVar;
        boolean zQ = a3.q();
        ImageView imageView = this.f255220q;
        WeImageView weImageView = this.f255219p;
        TextView textView = this.f255216m;
        ImageView imageView2 = this.f255217n;
        if (zQ) {
            if (j() || i()) {
                zv4 zv4Var = this.f255222s;
                if (zv4Var != null) {
                    String str = zv4Var.f416412g;
                    boolean z16 = str != null && str.length() > 0;
                    textView.setVisibility(0);
                    imageView.setVisibility(textView.getVisibility());
                    textView.setText(z16 ? zv4Var.f416415m : zv4Var.f416410e);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(zv4Var.f416410e);
                    View view = this.f255214h;
                    sb6.append(view.getContext().getString(R.string.bur));
                    view.setContentDescription(sb6.toString());
                    StringBuilder sb7 = new StringBuilder();
                    TextView textView2 = this.f255213g;
                    sb7.append(textView2.getContext().getString(R.string.by3));
                    dq.i0 i0Var = (dq.i0) this.f255256e;
                    sb7.append((i0Var == null || (rVar = i0Var.f215361b) == null) ? null : rVar.e());
                    textView2.setContentDescription(sb7.toString());
                    imageView2.setVisibility(0);
                    imageView2.setImageDrawable(null);
                    vu0.a aVarB = vu0.a.b();
                    String str2 = z16 ? zv4Var.f416414i : zv4Var.f416411f;
                    wu0.f fVar = new wu0.f();
                    fVar.f417280a = true;
                    fVar.f417281b = true;
                    fVar.f417299t = true;
                    aVarB.h(str2, imageView2, fVar.a());
                    dq.i0 i0Var2 = (dq.i0) this.f255256e;
                    if (i0Var2 != null && i0Var2.f215363d) {
                        View view2 = this.f255218o;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/emoji/panel/adapter/TitlePanelViewHolder", "updateDesignerInfoView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/emoji/panel/adapter/TitlePanelViewHolder", "updateDesignerInfoView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    } else {
                        View view3 = this.f255218o;
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/emoji/panel/adapter/TitlePanelViewHolder", "updateDesignerInfoView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/emoji/panel/adapter/TitlePanelViewHolder", "updateDesignerInfoView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    if (z16) {
                        weImageView.setVisibility(0);
                        return;
                    } else {
                        weImageView.setVisibility(8);
                        return;
                    }
                }
                return;
            }
        }
        imageView2.setImageDrawable(null);
        imageView2.setVisibility(8);
        textView.setVisibility(8);
        View view4 = this.f255218o;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/emoji/panel/adapter/TitlePanelViewHolder", "updateDesignerInfoView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/emoji/panel/adapter/TitlePanelViewHolder", "updateDesignerInfoView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        weImageView.setVisibility(8);
        imageView.setVisibility(8);
    }
}
