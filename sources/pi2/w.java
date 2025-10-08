package pi2;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f327518d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f327519e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ mi2.a f327520f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(WxRecyclerAdapter wxRecyclerAdapter, ArrayList arrayList, mi2.a aVar) {
        super(0);
        this.f327518d = wxRecyclerAdapter;
        this.f327519e = arrayList;
        this.f327520f = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f327518d;
        ph5.h0.D(wxRecyclerAdapter.getData());
        List data = wxRecyclerAdapter.getData();
        ArrayList arrayList = this.f327519e;
        List listSubList = arrayList.subList(3, arrayList.size());
        kotlin.jvm.internal.o.f(listSubList, "subList(...)");
        data.addAll(listSubList);
        this.f327520f.f305458s = true;
        wxRecyclerAdapter.notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
