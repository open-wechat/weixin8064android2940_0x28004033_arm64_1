package mu1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3SingleProductRecyclerView;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import wq4.rf0;

/* loaded from: classes10.dex */
public final class j0 extends m {

    /* renamed from: f, reason: collision with root package name */
    public final Context f307027f;

    /* renamed from: g, reason: collision with root package name */
    public final w f307028g;

    /* renamed from: h, reason: collision with root package name */
    public final String f307029h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f307030i;

    /* renamed from: m, reason: collision with root package name */
    public final EmojiStoreV3SingleProductRecyclerView f307031m;

    /* renamed from: n, reason: collision with root package name */
    public final GridLayoutManager f307032n;

    /* renamed from: o, reason: collision with root package name */
    public final g0 f307033o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f307034p;

    /* renamed from: q, reason: collision with root package name */
    public final Drawable f307035q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Context context, View itemView, p0 p0Var, w itemSizeResolver) {
        super(itemView, p0Var);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(itemSizeResolver, "itemSizeResolver");
        this.f307027f = context;
        this.f307028g = itemSizeResolver;
        this.f307029h = "MicroMsg.EmojiStoreV3SingleProductAlbumHolder";
        View viewFindViewById = itemView.findViewById(R.id.mzf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f307030i = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.mzd);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = itemView.findViewById(R.id.mze);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f307031m = (EmojiStoreV3SingleProductRecyclerView) viewFindViewById3;
        this.f307032n = new GridLayoutManager(context, itemSizeResolver.f307097b);
        this.f307033o = new g0(context, new ArrayList());
        this.f307034p = true;
        int iD = is4.a.d(context, R.color.BW_100);
        int iD2 = is4.a.d(context, R.color.BW_0_Alpha_0_0_5);
        float fA = s65.x.a(context, 8.0f);
        this.f307035q = ru1.e.f349658a.b(iD, iD2, fA, fA, fA, fA);
    }

    @Override // mu1.m
    public void h(n0 item, List payloads) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        super.h(item, payloads);
        this.itemView.setBackground(this.f307035q);
        y0 y0Var = item instanceof y0 ? (y0) item : null;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        List list = y0Var != null ? y0Var.f307110a : null;
        h0Var.f292782d = list;
        if (list == null || list.isEmpty() || y0Var == null) {
            return;
        }
        rf0 rf0Var = y0Var.f307111b;
        String str = rf0Var != null ? rf0Var.f409004e : null;
        TextView textView = this.f307030i;
        textView.setText(str);
        oj.p0(textView.getPaint());
        g0 g0Var = this.f307033o;
        g0Var.f307008e.clear();
        boolean z16 = this.f307034p;
        w wVar = this.f307028g;
        if (z16) {
            this.f307034p = false;
            Resources resources = this.f307027f.getResources();
            EmojiStoreV3SingleProductRecyclerView emojiStoreV3SingleProductRecyclerView = this.f307031m;
            emojiStoreV3SingleProductRecyclerView.setSizeResolver(wVar);
            emojiStoreV3SingleProductRecyclerView.N(new ku1.f((int) resources.getDimension(R.dimen.f36506cn), 0, 0, wVar));
            emojiStoreV3SingleProductRecyclerView.setAdapter(g0Var);
            g0Var.f307010g = this.f307043d;
            emojiStoreV3SingleProductRecyclerView.setLayoutManager(this.f307032n);
            emojiStoreV3SingleProductRecyclerView.setOnSizeChangedCallback(new i0(h0Var, item, this));
        }
        g0Var.f307008e.addAll((Collection) h0Var.f292782d);
        g0Var.notifyItemRangeChanged(0, ((List) h0Var.f292782d).size());
        ((y0) item).f307112c = wVar.f307097b;
    }
}
