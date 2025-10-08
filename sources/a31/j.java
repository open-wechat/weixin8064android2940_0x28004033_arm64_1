package a31;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class j extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ k f892b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(kVar);
        this.f892b = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ae  */
    @Override // js2.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.content.Context r23, js2.e r24, js2.g r25, java.lang.Object... r26) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a31.j.b(android.content.Context, js2.e, js2.g, java.lang.Object[]):void");
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.er, viewGroup, false);
        i iVar = this.f892b.f902z;
        iVar.f884b = (ImageView) viewInflate.findViewById(R.id.a_4);
        iVar.f885c = (TextView) viewInflate.findViewById(R.id.odf);
        iVar.f883a = viewInflate.findViewById(R.id.mem);
        iVar.f886d = (TextView) viewInflate.findViewById(R.id.mgb);
        iVar.f887e = (TextView) viewInflate.findViewById(R.id.nx7);
        iVar.f888f = viewInflate.findViewById(R.id.d0v);
        iVar.f889g = (ImageView) viewInflate.findViewById(R.id.oil);
        iVar.f890h = (ImageView) viewInflate.findViewById(R.id.g7s);
        iVar.f891i = (ImageView) viewInflate.findViewById(R.id.kh_);
        viewInflate.setTag(iVar);
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    @Override // js2.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(android.content.Context r9, android.view.View r10, js2.g r11, java.lang.Object... r12) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a31.j.d(android.content.Context, android.view.View, js2.g, java.lang.Object[]):boolean");
    }
}
