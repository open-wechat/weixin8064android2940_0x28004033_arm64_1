package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import wq4.mj6;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorFinderDetailWidget;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveVisitorFinderDetailWidget extends FrameLayout {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f111189p = 0;

    /* renamed from: d, reason: collision with root package name */
    public final String f111190d;

    /* renamed from: e, reason: collision with root package name */
    public final View f111191e;

    /* renamed from: f, reason: collision with root package name */
    public final View f111192f;

    /* renamed from: g, reason: collision with root package name */
    public final LinearLayout f111193g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f111194h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f111195i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f111196m;

    /* renamed from: n, reason: collision with root package name */
    public final LinearLayout f111197n;

    /* renamed from: o, reason: collision with root package name */
    public final List f111198o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVisitorFinderDetailWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f111190d = "FinderLiveVisitorFinderDetailWidget";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.e4p, this);
        this.f111191e = viewInflate;
        this.f111192f = viewInflate.findViewById(R.id.f42090tf0);
        this.f111193g = (LinearLayout) viewInflate.findViewById(R.id.u6d);
        this.f111194h = (TextView) viewInflate.findViewById(R.id.fuv);
        this.f111195i = (TextView) viewInflate.findViewById(R.id.f41001qj3);
        this.f111196m = (ImageView) viewInflate.findViewById(R.id.e_c);
        this.f111197n = (LinearLayout) viewInflate.findViewById(R.id.f39630qy);
        LinkedList linkedList = new LinkedList();
        this.f111198o = linkedList;
        linkedList.clear();
        linkedList.add(viewInflate.findViewById(R.id.h9p));
        linkedList.add(viewInflate.findViewById(R.id.h9q));
        linkedList.add(viewInflate.findViewById(R.id.h9r));
        linkedList.add(viewInflate.findViewById(R.id.h9s));
    }

    public static final void a(FinderLiveVisitorFinderDetailWidget finderLiveVisitorFinderDetailWidget, mj6 mj6Var, di5.l lVar, di5.a aVar) {
        FinderAuthInfo authInfo;
        finderLiveVisitorFinderDetailWidget.getClass();
        if (((FinderContact) mj6Var.getCustom(0)) == null) {
            finderLiveVisitorFinderDetailWidget.setVisibility(8);
            aVar.invoke();
            return;
        }
        View view = finderLiveVisitorFinderDetailWidget.f111192f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorFinderDetailWidget", "showItemWidget", "(Lcom/tencent/mm/protocal/protobuf/UserPreviewInfo;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorFinderDetailWidget", "showItemWidget", "(Lcom/tencent/mm/protocal/protobuf/UserPreviewInfo;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        finderLiveVisitorFinderDetailWidget.f111193g.setVisibility(0);
        FinderContact finderContact = (FinderContact) mj6Var.getCustom(0);
        finderLiveVisitorFinderDetailWidget.f111194h.setText(finderContact != null ? finderContact.getNickname() : null);
        FinderContact finderContact2 = (FinderContact) mj6Var.getCustom(0);
        finderLiveVisitorFinderDetailWidget.f111195i.setText((finderContact2 == null || (authInfo = finderContact2.getAuthInfo()) == null) ? null : authInfo.getAuthProfession());
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.g1 g1Var = b32.g1.f11555a;
        ImageView finderAuthIcon = finderLiveVisitorFinderDetailWidget.f111196m;
        kotlin.jvm.internal.o.f(finderAuthIcon, "finderAuthIcon");
        FinderContact finderContact3 = (FinderContact) mj6Var.getCustom(0);
        g1Var.b(finderAuthIcon, finderContact3 != null ? finderContact3.getAuthInfo() : null, 1);
        List<ImageView> list = finderLiveVisitorFinderDetailWidget.f111198o;
        for (ImageView imageView : list) {
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
        int size = mj6Var.getList(2).size();
        LinearLayout linearLayout = finderLiveVisitorFinderDetailWidget.f111197n;
        if (size > 0) {
            linearLayout.setVisibility(0);
            for (int i16 = 0; i16 < size; i16++) {
                LinkedList linkedList = (LinkedList) list;
                if (i16 >= linkedList.size()) {
                    break;
                }
                ImageView imageView2 = (ImageView) linkedList.get(i16);
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                com.tencent.mm.plugin.finder.assist.i8.f96776a.d(mj6Var.getList(2).get(i16), imageView2);
            }
        } else {
            linearLayout.setVisibility(8);
        }
        FinderContact finderContact4 = (FinderContact) mj6Var.getCustom(0);
        lVar.invoke(finderContact4 != null ? finderContact4.getUsername() : null);
    }
}
