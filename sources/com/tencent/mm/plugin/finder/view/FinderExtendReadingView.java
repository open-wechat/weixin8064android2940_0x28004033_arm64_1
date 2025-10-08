package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\b\u00102\u001a\u0004\u0018\u000101\u00a2\u0006\u0004\b3\u00104B%\b\u0016\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\b\u00102\u001a\u0004\u0018\u000101\u0012\u0006\u00105\u001a\u00020\u001c\u00a2\u0006\u0004\b3\u00106J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003R.\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR.\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR.\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR.\u0010#\u001a\u0004\u0018\u00010\u001c2\b\u0010\t\u001a\u0004\u0018\u00010\u001c8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010'\u001a\u00020$8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010.\u001a\u00020$8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*\u00a8\u00067"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderExtendReadingView;", "Landroid/widget/LinearLayout;", "", "", "", "getDynamicParamsMap", "link", "Loh5/f0;", "setVerifyingState", "value", "h", "Ljava/lang/String;", "getTipsLink", "()Ljava/lang/String;", "setTipsLink", "(Ljava/lang/String;)V", "tipsLink", "i", "getTipsTitle", "setTipsTitle", "tipsTitle", "m", "getLink", "setLink", "n", "getTitle", "setTitle", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", "o", "Ljava/lang/Integer;", "getStyle", "()Ljava/lang/Integer;", "setStyle", "(Ljava/lang/Integer;)V", "style", "", "x", "Z", "isVerifyState", "()Z", "setVerifyState", "(Z)V", "y", "getHasSet", "setHasSet", "hasSet", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderExtendReadingView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public di5.a f123259d;

    /* renamed from: e, reason: collision with root package name */
    public di5.l f123260e;

    /* renamed from: f, reason: collision with root package name */
    public di5.r f123261f;

    /* renamed from: g, reason: collision with root package name */
    public String f123262g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public String tipsLink;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public String tipsTitle;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public String link;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public String title;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public Integer style;

    /* renamed from: p, reason: collision with root package name */
    public final View f123268p;

    /* renamed from: q, reason: collision with root package name */
    public final View f123269q;

    /* renamed from: r, reason: collision with root package name */
    public final View f123270r;

    /* renamed from: s, reason: collision with root package name */
    public final View f123271s;

    /* renamed from: t, reason: collision with root package name */
    public final View f123272t;

    /* renamed from: u, reason: collision with root package name */
    public final TextView f123273u;

    /* renamed from: v, reason: collision with root package name */
    public final TextView f123274v;

    /* renamed from: w, reason: collision with root package name */
    public final WeImageView f123275w;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public boolean isVerifyState;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public boolean hasSet;

    public FinderExtendReadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.style = 0;
        setOrientation(1);
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.agq, (ViewGroup) null);
        addView(viewInflate, new LinearLayout.LayoutParams(-1, -2));
        View viewFindViewById = viewInflate.findViewById(R.id.dlb);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123268p = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.dli);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f123269q = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.dl9);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f123270r = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.dld);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f123271s = viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.dle);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f123272t = viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.dlf);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f123273u = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.dlg);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f123274v = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.dlc);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f123275w = (WeImageView) viewFindViewById8;
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> getDynamicParamsMap() {
        String str;
        String sessionId;
        TextView textView = (TextView) findViewById(R.id.sug);
        int i16 = (textView == null || textView.getVisibility() != 0) ? 0 : 1;
        String str2 = "";
        if (i16 == 0 || (str = this.f123262g) == null) {
            str = "";
        }
        oh5.l[] lVarArr = new oh5.l[4];
        fk2.k2 k2Var = fk2.k2.f230402a;
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        if (finderFeedReportObject != null && (sessionId = finderFeedReportObject.getSessionId()) != null) {
            str2 = sessionId;
        }
        lVarArr[0] = new oh5.l("finder_post_sessionid", str2);
        FinderFeedReportObject finderFeedReportObject2 = fk2.k2.f230403b;
        lVarArr[1] = new oh5.l("enter_scene", Integer.valueOf(finderFeedReportObject2 != null ? finderFeedReportObject2.getEnterScene() : 0));
        lVarArr[2] = new oh5.l("reddot_showinfo_title", str);
        lVarArr[3] = new oh5.l("is_red_dot", Integer.valueOf(i16));
        return ph5.c1.k(lVarArr);
    }

    public final void b() {
        View view;
        j42.o0.e(this.f123268p, "link_or_product", 0, 0, false, true, null, new l8(this), 46, null);
        this.isVerifyState = false;
        this.hasSet = false;
        View view2 = this.f123268p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setOriginState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setOriginState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f123269q;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setOriginState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setOriginState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f123270r;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setOriginState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setOriginState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f123271s;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setOriginState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setOriginState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String str = this.tipsTitle;
        String str2 = this.tipsLink;
        Integer num = this.style;
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        View view6 = this.f123268p;
        if (zK0 || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            view = view6;
            View view7 = this.f123272t;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view7, arrayList5.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "updateVerifiedTips", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "updateVerifiedTips", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            if (view6.getVisibility() != 0) {
                View view8 = this.f123272t;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                view = view6;
                ie0.a.d(view8, arrayList6.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "updateVerifiedTips", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "updateVerifiedTips", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                view = view6;
                View view9 = this.f123272t;
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(0);
                Collections.reverse(arrayList7);
                ie0.a.d(view9, arrayList7.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "updateVerifiedTips", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view9.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view9, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "updateVerifiedTips", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            setTipsLink(str2);
            setTipsTitle(str);
            String string = getContext().getString(R.string.cua, str);
            TextView textView = this.f123273u;
            textView.setText(string);
            textView.setOnClickListener(new p8(this, str, str2, num, 0));
        }
        view.setOnClickListener(new m8(this));
    }

    public final boolean getHasSet() {
        return this.hasSet;
    }

    public final String getLink() {
        return this.link;
    }

    public final Integer getStyle() {
        return this.style;
    }

    public final String getTipsLink() {
        return this.tipsLink;
    }

    public final String getTipsTitle() {
        return this.tipsTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setHasSet(boolean z16) {
        this.hasSet = z16;
    }

    public final void setLink(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderExtendReadingView", "set link " + str, null);
        this.link = str;
    }

    public final void setStyle(Integer num) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderExtendReadingView", "set style " + num, null);
        this.style = num;
    }

    public final void setTipsLink(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderExtendReadingView", "set tipsLink " + str, null);
        this.tipsLink = str;
    }

    public final void setTipsTitle(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderExtendReadingView", "set tipsTitle " + str, null);
        this.tipsTitle = str;
    }

    public final void setTitle(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderExtendReadingView", "set title " + str, null);
        this.title = str;
    }

    public final void setVerifyState(boolean z16) {
        this.isVerifyState = z16;
    }

    public final void setVerifyingState(String link) {
        kotlin.jvm.internal.o.g(link, "link");
        this.isVerifyState = true;
        View view = this.f123268p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setVerifyingState", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setVerifyingState", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f123269q;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setVerifyingState", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setVerifyingState", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f123270r;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setVerifyingState", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setVerifyingState", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f123271s;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setVerifyingState", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setVerifyingState", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f123272t;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setVerifyingState", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setVerifyingState", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        setLink(link);
        this.f123269q.setOnClickListener(new o8(this, link));
    }

    public FinderExtendReadingView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.style = 0;
        setOrientation(1);
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.agq, (ViewGroup) null);
        addView(viewInflate, new LinearLayout.LayoutParams(-1, -2));
        View viewFindViewById = viewInflate.findViewById(R.id.dlb);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123268p = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.dli);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f123269q = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.dl9);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f123270r = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.dld);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f123271s = viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.dle);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f123272t = viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.dlf);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f123273u = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.dlg);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f123274v = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.dlc);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f123275w = (WeImageView) viewFindViewById8;
        b();
    }
}
