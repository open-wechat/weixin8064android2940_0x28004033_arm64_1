package k82;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class w extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h */
    public di5.a f287247h;

    /* renamed from: i */
    public di5.l f287248i;

    /* renamed from: m */
    public WeImageView f287249m;

    /* renamed from: n */
    public RecyclerView f287250n;

    /* renamed from: o */
    public u f287251o;

    /* renamed from: p */
    public final List f287252p;

    /* renamed from: q */
    public xd2.p f287253q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context) {
        super(context, true, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f287252p = new ArrayList();
        this.f111735g.f389042c.b().setGravity(80);
        this.f111735g.f389042c.b().setWindowAnimations(R.style.dp);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.diu;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int k() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f287249m = (WeImageView) rootView.findViewById(R.id.bz2);
        this.f287250n = (RecyclerView) rootView.findViewById(R.id.fd5);
        Context context = this.f111732d;
        this.f287251o = new u(this, context);
        RecyclerView recyclerView = this.f287250n;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
        }
        RecyclerView recyclerView2 = this.f287250n;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.setAdapter(this.f287251o);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public boolean p() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        di5.a aVar = this.f287247h;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
