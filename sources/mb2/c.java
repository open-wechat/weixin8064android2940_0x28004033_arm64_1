package mb2;

import android.content.res.AssetManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import s65.i2;
import s65.k2;
import s65.v1;
import s65.x5;
import x52.nl;

/* loaded from: classes3.dex */
public final class c implements View.OnClickListener, v1 {

    /* renamed from: d, reason: collision with root package name */
    public final View f303752d;

    /* renamed from: e, reason: collision with root package name */
    public final nb2.a f303753e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f303754f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f303755g;

    /* renamed from: h, reason: collision with root package name */
    public final View f303756h;

    /* renamed from: i, reason: collision with root package name */
    public final MMPAGView f303757i;

    public c(View root, nb2.a adapter) {
        o.g(root, "root");
        o.g(adapter, "adapter");
        this.f303752d = root;
        this.f303753e = adapter;
        View viewFindViewById = root.findViewById(R.id.evm);
        o.f(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        this.f303754f = viewGroup;
        View viewFindViewById2 = root.findViewById(R.id.cjn);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f303755g = (TextView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.f40423by4);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f303756h = viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.f42573ko0);
        o.f(viewFindViewById4, "findViewById(...)");
        MMPAGView mMPAGView = (MMPAGView) viewFindViewById4;
        this.f303757i = mMPAGView;
        viewFindViewById3.setOnClickListener(this);
        k2 k2Var = k2.f352543a;
        i2[] i2VarArr = i2.f352507d;
        mMPAGView.o(nl.f420402a.a(x5.N));
        AssetManager assets = root.getContext().getAssets();
        o.f(assets, "getAssets(...)");
        mMPAGView.k(assets, "small_mile_stone_lottery_amin.pag");
        mMPAGView.a(this);
        viewGroup.setTranslationY(-is4.a.b(root.getContext(), 16));
        viewGroup.setTranslationX(-is4.a.b(root.getContext(), 12));
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        this.f303755g.setVisibility(0);
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/milestone/banner/LiveMilestoneBubbleWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.f40423by4) {
            ((pb2.o) this.f303753e).R3();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/milestone/banner/LiveMilestoneBubbleWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
