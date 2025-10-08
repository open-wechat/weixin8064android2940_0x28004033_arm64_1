package p83;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.ui.f1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import di5.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CopyOnWriteArrayList;
import k83.i1;
import kotlin.jvm.internal.o;
import y3.i;

/* loaded from: classes10.dex */
public final class b extends c2 implements View.OnClickListener {

    /* renamed from: q */
    public static final float f325777q = i1.f287443o;

    /* renamed from: r */
    public static final float f325778r = i1.f287441m;

    /* renamed from: s */
    public static final float f325779s = i1.f287435g;

    /* renamed from: t */
    public static final float f325780t = is4.a.b(a3.f181960a, 2);

    /* renamed from: d */
    public final RecyclerView f325781d;

    /* renamed from: e */
    public final Context f325782e;

    /* renamed from: f */
    public CopyOnWriteArrayList f325783f;

    /* renamed from: g */
    public int f325784g;

    /* renamed from: h */
    public int f325785h;

    /* renamed from: i */
    public int f325786i;

    /* renamed from: m */
    public float f325787m;

    /* renamed from: n */
    public float f325788n;

    /* renamed from: o */
    public p f325789o;

    /* renamed from: p */
    public boolean f325790p;

    public b(RecyclerView recyclerView, Context context) {
        o.g(context, "context");
        this.f325781d = recyclerView;
        this.f325782e = context;
        this.f325783f = new CopyOnWriteArrayList();
        this.f325784g = -1;
        this.f325785h = -1;
        this.f325786i = -1;
        this.f325787m = f325777q;
        this.f325788n = f325778r;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f325783f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        o.g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.f325790p = true;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        d holder = (d) h3Var;
        o.g(holder, "holder");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) this.f325787m, (int) this.f325788n);
        ImageView imageView = holder.f325793e;
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams);
        }
        WeImageView weImageView = holder.f325792d;
        if (weImageView != null) {
            weImageView.setLayoutParams(layoutParams);
        }
        if (this.f325786i != i16) {
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        } else if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (this.f325790p) {
            this.f325790p = false;
            RecyclerView recyclerView = this.f325781d;
            if (recyclerView != null) {
                int i17 = this.f325786i;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i17));
                Collections.reverse(arrayList);
                ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/recyclerview/ScreenProjectThumbLayoutAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/multitalk/ui/widget/projector/recyclerview/ScreenProjectThumbnailLayoutHolder;I)V", "Undefined", "smoothScrollToPosition", "(I)V");
                recyclerView.b1(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/multitalk/ui/widget/projector/recyclerview/ScreenProjectThumbLayoutAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/multitalk/ui/widget/projector/recyclerview/ScreenProjectThumbnailLayoutHolder;I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            }
        }
        boolean z16 = !this.f325783f.isEmpty();
        float f16 = f325780t;
        if (z16 && i16 < this.f325783f.size()) {
            i iVar = new i(this.f325782e.getResources(), (Bitmap) this.f325783f.get(i16));
            iVar.f428838d.setAntiAlias(true);
            iVar.c(f16);
            if (weImageView != null) {
                weImageView.setBackground(iVar);
            }
        }
        if (weImageView != null) {
            weImageView.setClipToOutline(true);
        }
        if (weImageView != null) {
            weImageView.setOutlineProvider(new f1(f16));
        }
        if (imageView != null) {
            imageView.setClipToOutline(true);
        }
        if (imageView != null) {
            imageView.setOutlineProvider(new f1(f16));
        }
        holder.itemView.setTag(Integer.valueOf(i16));
        holder.itemView.setClipToOutline(true);
        holder.itemView.setOutlineProvider(new f1(f16));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/projector/recyclerview/ScreenProjectThumbLayoutAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o.g(v16, "v");
        p pVar = this.f325789o;
        if (pVar != null) {
            Object tag = v16.getTag();
            o.e(tag, "null cannot be cast to non-null type kotlin.Int");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/recyclerview/ScreenProjectThumbLayoutAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f325782e).inflate(R.layout.c3v, parent, false);
        viewInflate.setOnClickListener(this);
        return new d(viewInflate);
    }
}
