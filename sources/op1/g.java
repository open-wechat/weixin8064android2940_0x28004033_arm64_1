package op1;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class g extends l {
    public g(View view, vp1.z zVar) {
        super(view, zVar);
        f fVar = new f(this);
        this.f321307i.setVisibility(0);
        this.f321304f.setVisibility(8);
        this.f321312q.setVisibility(8);
        this.f321307i.setTag(this);
        this.f321307i.setOnClickListener(fVar);
    }

    @Override // op1.a
    public int h() {
        return 3;
    }

    @Override // op1.l, op1.a
    public void i(qp1.a aVar, int i16, int i17) {
        this.f321310o.setImageResource(R.raw.app_attach_file_icon_location);
        qp1.e eVar = (qp1.e) aVar;
        this.f321308m.setText(eVar.f338716s);
        this.f321309n.setText(eVar.f338720w);
        super.i(aVar, i16, i17);
    }
}
