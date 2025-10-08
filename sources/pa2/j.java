package pa2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public final View f326142a;

    /* renamed from: b, reason: collision with root package name */
    public final tb2.e f326143b;

    /* renamed from: c, reason: collision with root package name */
    public final String f326144c;

    /* renamed from: d, reason: collision with root package name */
    public View f326145d;

    /* renamed from: e, reason: collision with root package name */
    public EditText f326146e;

    /* renamed from: f, reason: collision with root package name */
    public View f326147f;

    /* renamed from: g, reason: collision with root package name */
    public View f326148g;

    /* renamed from: h, reason: collision with root package name */
    public View f326149h;

    /* renamed from: i, reason: collision with root package name */
    public WeImageView f326150i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f326151j;

    /* renamed from: k, reason: collision with root package name */
    public RecyclerView f326152k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f326153l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f326154m;

    /* renamed from: n, reason: collision with root package name */
    public m92.k f326155n;

    public j(View root, tb2.e liveData) {
        o.g(root, "root");
        o.g(liveData, "liveData");
        this.f326142a = root;
        this.f326143b = liveData;
        this.f326144c = "FinderLiveVisitorApplySearchWidget";
        new HashMap();
        this.f326153l = new ArrayList();
        this.f326154m = new ArrayList();
        n nVar = (n) this;
        View view = nVar.f326142a;
        nVar.f326145d = view.findViewById(R.id.fkv);
        nVar.c();
        View view2 = nVar.f326145d;
        ViewGroup.LayoutParams layoutParams = view2 != null ? view2.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = ((nk.b(view.getContext()).y * 2) / 3) + lk.a(view.getContext(), 68);
        }
        View view3 = nVar.f326145d;
        if (view3 != null) {
            view3.setOnClickListener(m.f326161d);
        }
        View view4 = nVar.f326145d;
        nVar.f326146e = view4 != null ? (EditText) view4.findViewById(R.id.eko) : null;
        View view5 = nVar.f326145d;
        nVar.f326147f = view5 != null ? view5.findViewById(R.id.f4z) : null;
        View view6 = nVar.f326145d;
        nVar.f326148g = view6 != null ? view6.findViewById(R.id.ekq) : null;
        View view7 = nVar.f326145d;
        nVar.f326149h = view7 != null ? view7.findViewById(R.id.ekp) : null;
        View view8 = nVar.f326145d;
        nVar.f326150i = view8 != null ? (WeImageView) view8.findViewById(R.id.ekg) : null;
        View view9 = nVar.f326145d;
        nVar.f326151j = view9 != null ? (TextView) view9.findViewById(R.id.ekn) : null;
        View view10 = nVar.f326145d;
        nVar.f326152k = view10 != null ? (RecyclerView) view10.findViewById(R.id.fq9) : null;
        TextView textView = this.f326151j;
        if (textView != null) {
            textView.setOnClickListener(new b(this));
        }
        View view11 = this.f326147f;
        if (view11 != null) {
            view11.setOnClickListener(new c(this));
        }
        WeImageView weImageView = this.f326150i;
        if (weImageView != null) {
            weImageView.setOnClickListener(new d(this));
        }
        EditText editText = this.f326146e;
        if (editText != null) {
            editText.addTextChangedListener(new e(this));
        }
    }

    public final m92.k a() {
        m92.k kVar = this.f326155n;
        if (kVar != null) {
            return kVar;
        }
        o.o("searchAdapter");
        throw null;
    }

    public final void b() {
        EditText editText = this.f326146e;
        View view = this.f326145d;
        if (editText == null || view == null) {
            return;
        }
        this.f326154m.clear();
        a().notifyDataSetChanged();
        EditText editText2 = this.f326146e;
        if (editText2 != null) {
            editText2.setText("");
            editText2.clearFocus();
            x8.s0(editText2);
        }
        x8.s0(editText);
        View view2 = ((n) this).f326145d;
        if (view2 != null) {
            float f16 = nk.b(view2.getContext()).x;
            view2.animate().translationX(f16).setListener(new k(view2, f16)).setDuration(200L).start();
        }
    }

    public final void c() {
        View view = this.f326145d;
        if (view != null) {
            view.setTranslationX(nk.b(this.f326142a.getContext()).x);
        }
        View view2 = this.f326145d;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/search/FinderLiveMicBaseSearchWidget", "resetSearchPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/search/FinderLiveMicBaseSearchWidget", "resetSearchPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
