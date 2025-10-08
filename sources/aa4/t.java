package aa4;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryCommentFloatDialog;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMActivity f2118d;

    /* renamed from: e */
    public final /* synthetic */ TopStoryCommentFloatDialog f2119e;

    public t(TopStoryCommentFloatDialog topStoryCommentFloatDialog, MMActivity mMActivity) {
        this.f2119e = topStoryCommentFloatDialog;
        this.f2118d = mMActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x008a  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r13) {
        /*
            r12 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/topstory/ui/widget/TopStoryCommentFloatDialog$2"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r13)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r12
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            long r0 = java.lang.System.currentTimeMillis()
            com.tencent.mm.plugin.topstory.ui.widget.TopStoryCommentFloatDialog r13 = r12.f2119e
            long r2 = r13.f165288o
            long r0 = r0 - r2
            r2 = 500(0x1f4, double:2.47E-321)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            java.lang.String r1 = "(Landroid/view/View;)V"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "android/view/View$OnClickListener"
            java.lang.String r4 = "com/tencent/mm/plugin/topstory/ui/widget/TopStoryCommentFloatDialog$2"
            if (r0 >= 0) goto L38
            ie0.a.h(r12, r4, r3, r2, r1)
            return
        L38:
            long r5 = java.lang.System.currentTimeMillis()
            r13.f165288o = r5
            com.tencent.mm.plugin.sns.ui.SnsEditText r0 = r13.f165283g
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            int r5 = r0.length()
            r6 = 200(0xc8, float:2.8E-43)
            if (r5 <= r6) goto L54
            ie0.a.h(r12, r4, r3, r2, r1)
            return
        L54:
            int r5 = r0.length()
            if (r5 <= 0) goto Ldf
            java.lang.String r5 = r0.trim()
            int r5 = r5.length()
            if (r5 > 0) goto L66
            goto Ldf
        L66:
            r13.getClass()
            rg0.a0 r5 = rg0.j1.p()
            vg0.b r5 = r5.a()
            vg0.c r5 = (vg0.c) r5
            boolean r5 = r5.a()
            r6 = 1
            r7 = 4
            r8 = 0
            r9 = 6
            if (r5 == 0) goto L8c
            com.tencent.mm.modelbase.s1 r5 = rg0.j1.d()
            int r5 = r5.o()
            if (r5 == r7) goto L9b
            if (r5 != r9) goto L8a
            goto L9b
        L8a:
            r6 = r8
            goto L9b
        L8c:
            android.content.Context r5 = com.tencent.mm.sdk.platformtools.a3.f181960a
            boolean r5 = com.tencent.mm.sdk.platformtools.w4.s(r5)
            if (r5 == 0) goto L96
            r5 = r9
            goto L97
        L96:
            r5 = r8
        L97:
            if (r5 == r7) goto L9b
            if (r5 != r9) goto L8a
        L9b:
            if (r6 != 0) goto Laf
            r13 = 2131756209(0x7f1004b1, float:1.914332E38)
            com.tencent.mm.ui.MMActivity r0 = r12.f2118d
            java.lang.String r13 = r0.getString(r13)
            java.lang.String r5 = ""
            tw4.e1.r(r0, r13, r5)
            ie0.a.h(r12, r4, r3, r2, r1)
            return
        Laf:
            com.tencent.mm.ui.MMActivity r6 = r12.f2118d
            java.lang.String r7 = ""
            r5 = 2131756287(0x7f1004ff, float:1.9143477E38)
            java.lang.String r8 = r6.getString(r5)
            r9 = 1
            r10 = 0
            r11 = 0
            com.tencent.mm.ui.widget.dialog.r3 r5 = tw4.e1.P(r6, r7, r8, r9, r10, r11)
            r13.f165286m = r5
            k94.f r5 = new k94.f
            k94.f r13 = r13.f165289p
            r5.<init>(r13)
            com.tencent.mm.modelbase.o r13 = r5.f287853e
            com.tencent.mm.modelbase.m r13 = r13.f66620a
            com.tencent.mm.protobuf.f r13 = r13.f66594a
            wq4.z96 r13 = (wq4.z96) r13
            r13.f415863f = r0
            com.tencent.mm.modelbase.s1 r13 = rg0.j1.d()
            r13.g(r5)
            ie0.a.h(r12, r4, r3, r2, r1)
            return
        Ldf:
            ie0.a.h(r12, r4, r3, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: aa4.t.onClick(android.view.View):void");
    }
}
