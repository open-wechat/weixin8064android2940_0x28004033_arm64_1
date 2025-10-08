package com.tencent.mm.plugin.finder.view.notice;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.wj;
import di5.a;
import di5.p;
import gl.d4;
import j42.n;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import ko2.g0;
import ko2.m0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;
import org.chromium.base.BaseSwitches;
import s65.x;
import wq4.rv1;
import wq4.xu4;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u00010B\u001d\b\u0007\u0012\u0006\u0010@\u001a\u00020?\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010A\u00a2\u0006\u0004\bC\u0010DJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tR$\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006\u00a2\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006\u00a2\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010&\u001a\u00020\u00188\u0006\u00a2\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u001cR6\u0010/\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020(\u0018\u00010'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u0010>\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=\u00a8\u0006E"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/notice/NoticeStatusView;", "Landroid/widget/RelativeLayout;", "", "getLayoutId", "getBgRes", "getNormalTextColorRes", "getGreyTextColorRes", "", "getPayText", "Lkotlin/Function0;", "Lwq4/rv1;", "getNoticeFuncRef", "<set-?>", "f", "Ljava/lang/String;", "getUsername", "()Ljava/lang/String;", d4.COL_USERNAME, "Landroid/view/View;", "i", "Landroid/view/View;", "getBgView", "()Landroid/view/View;", "bgView", "Landroid/widget/TextView;", "n", "Landroid/widget/TextView;", "getTvPrice", "()Landroid/widget/TextView;", "tvPrice", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "o", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "getIvTicket", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "ivTicket", "p", "getTvBigText", "tvBigText", "Lkotlin/Function2;", "Loh5/f0;", "t", "Ldi5/p;", "getProgressDoneAndNextAction", "()Ldi5/p;", "setProgressDoneAndNextAction", "(Ldi5/p;)V", "progressDoneAndNextAction", "Lko2/g0;", "u", "Lko2/g0;", "getGoToMemberStyle", "()Lko2/g0;", "setGoToMemberStyle", "(Lko2/g0;)V", "goToMemberStyle", BaseSwitches.V, "Ldi5/a;", "getSetInterceptGoToMemberAgent", "()Ldi5/a;", "setSetInterceptGoToMemberAgent", "(Ldi5/a;)V", "setInterceptGoToMemberAgent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public class NoticeStatusView extends RelativeLayout {

    /* renamed from: w */
    public static final /* synthetic */ int f124694w = 0;

    /* renamed from: d */
    public int f124695d;

    /* renamed from: e */
    public a f124696e;

    /* renamed from: f, reason: from kotlin metadata */
    public String gl.d4.COL_USERNAME java.lang.String;

    /* renamed from: g */
    public final x0 f124698g;

    /* renamed from: h */
    public final ViewGroup f124699h;

    /* renamed from: i, reason: from kotlin metadata */
    public final View bgView;

    /* renamed from: m */
    public final WeImageView f124701m;

    /* renamed from: n, reason: from kotlin metadata */
    public final TextView tvPrice;

    /* renamed from: o, reason: from kotlin metadata */
    public final WeImageView ivTicket;

    /* renamed from: p, reason: from kotlin metadata */
    public final TextView tvBigText;

    /* renamed from: q */
    public final TextView f124705q;

    /* renamed from: r */
    public final View f124706r;

    /* renamed from: s */
    public final View f124707s;

    /* renamed from: t, reason: from kotlin metadata */
    public p progressDoneAndNextAction;

    /* renamed from: u, reason: from kotlin metadata */
    public g0 goToMemberStyle;

    /* renamed from: v */
    public a setInterceptGoToMemberAgent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.gl.d4.COL_USERNAME java.lang.String = "";
        this.f124698g = y0.b();
        this.goToMemberStyle = g0.f292626d;
        View viewInflate = View.inflate(context, getLayoutId(), this);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f124699h = viewGroup;
        View viewFindViewById = viewGroup.findViewById(R.id.ihu);
        o.f(viewFindViewById, "findViewById(...)");
        this.bgView = viewFindViewById;
        View viewFindViewById2 = viewGroup.findViewById(R.id.hof);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f124701m = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = viewGroup.findViewById(R.id.op4);
        o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.tvPrice = textView;
        View viewFindViewById4 = viewGroup.findViewById(R.id.ho4);
        o.f(viewFindViewById4, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById4;
        this.ivTicket = weImageView;
        View viewFindViewById5 = viewGroup.findViewById(R.id.ol5);
        o.f(viewFindViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById5;
        this.tvBigText = textView2;
        View viewFindViewById6 = viewGroup.findViewById(R.id.opw);
        o.f(viewFindViewById6, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById6;
        this.f124705q = textView3;
        View viewFindViewById7 = viewGroup.findViewById(R.id.ij0);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f124706r = viewFindViewById7;
        View viewFindViewById8 = viewGroup.findViewById(R.id.ii4);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f124707s = viewFindViewById8;
        viewFindViewById.setBackground(getResources().getDrawable(getBgRes()));
        textView.setTextColor(getResources().getColor(getNormalTextColorRes()));
        weImageView.setIconColor(getResources().getColor(getNormalTextColorRes()));
        textView2.setTextColor(getResources().getColor(getNormalTextColorRes()));
        textView3.setTextColor(getResources().getColor(getNormalTextColorRes()));
        oj.o0(textView.getPaint(), 0.8f);
        oj.o0(textView2.getPaint(), 0.8f);
        oj.o0(textView3.getPaint(), 0.8f);
        n.b(textView, true);
    }

    public static /* synthetic */ void g(NoticeStatusView noticeStatusView, String str, boolean z16, a aVar, int i16, Object obj) throws Resources.NotFoundException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: render");
        }
        if ((i16 & 1) != 0) {
            str = null;
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        noticeStatusView.f(str, z16, aVar);
    }

    public final Object a(int i16, Continuation continuation) {
        rv1 rv1Var;
        Object objB;
        this.f124695d = i16;
        a aVar = this.f124696e;
        return (aVar == null || (rv1Var = (rv1) aVar.invoke()) == null || (objB = b(rv1Var, continuation)) != uh5.a.f373049d) ? f0.f319900a : objB;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(wq4.rv1 r10, kotlin.coroutines.Continuation r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.notice.NoticeStatusView.b(wq4.rv1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(android.content.Context r22, wq4.rv1 r23, kotlin.coroutines.Continuation r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.notice.NoticeStatusView.c(android.content.Context, wq4.rv1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(android.content.Context r19, wq4.rv1 r20, kotlin.coroutines.Continuation r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.notice.NoticeStatusView.d(android.content.Context, wq4.rv1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(android.content.Context r7, wq4.rv1 r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof ko2.k0
            if (r0 == 0) goto L13
            r0 = r9
            ko2.k0 r0 = (ko2.k0) r0
            int r1 = r0.f292665h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f292665h = r1
            goto L18
        L13:
            ko2.k0 r0 = new ko2.k0
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f292663f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f292665h
            r3 = 4
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 != r5) goto L32
            java.lang.Object r7 = r0.f292662e
            r8 = r7
            wq4.rv1 r8 = (wq4.rv1) r8
            java.lang.Object r7 = r0.f292661d
            android.content.Context r7 = (android.content.Context) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L64
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Class<pp2.f5> r9 = pp2.f5.class
            bv4.m r9 = bv4.n0.c(r9)
            pp2.f5 r9 = (pp2.f5) r9
            r2 = 10
            com.tencent.mm.protobuf.f r2 = r8.getCustom(r2)
            wq4.xu4 r2 = (wq4.xu4) r2
            if (r2 == 0) goto L54
            com.tencent.mm.protobuf.g r2 = r2.getByteString(r3)
            goto L55
        L54:
            r2 = r4
        L55:
            r0.f292661d = r7
            r0.f292662e = r8
            r0.f292665h = r5
            dz0.w6 r9 = (dz0.w6) r9
            java.lang.Object r9 = r9.de(r7, r2, r5, r0)
            if (r9 != r1) goto L64
            return r1
        L64:
            wq4.z05 r9 = (wq4.z05) r9
            if (r9 != 0) goto L9f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "#getProduct product is null noticeId="
            r0.<init>(r1)
            java.lang.String r1 = r8.getString(r3)
            r0.append(r1)
            java.lang.String r1 = " introduction="
            r0.append(r1)
            r1 = 3
            java.lang.String r8 = r8.getString(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            java.lang.String r0 = "NoticeStatusView"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r4)
            android.content.res.Resources r8 = r7.getResources()
            r0 = 2131763301(0x7f102065, float:1.9157703E38)
            java.lang.String r8 = r8.getString(r0)
            r0 = 0
            android.widget.Toast r7 = tw4.u7.makeText(r7, r8, r0)
            r7.show()
        L9f:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.notice.NoticeStatusView.e(android.content.Context, wq4.rv1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void f(String str, boolean z16, a getNoticeInfo) throws Resources.NotFoundException {
        o.g(getNoticeInfo, "getNoticeInfo");
        this.f124699h.setMinimumHeight(z16 ? x.a(getContext(), 22.0f) : x.a(getContext(), 32.0f));
        View view = this.f124707s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iB = is4.a.b(getContext(), 2);
        View view2 = this.f124706r;
        wj.d(view2, iB);
        this.gl.d4.COL_USERNAME java.lang.String = str == null ? "" : str;
        this.f124696e = getNoticeInfo;
        boolean z17 = ((rv1) getNoticeInfo.invoke()).getInteger(9) == 1;
        boolean z18 = ((rv1) getNoticeInfo.invoke()).getInteger(1) == 0;
        xu4 xu4Var = (xu4) ((rv1) getNoticeInfo.invoke()).getCustom(10);
        boolean z19 = xu4Var != null && xu4Var.getBoolean(0);
        xu4 xu4Var2 = (xu4) ((rv1) getNoticeInfo.invoke()).getCustom(10);
        int integer = xu4Var2 != null ? xu4Var2.getInteger(1) : 0;
        xu4 xu4Var3 = (xu4) ((rv1) getNoticeInfo.invoke()).getCustom(10);
        boolean z26 = xu4Var3 != null ? xu4Var3.getBoolean(2) : false;
        Drawable drawable = getResources().getDrawable(getBgRes());
        View view3 = this.bgView;
        view3.setBackground(drawable);
        int color = getResources().getColor(getNormalTextColorRes());
        WeImageView weImageView = this.ivTicket;
        weImageView.setIconColor(color);
        int color2 = getResources().getColor(getNormalTextColorRes());
        TextView textView = this.tvBigText;
        textView.setTextColor(color2);
        WeImageView weImageView2 = this.f124701m;
        TextView textView2 = this.f124705q;
        TextView textView3 = this.tvPrice;
        if (!z19 || integer == 0) {
            if (z18) {
                if (z17) {
                    weImageView2.setVisibility(8);
                    textView3.setVisibility(8);
                    weImageView.setVisibility(8);
                    textView.setVisibility(0);
                    textView2.setVisibility(8);
                    View view4 = this.f124706r;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    textView.setText(getResources().getString(R.string.cs_));
                } else {
                    weImageView2.setVisibility(8);
                    textView3.setVisibility(8);
                    weImageView.setVisibility(0);
                    textView.setVisibility(0);
                    textView2.setVisibility(8);
                    View view5 = this.f124706r;
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    textView.setText(getResources().getString(R.string.cs7));
                }
            } else if (z17) {
                weImageView2.setVisibility(8);
                textView3.setVisibility(8);
                weImageView.setVisibility(8);
                textView.setVisibility(0);
                textView2.setVisibility(8);
                View view6 = this.f124706r;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView.setText(getResources().getString(R.string.dh8));
            } else {
                weImageView2.setVisibility(8);
                textView3.setVisibility(8);
                weImageView.setVisibility(8);
                textView.setVisibility(0);
                textView2.setVisibility(8);
                View view7 = this.f124706r;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view7, arrayList5.toArray(), "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (this.goToMemberStyle == g0.f292627e) {
                    textView.setText(getResources().getString(R.string.eym));
                } else {
                    if (md2.o.b((rv1) getNoticeInfo.invoke(), str != null ? str : "")) {
                        textView.setText(getResources().getString(R.string.h91));
                    } else {
                        textView.setText(getResources().getString(R.string.eym));
                    }
                }
            }
        } else if (z26) {
            if (z17) {
                weImageView2.setVisibility(8);
                textView3.setVisibility(8);
                weImageView.setVisibility(8);
                textView.setVisibility(0);
                textView2.setVisibility(8);
                View view8 = this.f124706r;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(view8, arrayList6.toArray(), "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView.setText(getResources().getString(R.string.cs_));
            } else {
                weImageView2.setVisibility(8);
                textView3.setVisibility(8);
                weImageView.setVisibility(0);
                textView.setVisibility(0);
                textView2.setVisibility(8);
                View view9 = this.f124706r;
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(view9, arrayList7.toArray(), "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view9.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view9, "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView.setText(getResources().getString(R.string.cs8));
                view3.setBackground(getResources().getDrawable(R.drawable.a6j));
                weImageView.setIconColor(getResources().getColor(getGreyTextColorRes()));
                textView.setTextColor(getResources().getColor(getGreyTextColorRes()));
            }
        } else if (z17) {
            weImageView2.setVisibility(0);
            textView3.setVisibility(0);
            weImageView.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(0);
            View view10 = this.f124706r;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(view10, arrayList8.toArray(), "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (z16) {
                textView3.setText(integer + ' ' + getResources().getString(R.string.eyi));
                weImageView.setVisibility(8);
                textView2.setVisibility(8);
                View view11 = this.f124707s;
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(8);
                Collections.reverse(arrayList9);
                ie0.a.d(view11, arrayList9.toArray(), "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view11.setVisibility(((Integer) arrayList9.get(0)).intValue());
                ie0.a.f(view11, "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                wj.d(view2, 0);
            } else {
                textView3.setText(String.valueOf(integer));
                textView2.setText(getResources().getString(R.string.eyi));
            }
        } else {
            weImageView2.setVisibility(0);
            textView3.setVisibility(0);
            weImageView.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(0);
            View view12 = this.f124706r;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(view12, arrayList10.toArray(), "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view12.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view12, "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (z16) {
                textView3.setText(integer + ' ' + getResources().getString(R.string.eym));
                weImageView.setVisibility(8);
                textView2.setVisibility(8);
                View view13 = this.f124707s;
                ArrayList arrayList11 = new ArrayList();
                arrayList11.add(8);
                Collections.reverse(arrayList11);
                ie0.a.d(view13, arrayList11.toArray(), "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view13.setVisibility(((Integer) arrayList11.get(0)).intValue());
                ie0.a.f(view13, "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView", "render", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                wj.d(view2, 0);
            } else {
                textView3.setText(String.valueOf(integer));
                textView2.setText(getPayText());
            }
        }
        view2.requestLayout();
        setOnClickListener(new m0(this, getNoticeInfo));
    }

    public int getBgRes() {
        return R.drawable.a6g;
    }

    public final View getBgView() {
        return this.bgView;
    }

    public final g0 getGoToMemberStyle() {
        return this.goToMemberStyle;
    }

    public int getGreyTextColorRes() {
        return R.color.FG_2;
    }

    public final WeImageView getIvTicket() {
        return this.ivTicket;
    }

    public int getLayoutId() {
        return R.layout.aw6;
    }

    public int getNormalTextColorRes() {
        return R.color.mc;
    }

    /* renamed from: getNoticeFuncRef, reason: from getter */
    public final a getF124696e() {
        return this.f124696e;
    }

    public String getPayText() throws Resources.NotFoundException {
        String string = getResources().getString(R.string.eyn);
        o.f(string, "getString(...)");
        return string;
    }

    public final p getProgressDoneAndNextAction() {
        return this.progressDoneAndNextAction;
    }

    public final a getSetInterceptGoToMemberAgent() {
        return this.setInterceptGoToMemberAgent;
    }

    public final TextView getTvBigText() {
        return this.tvBigText;
    }

    public final TextView getTvPrice() {
        return this.tvPrice;
    }

    /* renamed from: getUsername, reason: from getter */
    public final String getGl.d4.COL_USERNAME java.lang.String() {
        return this.gl.d4.COL_USERNAME java.lang.String;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(android.content.Context r26, kotlin.coroutines.Continuation r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.notice.NoticeStatusView.h(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setGoToMemberStyle(g0 g0Var) {
        o.g(g0Var, "<set-?>");
        this.goToMemberStyle = g0Var;
    }

    public final void setProgressDoneAndNextAction(p pVar) {
        this.progressDoneAndNextAction = pVar;
    }

    public final void setSetInterceptGoToMemberAgent(a aVar) {
        this.setInterceptGoToMemberAgent = aVar;
    }
}
