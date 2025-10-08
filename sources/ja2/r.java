package ja2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import wq4.th1;

/* loaded from: classes3.dex */
public final class r implements RecyclerView.a {

    /* renamed from: d */
    public final /* synthetic */ h0 f278908d;

    public r(h0 h0Var) {
        this.f278908d = h0Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void V1(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void h2(View view) throws JSONException {
        FinderContact finderContact;
        String username;
        FinderContact finderContact2;
        String username2;
        FinderContact finderContact3;
        String username3;
        FinderContact finderContact4;
        String username4;
        kotlin.jvm.internal.o.g(view, "view");
        h0 h0Var = this.f278908d;
        int iT0 = h0Var.E.t0(view);
        if (h0Var.f278842g.size() <= iT0) {
        }
        Object obj = h0Var.f278842g.get(iT0);
        ga2.b bVar = obj instanceof ga2.b ? (ga2.b) obj : null;
        if (bVar == null) {
            m2.s("FinderLiveMicAnchorWidget", " dataList[position] is not FinderLiveMicAnchorWidgetConvertData", null);
            return;
        }
        int iH = ((c75.c) h0Var.f278842g.get(iT0)).h();
        if (iH == 2) {
            if (h0Var.C) {
                h0Var.C = false;
                qa2.s.d(qa2.s.f334078a, yc2.m2.X, h0Var.f278856x, null, null, 12, null);
                return;
            }
            return;
        }
        if (iH == 3) {
            th1 th1Var = bVar.f236964d;
            if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null || (username = finderContact.getUsername()) == null) {
                return;
            }
            h0Var.f278858z.add(username);
            return;
        }
        if (iH == 6) {
            th1 th1Var2 = bVar.f236964d;
            if (th1Var2 == null || (finderContact2 = (FinderContact) th1Var2.getCustom(0)) == null || (username2 = finderContact2.getUsername()) == null) {
                return;
            }
            h0Var.A.add(username2);
            return;
        }
        switch (iH) {
            case 9:
                th1 th1Var3 = bVar.f236964d;
                if (th1Var3 != null && (finderContact3 = (FinderContact) th1Var3.getCustom(0)) != null && (username3 = finderContact3.getUsername()) != null) {
                    h0Var.B.add(username3);
                    break;
                }
                break;
            case 10:
                h0Var.k();
                break;
            case 11:
                th1 th1Var4 = bVar.f236964d;
                if (th1Var4 != null && (finderContact4 = (FinderContact) th1Var4.getCustom(0)) != null && (username4 = finderContact4.getUsername()) != null) {
                    h0Var.f278858z.add(username4);
                    break;
                }
                break;
        }
    }
}
