package com.tencent.mm.plugin.finder.nearby.newlivesquare.commonview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import is4.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/commonview/IndicatorView;", "Landroid/widget/LinearLayout;", "", "count", "Loh5/f0;", "setPointCount", "selectIndex", "setSelectPoint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class IndicatorView extends LinearLayout {

    /* renamed from: e, reason: collision with root package name */
    public static final int f115144e = a.b(a3.f181960a, 6);

    /* renamed from: d, reason: collision with root package name */
    public final List f115145d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View.inflate(context, R.layout.c6j, this);
        this.f115145d = new ArrayList();
    }

    public final void setPointCount(int i16) {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.f41786hc2);
        linearLayout.removeAllViews();
        List list = this.f115145d;
        ((ArrayList) list).clear();
        int i17 = 1;
        if (1 > i16) {
            return;
        }
        while (true) {
            View view = new View(getContext());
            view.setBackgroundResource(R.drawable.acu);
            int i18 = f115144e;
            view.setLayoutParams(new LinearLayout.LayoutParams(i18, i18));
            ((ArrayList) list).add(view);
            linearLayout.addView(view);
            if (i17 == i16) {
                return;
            } else {
                i17++;
            }
        }
    }

    public final void setSelectPoint(int i16) {
        int i17 = 0;
        for (Object obj : this.f115145d) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            ((View) obj).setBackgroundResource(i17 == i16 ? R.drawable.acv : R.drawable.acu);
            i17 = i18;
        }
    }
}
