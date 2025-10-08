package d44;

import as.s;
import bs.a0;
import bv4.n0;
import c44.k;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.c7;
import com.tencent.mm.feature.emoji.ua;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.pluginsdk.model.g3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.smiley.w1;
import g44.b;
import g44.f;
import g44.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a extends j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f callback) {
        super(callback);
        o.g(callback, "callback");
    }

    @Override // g44.j
    public int a(MultiTaskInfo data) {
        o.g(data, "data");
        return data.field_type == 4 ? R.drawable.cfx : R.drawable.cg0;
    }

    @Override // g44.j
    public String b(MultiTaskInfo multiTaskInfo) {
        if (multiTaskInfo == null) {
            return "";
        }
        if (multiTaskInfo.field_type == 4) {
            String strR = is4.a.r(a3.f181960a, R.string.rn);
            o.f(strR, "getString(...)");
            return strR;
        }
        String strR2 = is4.a.r(a3.f181960a, R.string.rr);
        o.f(strR2, "getString(...)");
        return strR2;
    }

    @Override // g44.j
    public void c(b viewHolder) {
        o.g(viewHolder, "viewHolder");
        viewHolder.f236045e.setImageBitmap(null);
    }

    @Override // g44.j
    public void d(int i16, b viewHolder, k viewModel) {
        o.g(viewHolder, "viewHolder");
        o.g(viewModel, "viewModel");
        super.d(i16, viewHolder, viewModel);
        List list = viewModel.f19559d;
        if (((MultiTaskInfo) ((ArrayList) list).get(i16)).field_type == 4) {
            a0 a0Var = (a0) n0.c(a0.class);
            String string = ((MultiTaskInfo) ((ArrayList) list).get(i16)).E0().getString(4);
            ((s) a0Var).getClass();
            g3.n(string, false);
        }
        ((ua) ((c7) n0.c(c7.class))).getClass();
        w1 w1VarGa = w1.ga();
        viewHolder.itemView.getContext();
        viewHolder.f236046f.setText(w1VarGa.sa(((MultiTaskInfo) ((ArrayList) list).get(i16)).E0().getString(1), true));
    }
}
