package np1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import op1.b0;
import op1.e;
import op1.g;
import op1.n;
import op1.s;
import op1.t;
import op1.y;
import vp1.d;
import vp1.z;

/* loaded from: classes13.dex */
public class b extends c2 {

    /* renamed from: d */
    public final z f313275d;

    /* renamed from: e */
    public final e f313276e = new e();

    public b(z zVar) {
        this.f313275d = zVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return d.q().B() + 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        int i17 = i16 - 0;
        qp1.a aVarL = d.q().l(i17);
        if (aVarL != null) {
            return aVarL.b();
        }
        m2.e("MicroMsg.EditorAdapter", "getItemViewType, item is null, position is %d", Integer.valueOf(i17));
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        op1.a aVar = (op1.a) h3Var;
        synchronized (this) {
            int i17 = i16 - 0;
            qp1.a aVarL = d.q().l(i17);
            if (aVarL == null || aVarL.b() != aVar.h()) {
                Object[] objArr = new Object[2];
                objArr[0] = Boolean.valueOf(aVarL == null);
                objArr[1] = Integer.valueOf(i17);
                m2.e("MicroMsg.EditorAdapter", "onBindViewHolder, item is null %b, position is %d", objArr);
            } else {
                aVar.i(aVarL, i17, aVarL.b());
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        if (i16 == Integer.MAX_VALUE) {
            return null;
        }
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(this.f313276e.f321296a.get(i16), viewGroup, false);
        z zVar = this.f313275d;
        switch (i16) {
            case -1:
                return new n(viewInflate, zVar);
            case 0:
                return new t(viewInflate, zVar);
            case 1:
                return new s(viewInflate, zVar);
            case 2:
                return new op1.d(viewInflate, zVar);
            case 3:
                return new g(viewInflate, zVar);
            case 4:
                return new b0(viewInflate, zVar);
            case 5:
                return new op1.b(viewInflate, zVar);
            case 6:
                return new y(viewInflate, zVar);
            default:
                return null;
        }
    }
}
