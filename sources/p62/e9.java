package p62;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import x52.nl;

/* loaded from: classes3.dex */
public final class e9 implements ib, View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final View f324721d;

    /* renamed from: e, reason: collision with root package name */
    public final MMActivity f324722e;

    /* renamed from: f, reason: collision with root package name */
    public final hb f324723f;

    /* renamed from: g, reason: collision with root package name */
    public final String f324724g;

    /* renamed from: h, reason: collision with root package name */
    public final int f324725h;

    /* renamed from: i, reason: collision with root package name */
    public View f324726i;

    /* renamed from: m, reason: collision with root package name */
    public View f324727m;

    /* renamed from: n, reason: collision with root package name */
    public LiveBottomSheetPanel f324728n;

    /* renamed from: o, reason: collision with root package name */
    public View f324729o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f324730p;

    /* renamed from: q, reason: collision with root package name */
    public FrameLayout f324731q;

    /* renamed from: r, reason: collision with root package name */
    public ProgressBar f324732r;

    /* renamed from: s, reason: collision with root package name */
    public WxRecyclerView f324733s;

    /* renamed from: t, reason: collision with root package name */
    public View f324734t;

    public e9(View root, MMActivity activity, tb2.e liveData, hb hbVar) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f324721d = root;
        this.f324722e = activity;
        this.f324723f = hbVar;
        this.f324724g = "FinderLiveVisitorMusicSingSongViewCallback";
        this.f324725h = (int) (nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y * (nl.f420402a.n() / 100.0f));
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f324722e;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        LiveBottomSheetPanel liveBottomSheetPanel;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongViewCallback", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.fq_) {
            LiveBottomSheetPanel liveBottomSheetPanel2 = this.f324728n;
            if (liveBottomSheetPanel2 != null) {
                LiveBottomSheetPanel.b(liveBottomSheetPanel2, null, 1, null);
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.my6 && (liveBottomSheetPanel = this.f324728n) != null) {
            LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongViewCallback", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
