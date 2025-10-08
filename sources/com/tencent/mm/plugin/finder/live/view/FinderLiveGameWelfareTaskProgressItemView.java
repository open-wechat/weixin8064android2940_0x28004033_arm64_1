package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.progress.RoundProgressBtn;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveGameWelfareTaskProgressItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FinderLiveGameWelfareTaskProgressItemView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final RelativeLayout f109554d;

    /* renamed from: e, reason: collision with root package name */
    public final RoundProgressBtn f109555e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f109556f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f109557g;

    public /* synthetic */ FinderLiveGameWelfareTaskProgressItemView(Context context, AttributeSet attributeSet, int i16, kotlin.jvm.internal.i iVar) {
        this(context, (i16 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(wq4.sy2 r10) {
        /*
            r9 = this;
            java.lang.String r0 = "task"
            kotlin.jvm.internal.o.g(r10, r0)
            r0 = 0
            com.tencent.mm.protobuf.f r1 = r10.getCustom(r0)
            wq4.oy2 r1 = (wq4.oy2) r1
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L16
            java.lang.String r1 = r1.getString(r3)
            goto L17
        L16:
            r1 = r2
        L17:
            if (r1 == 0) goto L22
            int r1 = r1.length()
            if (r1 != 0) goto L20
            goto L22
        L20:
            r1 = r0
            goto L23
        L22:
            r1 = r3
        L23:
            android.widget.ImageView r4 = r9.f109556f
            r5 = 2
            if (r1 != 0) goto L5f
            com.tencent.mm.protobuf.f r1 = r10.getCustom(r0)
            wq4.oy2 r1 = (wq4.oy2) r1
            if (r1 == 0) goto L38
            boolean r1 = r1.getBoolean(r5)
            if (r1 != r3) goto L38
            r1 = r3
            goto L39
        L38:
            r1 = r0
        L39:
            if (r1 == 0) goto L3c
            goto L5f
        L3c:
            oe2.p1 r1 = oe2.p1.f319052a
            fj0.d r6 = r1.e()
            oe2.w r7 = new oe2.w
            com.tencent.mm.protobuf.f r8 = r10.getCustom(r0)
            wq4.oy2 r8 = (wq4.oy2) r8
            if (r8 == 0) goto L51
            java.lang.String r8 = r8.getString(r3)
            goto L52
        L51:
            r8 = r2
        L52:
            r7.<init>(r8, r2, r5, r2)
            oe2.o1 r8 = oe2.o1.f319037s
            ij0.i r1 = r1.h(r8)
            r6.c(r7, r4, r1)
            goto L65
        L5f:
            r1 = 2131234027(0x7f080ceb, float:1.8084208E38)
            r4.setImageResource(r1)
        L65:
            boolean r1 = r10.getBoolean(r3)
            com.tencent.mm.ui.widget.progress.RoundProgressBtn r4 = r9.f109555e
            if (r1 == 0) goto L96
            r4.setVisibility(r0)
            r1 = 3
            java.lang.String r6 = r10.getString(r1)
            if (r6 == 0) goto L80
            int r6 = r6.length()
            if (r6 != 0) goto L7e
            goto L80
        L7e:
            r6 = r0
            goto L81
        L80:
            r6 = r3
        L81:
            if (r6 != 0) goto L8e
            java.lang.String r1 = r10.getString(r1)
            int r1 = android.graphics.Color.parseColor(r1)
            r4.setProgressColor(r1)
        L8e:
            int r1 = r10.getInteger(r5)
            r4.setProgress(r1)
            goto L9b
        L96:
            r1 = 8
            r4.setVisibility(r1)
        L9b:
            android.widget.RelativeLayout r1 = r9.f109554d
            r1.setVisibility(r0)
            r1 = 4
            java.lang.String r10 = r10.getString(r1)
            java.lang.String r1 = ""
            if (r10 != 0) goto Laa
            r10 = r1
        Laa:
            java.lang.String r4 = "#getLicenseText wording="
            java.lang.String r4 = r4.concat(r10)
            java.lang.String r5 = "FinderLiveGameWelfareTaskProgressItemView"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r4, r2)
            int r2 = r10.length()
            if (r2 != 0) goto Lbc
            goto Lbd
        Lbc:
            r3 = r0
        Lbd:
            if (r3 == 0) goto Lc5
            android.text.SpannableString r10 = new android.text.SpannableString
            r10.<init>(r1)
            goto Ld3
        Lc5:
            com.tencent.mm.plugin.finder.live.view.b7 r1 = new com.tencent.mm.plugin.finder.live.view.b7
            r1.<init>(r9)
            java.lang.CharSequence r10 = bd1.d.a(r10, r0, r1)
            java.lang.String r0 = "fromHtmlToSpanned(...)"
            kotlin.jvm.internal.o.f(r10, r0)
        Ld3:
            android.widget.TextView r0 = r9.f109557g
            r0.setText(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveGameWelfareTaskProgressItemView.a(wq4.sy2):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveGameWelfareTaskProgressItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = View.inflate(context, R.layout.arc, this);
        View viewFindViewById = viewInflate.findViewById(R.id.gp5);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109554d = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.f41630gp4);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f109555e = (RoundProgressBtn) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.f41629gp3);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f109556f = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.gp6);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f109557g = (TextView) viewFindViewById4;
    }
}
