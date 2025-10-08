package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class xc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f99241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99242e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f99243f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ od f99244g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f99245h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f99246i;

    public xc(Bitmap bitmap, c75.s0 s0Var, TextView textView, od odVar, View view, BaseFinderFeed baseFinderFeed) {
        this.f99241d = bitmap;
        this.f99242e = s0Var;
        this.f99243f = textView;
        this.f99244g = odVar;
        this.f99245h = view;
        this.f99246i = baseFinderFeed;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        Bitmap bitmap = this.f99241d;
        if (bitmap != null) {
            c75.s0 s0Var = this.f99242e;
            int dimension = (int) s0Var.f20431e.getResources().getDimension(R.dimen.f36506cn);
            Context context = s0Var.f20431e;
            String string = context.getResources().getString(R.string.f5w);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            CharSequence charSequenceJ = j42.q0.j(string, context, '#', new BitmapDrawable(bitmap), R.color.f36083u6, dimension);
            this.f99243f.setText(charSequenceJ);
            w7 w7Var = od.N;
            od odVar = this.f99244g;
            View view = this.f99245h;
            odVar.y1("social_recommend_bubble", view, this.f99246i, charSequenceJ);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$setRecommendFriendLike$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$setRecommendFriendLike$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
