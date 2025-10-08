package op1;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class n extends l {

    /* renamed from: z */
    public View f321320z;

    public n(View view, vp1.z zVar) {
        super(view, zVar);
        this.f321307i.setVisibility(8);
        this.f321304f.setVisibility(8);
        this.f321312q.setVisibility(8);
        this.f321307i.setOnClickListener(null);
        this.f321313r.setOnClickListener(new m(this));
    }

    @Override // op1.a
    public int h() {
        return -1;
    }

    @Override // op1.l, op1.a
    public void i(qp1.a aVar, int i16, int i17) {
        super.i(aVar, i16, i17);
        if (aVar.b() != -1) {
            return;
        }
        LinearLayout linearLayout = this.f321314s;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
        layoutParams.bottomMargin = 0;
        layoutParams.topMargin = 0;
        linearLayout.setLayoutParams(layoutParams);
        this.f321313r.setVisibility(0);
        this.f321320z = this.itemView.findViewById(R.id.kf0);
    }
}
