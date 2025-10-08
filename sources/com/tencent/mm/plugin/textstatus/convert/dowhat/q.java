package com.tencent.mm.plugin.textstatus.convert.dowhat;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;

/* loaded from: classes7.dex */
public final class q extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final p f163343e;

    public q(u mOnItemClickListener) {
        kotlin.jvm.internal.o.g(mOnItemClickListener, "mOnItemClickListener");
        this.f163343e = new p(mOnItemClickListener);
    }

    @Override // c75.r
    public int e() {
        return R.layout.cz6;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        a64.e item = (a64.e) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ((TextView) holder.n(R.id.oqh)).setText(item.f1454d);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        WindowManager windowManager = activity.getWindowManager();
        Resources resources = activity.getResources();
        RecyclerView recyclerView = (RecyclerView) holder.n(R.id.m8m);
        float fMin = Math.min(windowManager.getDefaultDisplay().getWidth(), windowManager.getDefaultDisplay().getHeight()) - resources.getDimension(R.dimen.f37127u7);
        float dimension = resources.getDimension(R.dimen.f37128u8);
        float dimension2 = resources.getDimension(R.dimen.f37126u6);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(activity, (int) ((fMin + dimension2) / (dimension + dimension2)));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(gridLayoutManager);
        }
        if (recyclerView != null) {
            recyclerView.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.textstatus.convert.dowhat.DoWhatItemGroupConvert$buildItemConverts$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return type == 0 ? new o(this.this$0.f163343e) : new o(this.this$0.f163343e);
                }
            }, item.f1455e, false));
        }
        ((ViewGroup) holder.n(R.id.root_view)).setBackground(context.getDrawable(R.drawable.b6i));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
