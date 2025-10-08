package com.tencent.mm.plugin.finder.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import d05.z;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.l;
import ph5.c1;
import wq4.al2;
import xm2.s0;
import xm2.t0;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u000e\u0010\u000fB#\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u000e\u0010\u0012R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderFullDislikeEntryView;", "Landroid/widget/LinearLayout;", "Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "d", "Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "getFeed", "()Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "setFeed", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "feed", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFullDislikeEntryView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public BaseFinderFeed feed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFullDislikeEntryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.dou, this);
        WeImageView weImageView = (WeImageView) findViewById(R.id.f41029od1);
        if (weImageView != null) {
            int iA = a.a(getContext(), a.m(getContext()) * 24);
            ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.width = iA;
            layoutParams2.height = iA;
            weImageView.setLayoutParams(layoutParams2);
        }
        TextView textView = (TextView) findViewById(R.id.onl);
        if (textView != null) {
            textView.setTextSize(0, a.f(getContext(), R.dimen.f36443b3) * a.m(getContext()));
        }
        setOnClickListener(new s0(this));
        a();
    }

    public final void a() {
        Context context = getContext();
        o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
        aVar.pe(this, "pause_notinterest_button");
        aVar.xd(this, 40, 1, true);
        l[] lVarArr = new l[3];
        lVarArr[0] = new l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        lVarArr[1] = new l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        lVarArr[2] = new l("comment_scene", jzVar2 != null ? Integer.valueOf(jzVar2.f126830m) : null);
        aVar.Xd(this, c1.j(lVarArr));
        aVar.da(this, new t0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r24) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderFullDislikeEntryView.b(boolean):void");
    }

    public final BaseFinderFeed getFeed() {
        return this.feed;
    }

    public final void setFeed(BaseFinderFeed baseFinderFeed) {
        this.feed = baseFinderFeed;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFullDislikeEntryView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.dou, this);
        WeImageView weImageView = (WeImageView) findViewById(R.id.f41029od1);
        if (weImageView != null) {
            int iA = a.a(getContext(), a.m(getContext()) * 24);
            ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.width = iA;
            layoutParams2.height = iA;
            weImageView.setLayoutParams(layoutParams2);
        }
        TextView textView = (TextView) findViewById(R.id.onl);
        if (textView != null) {
            textView.setTextSize(0, a.f(getContext(), R.dimen.f36443b3) * a.m(getContext()));
        }
        setOnClickListener(new s0(this));
        a();
    }
}
