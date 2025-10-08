package com.tencent.mm.plugin.finder.live.view.finderlivelogo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import wq4.t24;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/finderlivelogo/FinderLiveLogoItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveLogoItemView extends LinearLayout {

    /* renamed from: d */
    public final ImageView f109958d;

    public /* synthetic */ FinderLiveLogoItemView(Context context, AttributeSet attributeSet, int i16, i iVar) {
        this(context, (i16 & 2) != 0 ? null : attributeSet);
    }

    public final void a(t24 task) {
        o.g(task, "task");
        String string = task.getString(1);
        boolean z16 = string == null || string.length() == 0;
        ImageView imageView = this.f109958d;
        if (z16) {
            imageView.setVisibility(8);
            return;
        }
        p1 p1Var = p1.f319052a;
        p1Var.e().c(new z3(task.getString(1), f40.f119622f), imageView, p1Var.h(o1.f319037s));
        imageView.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveLogoItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View viewFindViewById = View.inflate(context, R.layout.atl, this).findViewById(R.id.h6y);
        o.f(viewFindViewById, "findViewById(...)");
        this.f109958d = (ImageView) viewFindViewById;
    }
}
