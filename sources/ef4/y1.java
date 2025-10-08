package ef4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;
import java.util.Arrays;
import java.util.LinkedList;
import tw4.o4;
import wq4.fz3;

/* loaded from: classes3.dex */
public final class y1 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f221124d;

    /* renamed from: e */
    public final /* synthetic */ WeCoinIncomeDetailView f221125e;

    public y1(LinkedList linkedList, WeCoinIncomeDetailView weCoinIncomeDetailView) {
        this.f221124d = linkedList;
        this.f221125e = weCoinIncomeDetailView;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        int i16 = 0;
        for (Object obj : this.f221124d) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            int integer = ((fz3) obj).getInteger(0);
            WeCoinIncomeDetailView weCoinIncomeDetailView = this.f221125e;
            String string = integer == 1 ? weCoinIncomeDetailView.getContext().getString(R.string.lpn) : weCoinIncomeDetailView.getContext().getString(R.string.lpo);
            kotlin.jvm.internal.o.d(string);
            AppCompatActivity context = weCoinIncomeDetailView.getContext();
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(r3.getLong(2) / 100.0d)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            g4Var.o(i16, string, context.getString(R.string.lpm, str));
            i16 = i17;
        }
    }
}
