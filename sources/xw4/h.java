package xw4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class h implements com.tencent.mm.ui.contact.item.c {

    /* renamed from: a */
    public final /* synthetic */ i f428059a;

    public h(i iVar) {
        this.f428059a = iVar;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = is4.a.D(context) ? LayoutInflater.from(context).inflate(R.layout.ck7, viewGroup, false) : LayoutInflater.from(context).inflate(R.layout.ck6, viewGroup, false);
        g gVar = this.f428059a.E;
        gVar.f428054a = (ImageView) viewInflate.findViewById(R.id.a_4);
        gVar.f428055b = (TextView) viewInflate.findViewById(R.id.odf);
        ((TextView) viewInflate.findViewById(R.id.cut)).setVisibility(8);
        viewInflate.setTag(gVar);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, com.tencent.mm.ui.contact.item.b bVar, com.tencent.mm.ui.contact.item.d dVar, boolean z16, boolean z17) {
        wu0.g gVar;
        i iVar = (i) dVar;
        g gVar2 = (g) bVar;
        e3.a(iVar.f193895x, gVar2.f428055b);
        vu0.a aVarB = vu0.a.b();
        String str = iVar.B;
        ImageView imageView = gVar2.f428054a;
        String str2 = iVar.f193896y;
        this.f428059a.getClass();
        if (str2 == null) {
            gVar = null;
        } else {
            HashMap map = (HashMap) i.F;
            if (!map.containsKey(str2) || map.get(str2) == null) {
                wu0.f fVar = new wu0.f();
                fVar.f417286g = vj.b.a(str2);
                fVar.f417281b = true;
                fVar.f417298s = true;
                fVar.f417294o = R.raw.default_avatar;
                wu0.g gVarA = fVar.a();
                map.put(str2, gVarA);
                gVar = gVarA;
            } else {
                gVar = (wu0.g) map.get(str2);
            }
        }
        aVarB.h(str, imageView, gVar);
    }
}
