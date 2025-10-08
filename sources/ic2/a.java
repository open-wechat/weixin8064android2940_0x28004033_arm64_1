package ic2;

import c75.s0;
import com.tencent.mm.plugin.finder.live.multistream.adapter.MultiStreamItemConvertFactory;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import ec2.r;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class a extends WxRecyclerAdapter {
    public final /* synthetic */ h H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(h hVar, MultiStreamItemConvertFactory multiStreamItemConvertFactory, ArrayList arrayList) {
        super(multiStreamItemConvertFactory, arrayList, true);
        this.H = hVar;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, androidx.recyclerview.widget.c2
    /* renamed from: x0 */
    public void onViewAttachedToWindow(s0 holder) throws JSONException {
        o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.getPosition();
        int position = holder.getPosition();
        h hVar = this.H;
        if (position < hVar.f269262o.size()) {
            r.b(r.f220444a, 4, ((fc2.a) hVar.f269262o.get(holder.getPosition())).f227710d.f260519b.f410319e, null, 4, null);
        }
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0, androidx.recyclerview.widget.c2
    /* renamed from: y0 */
    public void onViewDetachedFromWindow(s0 holder) {
        o.g(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.getPosition();
    }
}
