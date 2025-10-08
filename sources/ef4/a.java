package ef4;

import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class a extends androidx.recyclerview.widget.h3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final View f220886d;

    /* renamed from: e, reason: collision with root package name */
    public final View f220887e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f220888f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f220889g;

    /* renamed from: h, reason: collision with root package name */
    public final WeImageView f220890h;

    /* renamed from: i, reason: collision with root package name */
    public final View f220891i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d f220892m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f220892m = dVar;
        itemView.setOnClickListener(this);
        View viewFindViewById = itemView.findViewById(R.id.f42844ln3);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f220888f = textView;
        oj.o0(textView.getPaint(), 0.8f);
        ff4.h.m(textView, 24);
        View viewFindViewById2 = itemView.findViewById(R.id.f42846ln5);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.f220889g = textView2;
        ff4.h.m(textView2, 14);
        View viewFindViewById3 = itemView.findViewById(R.id.m7g);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f220886d = viewFindViewById3;
        if (dVar.f220942i.f221083f || oj.C()) {
            viewFindViewById3.setBackground(dVar.f220942i.f221078a.getResources().getDrawable(R.drawable.bb6, null));
        }
        View viewFindViewById4 = itemView.findViewById(R.id.pkm);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f220890h = (WeImageView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.of_);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f220887e = viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.d0b);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f220891i = viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.d0m);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        ((TextView) viewFindViewById7).setTextSize(1, 10.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$RecycleViewAdapter$ViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        AdapterView.OnItemClickListener onItemClickListener = this.f220892m.f220941h;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(null, v16, getPosition(), getPosition());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$RecycleViewAdapter$ViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
