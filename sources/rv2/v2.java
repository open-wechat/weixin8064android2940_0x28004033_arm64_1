package rv2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;

/* loaded from: classes6.dex */
public class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f349996d;

    public v2(w2 w2Var) {
        this.f349996d = w2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w2 w2Var = this.f349996d;
        View viewInflate = LayoutInflater.from(w2Var.getContext()).inflate(R.layout.bg6, (ViewGroup) w2Var, false);
        o9.i iVar = new o9.i(w2Var.getContext(), 0);
        iVar.setContentView(viewInflate);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.gio);
        wt0.d0.f417016a.b(imageView, "https://" + w9.a(R.string.fyh) + "/wechatgame/product/cdn/null/photo_3x_a59269f6.png", null, null);
        ((Button) viewInflate.findViewById(R.id.gip)).setOnClickListener(new r2(w2Var, iVar));
        iVar.show();
        w2Var.b(503, 1, null);
    }
}
