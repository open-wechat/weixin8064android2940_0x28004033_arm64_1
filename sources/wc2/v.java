package wc2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.q02;

/* loaded from: classes.dex */
public final class v extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h */
    public final di5.l f390523h;

    /* renamed from: i */
    public final di5.a f390524i;

    /* renamed from: m */
    public RecyclerView f390525m;

    /* renamed from: n */
    public final LinkedList f390526n;

    /* renamed from: o */
    public final s f390527o;

    /* renamed from: p */
    public q02 f390528p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context, di5.l onSelect, di5.a onCancel) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onSelect, "onSelect");
        kotlin.jvm.internal.o.g(onCancel, "onCancel");
        this.f390523h = onSelect;
        this.f390524i = onCancel;
        LinkedList linkedList = new LinkedList();
        this.f390526n = linkedList;
        s sVar = new s(this, linkedList);
        this.f390527o = sVar;
        RecyclerView recyclerView = this.f390525m;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(sVar);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View b() {
        return d();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.ayh;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        String string = this.f111732d.getResources().getString(R.string.ebh);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.lqa);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f390525m = (RecyclerView) viewFindViewById;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void q() {
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void s() {
        a();
        this.f390524i.invoke();
    }
}
