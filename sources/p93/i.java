package p93;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.u0;
import com.tencent.mm.plugin.multitask.ui.minusscreen.view.MinusScreenRoundFrameLayout;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.plugin.multitask.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import r93.f0;

/* loaded from: classes9.dex */
public abstract class i extends c75.r {

    /* renamed from: e */
    public final int f325854e;

    /* renamed from: f */
    public final n93.a f325855f;

    /* renamed from: g */
    public final ij0.i f325856g;

    /* renamed from: h */
    public final int f325857h;

    public i(int i16, n93.a aVar) {
        this.f325854e = i16;
        this.f325855f = aVar;
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f325856g = fVar.a();
        this.f325857h = 5;
    }

    @Override // c75.r
    public int e() {
        return this.f325854e;
    }

    @Override // c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        View viewFindViewById;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        c2 adapter = recyclerView.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        m2.j("MicroMsg.MultiTask.MinusScreenRoundCornerConvert", "onCreateViewHolder itemCount:" + itemCount + ", layoutPosition:" + holder.getLayoutPosition(), null);
        if (itemCount < 2 || (viewFindViewById = holder.itemView.findViewById(R.id.hhd)) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        f0 f0Var = MultiTaskUIC.C;
        layoutParams.height = MultiTaskUIC.L;
        viewFindViewById.getLayoutParams().width = MultiTaskUIC.K;
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) holder.itemView.findViewById(R.id.jvd);
        if (roundedCornerFrameLayout != null) {
            roundedCornerFrameLayout.getLayoutParams().height = MultiTaskUIC.Q;
        }
        viewFindViewById.requestLayout();
    }

    public String n(Context context, m93.a item) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        return item.f303648d.E0().getString(0);
    }

    public final String o(int i16) {
        if (i16 < 10) {
            return "0" + i16;
        }
        return i16 + "";
    }

    public void p(s0 holder, m93.a item, int i16, int i17, boolean z16, List list) {
        String str;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewFindViewById = holder.itemView.findViewById(R.id.jvm);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.jvj);
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.jvl);
        MMImageView mMImageView = (MMImageView) holder.itemView.findViewById(R.id.jvo);
        MinusScreenRoundFrameLayout minusScreenRoundFrameLayout = (MinusScreenRoundFrameLayout) holder.itemView.findViewById(R.id.jva);
        TextView textView3 = (TextView) holder.itemView.findViewById(R.id.jvk);
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) holder.itemView.findViewById(R.id.jvd);
        WeImageView weImageView = (WeImageView) holder.itemView.findViewById(R.id.jvg);
        WeImageView weImageView2 = (WeImageView) holder.itemView.findViewById(R.id.thr);
        ImageView imageView = (ImageView) holder.n(R.id.jvf);
        if (imageView != null) {
            imageView.setOnClickListener(new h(this, item, holder));
        }
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        textView.setText(n(context, item));
        MultiTaskInfo multiTaskInfo = item.f303648d;
        if (x8.K0(multiTaskInfo.E0().getString(1))) {
            textView2.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = lk.a(context, 16);
            viewFindViewById.setLayoutParams(marginLayoutParams);
        } else {
            textView2.setVisibility(0);
            textView2.setText(multiTaskInfo.E0().getString(1));
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.topMargin = lk.a(context, 6);
            viewFindViewById.setLayoutParams(marginLayoutParams2);
        }
        if (x8.K0(multiTaskInfo.E0().getString(8))) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(multiTaskInfo.E0().getString(8));
            textView3.setVisibility(0);
        }
        minusScreenRoundFrameLayout.setUseBottomGradient(this instanceof v);
        if (!(this instanceof o)) {
            if (multiTaskInfo.E0().getBoolean(7)) {
                weImageView.setVisibility(0);
                mMImageView.setVisibility(8);
                roundedCornerFrameLayout.setBackgroundColor(context.getResources().getColor(R.color.zf));
                weImageView.setImageResource(o93.a.f317424a.b(multiTaskInfo.field_type));
                u0 u0Var = u0.f141695a;
                String str2 = multiTaskInfo.field_id;
                str = str2 != null ? str2 : "";
                String strB = u0Var.b(str);
                if (!w6.k(strB)) {
                    strB = v0.f141794a + str;
                }
                vu0.a.b().a(strB, mMImageView);
            } else {
                weImageView.setVisibility(8);
                mMImageView.setVisibility(0);
                roundedCornerFrameLayout.setBackground(null);
                MultiTaskInfo multiTaskInfo2 = item.f303648d;
                u0 u0Var2 = u0.f141695a;
                String str3 = multiTaskInfo2 != null ? multiTaskInfo2.field_id : null;
                str = str3 != null ? str3 : "";
                String strB2 = u0Var2.b(str);
                if (!w6.k(strB2)) {
                    strB2 = v0.f141794a + str;
                }
                String str4 = strB2;
                vu0.a.b().j(str4, mMImageView, u0.f141696b, new g(this, holder, str4, mMImageView, multiTaskInfo2, weImageView, roundedCornerFrameLayout));
            }
        }
        weImageView2.setImageResource(o93.a.f317424a.a(multiTaskInfo.field_type));
        ImageView imageView2 = (ImageView) holder.n(R.id.jvf);
        if (imageView2 != null) {
            imageView2.setTag(R.id.jxk, Integer.valueOf(multiTaskInfo.field_type));
        }
        View viewN = holder.n(R.id.hhd);
        if (viewN != null) {
            viewN.setTag(R.id.jxl, Integer.valueOf(multiTaskInfo.field_type));
        }
    }

    public void q(Bitmap bitmap, ImageView imgView) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        kotlin.jvm.internal.o.g(imgView, "imgView");
    }
}
