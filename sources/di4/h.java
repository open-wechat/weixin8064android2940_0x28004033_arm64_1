package di4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import ph5.n0;

/* loaded from: classes9.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i f211755d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(1);
        this.f211755d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        fi4.b bVar = (fi4.b) n0.X(((ki4.a) this.f211755d.f211756a).f290345a);
        if (bVar != null) {
            TextView textView = (TextView) view.findViewById(R.id.sbn);
            if (textView != null) {
                textView.setText(((ki4.b) bVar).f290351d);
            }
            view.setOnClickListener(new g(bVar));
        }
        return oh5.f0.f319900a;
    }
}
