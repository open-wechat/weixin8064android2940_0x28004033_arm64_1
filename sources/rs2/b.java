package rs2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;

/* loaded from: classes9.dex */
public class b extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ c f348974b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(cVar);
        this.f348974b = cVar;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        a aVar = (a) eVar;
        View view = aVar.f348965a;
        c cVar = this.f348974b;
        e3.g(view, cVar.f283906d);
        e3.a(cVar.f348988q, aVar.f348967c);
        aVar.f348966b.setImageResource(R.raw.search_add_icon_green);
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bd0, viewGroup, false);
        a aVar = new a(this.f348974b);
        aVar.f348966b = (ImageView) viewInflate.findViewById(R.id.h6y);
        aVar.f348967c = (TextView) viewInflate.findViewById(R.id.o_q);
        aVar.f348965a = viewInflate.findViewById(R.id.mem);
        viewInflate.setTag(aVar);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        return false;
    }
}
