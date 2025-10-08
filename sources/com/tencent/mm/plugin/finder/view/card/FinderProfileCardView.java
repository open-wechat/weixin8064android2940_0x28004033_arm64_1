package com.tencent.mm.plugin.finder.view.card;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import b32.g1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.l;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pp2.f5;
import pp2.la;
import un2.a;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u00102\u001a\u000201\u0012\b\u00104\u001a\u0004\u0018\u000103\u00a2\u0006\u0004\b5\u00106B#\b\u0016\u0012\u0006\u00102\u001a\u000201\u0012\b\u00104\u001a\u0004\u0018\u000103\u0012\u0006\u00108\u001a\u000207\u00a2\u0006\u0004\b5\u00109J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001c\u001a\u00020\u00178\u0006\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001f\u001a\u00020\u00118\u0006\u00a2\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u0015R\u0017\u0010\"\u001a\u00020\u000b8\u0006\u00a2\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b!\u0010\u000fR\u0017\u0010%\u001a\u00020\u00118\u0006\u00a2\u0006\f\n\u0004\b#\u0010\u0013\u001a\u0004\b$\u0010\u0015R\u0017\u0010(\u001a\u00020\u000b8\u0006\u00a2\u0006\f\n\u0004\b&\u0010\r\u001a\u0004\b'\u0010\u000fR0\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/\u00a8\u0006:"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/card/FinderProfileCardView;", "Landroid/widget/FrameLayout;", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "Loh5/f0;", "setName", "Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;", "authInfo", "setAuth", MimeTypes.BASE_TYPE_TEXT, "setRightText", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "getAvatarIv", "()Landroid/widget/ImageView;", "avatarIv", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "getNameTv", "()Landroid/widget/TextView;", "nameTv", "Landroid/view/View;", "f", "Landroid/view/View;", "getAuthContainer", "()Landroid/view/View;", "authContainer", "g", "getAuthTv", "authTv", "h", "getAuthIv", "authIv", "i", "getRightTv", "rightTv", "m", "getArrowIv", "arrowIv", "Lkotlin/Function1;", "n", "Ldi5/l;", "getOnClick", "()Ldi5/l;", "setOnClick", "(Ldi5/l;)V", "onClick", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileCardView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final ImageView avatarIv;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final TextView nameTv;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final View authContainer;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final TextView authTv;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final ImageView authIv;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final TextView rightTv;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final ImageView arrowIv;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public l onClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfileCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View viewInflate = View.inflate(getContext(), R.layout.b6f, this);
        o.e(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        View viewFindViewById = frameLayout.findViewById(R.id.f41431fy0);
        o.f(viewFindViewById, "findViewById(...)");
        this.avatarIv = (ImageView) viewFindViewById;
        View viewFindViewById2 = frameLayout.findViewById(R.id.f41432fy1);
        o.f(viewFindViewById2, "findViewById(...)");
        this.nameTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = frameLayout.findViewById(R.id.fxx);
        o.f(viewFindViewById3, "findViewById(...)");
        this.authContainer = viewFindViewById3;
        View viewFindViewById4 = frameLayout.findViewById(R.id.fxz);
        o.f(viewFindViewById4, "findViewById(...)");
        this.authTv = (TextView) viewFindViewById4;
        View viewFindViewById5 = frameLayout.findViewById(R.id.fxy);
        o.f(viewFindViewById5, "findViewById(...)");
        this.authIv = (ImageView) viewFindViewById5;
        View viewFindViewById6 = frameLayout.findViewById(R.id.f41434fy3);
        o.f(viewFindViewById6, "findViewById(...)");
        this.rightTv = (TextView) viewFindViewById6;
        View viewFindViewById7 = frameLayout.findViewById(R.id.f41433fy2);
        o.f(viewFindViewById7, "findViewById(...)");
        this.arrowIv = (ImageView) viewFindViewById7;
        frameLayout.setOnClickListener(new a(this));
    }

    public final ImageView getArrowIv() {
        return this.arrowIv;
    }

    public final View getAuthContainer() {
        return this.authContainer;
    }

    public final ImageView getAuthIv() {
        return this.authIv;
    }

    public final TextView getAuthTv() {
        return this.authTv;
    }

    public final ImageView getAvatarIv() {
        return this.avatarIv;
    }

    public final TextView getNameTv() {
        return this.nameTv;
    }

    public final l getOnClick() {
        return this.onClick;
    }

    public final TextView getRightTv() {
        return this.rightTv;
    }

    public final void setAuth(FinderAuthInfo finderAuthInfo) {
        if (finderAuthInfo == null || finderAuthInfo.getAuthIconType() <= 0) {
            View view = this.authContainer;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/card/FinderProfileCardView", "setAuth", "(Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/view/card/FinderProfileCardView", "setAuth", "(Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.authContainer;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/card/FinderProfileCardView", "setAuth", "(Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/card/FinderProfileCardView", "setAuth", "(Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.authTv.setText(finderAuthInfo.getAuthProfession());
        ((f5) n0.c(f5.class)).getClass();
        la.a(g1.f11555a, this.authIv, finderAuthInfo, 0, 4, null);
    }

    public final void setName(String name) {
        o.g(name, "name");
        TextView textView = this.nameTv;
        oj.o0(textView.getPaint(), 0.8f);
        textView.setText(name);
    }

    public final void setOnClick(l lVar) {
        this.onClick = lVar;
    }

    public final void setRightText(String text) {
        o.g(text, "text");
        TextView textView = this.rightTv;
        textView.setVisibility(0);
        textView.setText(text);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfileCardView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View viewInflate = View.inflate(getContext(), R.layout.b6f, this);
        o.e(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        View viewFindViewById = frameLayout.findViewById(R.id.f41431fy0);
        o.f(viewFindViewById, "findViewById(...)");
        this.avatarIv = (ImageView) viewFindViewById;
        View viewFindViewById2 = frameLayout.findViewById(R.id.f41432fy1);
        o.f(viewFindViewById2, "findViewById(...)");
        this.nameTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = frameLayout.findViewById(R.id.fxx);
        o.f(viewFindViewById3, "findViewById(...)");
        this.authContainer = viewFindViewById3;
        View viewFindViewById4 = frameLayout.findViewById(R.id.fxz);
        o.f(viewFindViewById4, "findViewById(...)");
        this.authTv = (TextView) viewFindViewById4;
        View viewFindViewById5 = frameLayout.findViewById(R.id.fxy);
        o.f(viewFindViewById5, "findViewById(...)");
        this.authIv = (ImageView) viewFindViewById5;
        View viewFindViewById6 = frameLayout.findViewById(R.id.f41434fy3);
        o.f(viewFindViewById6, "findViewById(...)");
        this.rightTv = (TextView) viewFindViewById6;
        View viewFindViewById7 = frameLayout.findViewById(R.id.f41433fy2);
        o.f(viewFindViewById7, "findViewById(...)");
        this.arrowIv = (ImageView) viewFindViewById7;
        frameLayout.setOnClickListener(new a(this));
    }
}
