package op1;

import android.view.View;
import com.tencent.mm.plugin.fav.ui.o1;

/* loaded from: classes13.dex */
public class b extends l {
    public b(View view, vp1.z zVar) {
        super(view, zVar);
        this.f321307i.setVisibility(0);
        this.f321304f.setVisibility(8);
        this.f321312q.setVisibility(8);
        this.f321307i.setTag(this);
        this.f321307i.setOnClickListener(this.f321318w);
    }

    @Override // op1.a
    public int h() {
        return 5;
    }

    @Override // op1.l, op1.a
    public void i(qp1.a aVar, int i16, int i17) {
        qp1.b bVar = (qp1.b) aVar;
        this.f321310o.setImageResource(o1.d(bVar.f338727u));
        this.f321308m.setText(bVar.f338725s);
        this.f321309n.setText(bVar.f338726t);
        super.i(aVar, i16, i17);
    }
}
