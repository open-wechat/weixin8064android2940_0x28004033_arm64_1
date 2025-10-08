package cz4;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class g2 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f207111d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f207112e;

    /* renamed from: f, reason: collision with root package name */
    public String f207113f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f207114g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f207115h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207111d = oh5.h.a(new f2(this));
        this.f207112e = oh5.h.a(new c2(this));
        this.f207113f = "";
        this.f207115h = new ArrayList();
    }

    public final void B3(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchEduUIC", "setEduLayoutVisible >> " + i16, null);
        Object value = ((oh5.n) this.f207111d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiSearchEduUIC", "setEduLayoutVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiSearchEduUIC", "setEduLayoutVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("detail_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f207113f = stringExtra;
        this.f207114g = getIntent().getBooleanExtra("detail_user_dismiss", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchEduUIC", "initData: " + this.f207113f, null);
        boolean zE4 = d3.E4(this.f207113f);
        ArrayList arrayList = this.f207115h;
        if (zE4) {
            arrayList.add(getActivity().getResources().getString(R.string.ich));
        }
        arrayList.add(getActivity().getResources().getString(R.string.icd));
        arrayList.add(getActivity().getResources().getString(R.string.icg));
        arrayList.add(getActivity().getResources().getString(R.string.ice));
        arrayList.add(getActivity().getResources().getString(R.string.ick));
        arrayList.add(getActivity().getResources().getString(R.string.ici));
        arrayList.add(getActivity().getResources().getString(R.string.icj));
        arrayList.add(getActivity().getResources().getString(R.string.icc));
        arrayList.add(getActivity().getResources().getString(R.string.icf));
        arrayList.add(getActivity().getResources().getString(R.string.o6_));
        arrayList.add(getActivity().getResources().getString(R.string.o69));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchEduUIC", "initView", null);
        oh5.g gVar = this.f207112e;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((RecyclerView) value).setLayoutManager(new GridLayoutManager(getActivity(), 3));
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((RecyclerView) value2).N(new d2(this));
        Object value3 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((RecyclerView) value3).setAdapter(new xy4.j(arrayList, new e2(this)));
    }
}
