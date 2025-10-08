package rs2;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;

/* loaded from: classes9.dex */
public class h extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ i f349053b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(iVar);
        this.f349053b = iVar;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        g gVar2 = (g) eVar;
        i iVar = (i) gVar;
        Resources resources = context.getResources();
        if (this.f349053b.f349063t) {
            e3.b(resources.getString(R.string.idk, resources.getString(iVar.f349062s)), gVar2.f349045a);
            gVar2.f349046b.setRotation(0.0f);
        } else {
            e3.b(resources.getString(R.string.idl), gVar2.f349045a);
            gVar2.f349046b.setRotation(180.0f);
        }
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bbv, viewGroup, false);
        g gVar = this.f349053b.f349065v;
        gVar.f349045a = (TextView) viewInflate.findViewById(R.id.jrw);
        gVar.f349046b = (ImageView) viewInflate.findViewById(R.id.jqn);
        viewInflate.setTag(gVar);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        return false;
    }
}
