package cl3;

import android.view.View;
import android.widget.Toast;
import com.tencent.mm.plugin.repairer.ui.RepairerFavDebugUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f24820d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24821e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RepairerFavDebugUI f24822f;

    public g0(String str, long j16, RepairerFavDebugUI repairerFavDebugUI) {
        this.f24820d = str;
        this.f24821e = j16;
        this.f24822f = repairerFavDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerFavDebugUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f24820d;
        if (x8.K0(str)) {
            Toast.makeText(this.f24822f.getContext(), "\u8be5\u6536\u85cf\u4e3a\u7a7a\uff1f\uff1f\uff1f", 1).show();
        } else {
            String strB = wk5.b0.b(str);
            String str2 = String.format("fav_info_%s.txt", Arrays.copyOf(new Object[]{Long.valueOf(this.f24821e)}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            qr.b1 b1Var = (qr.b1) bv4.n0.c(qr.b1.class);
            byte[] bytes = strB.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            ((l80.h) b1Var).Fa(str2, bytes, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerFavDebugUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
