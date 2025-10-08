package rd1;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.report.g2;
import com.tencent.mm.plugin.appbrand.report.s0;
import java.util.Map;

/* loaded from: classes8.dex */
public final class u extends q {

    /* renamed from: i */
    public final String f344443i;

    /* renamed from: m */
    public final String f344444m;

    /* renamed from: n */
    public final String f344445n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, Map params, di5.l onViewCreated) {
        super(context);
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(onViewCreated, "onViewCreated");
        View.inflate(context, R.layout.dm9, this);
        View viewFindViewById = findViewById(R.id.fg9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        setIcon((ImageView) viewFindViewById);
        setMOnViewCreated(onViewCreated);
        this.f344443i = String.valueOf(params.get("key_appid"));
        this.f344444m = String.valueOf(params.get("key_page_path"));
        this.f344445n = String.valueOf(params.get("key_session_buffer"));
        a(String.valueOf(params.get("key_img_url")), false);
        a(String.valueOf(params.get("key_img_url_dark")), true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        g2 g2Var = (g2) bv4.n0.c(g2.class);
        String str = this.f344443i;
        if (str == null) {
            kotlin.jvm.internal.o.o("appId");
            throw null;
        }
        String str2 = this.f344444m;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("pagePath");
            throw null;
        }
        String str3 = this.f344445n;
        if (str3 == null) {
            kotlin.jvm.internal.o.o("sessionBuffer");
            throw null;
        }
        ((com.tencent.mm.plugin.appbrand.trade.a) g2Var).getClass();
        s0.f(str, str2, str3, 1, 1);
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        g2 g2Var = (g2) bv4.n0.c(g2.class);
        String str = this.f344443i;
        if (str == null) {
            kotlin.jvm.internal.o.o("appId");
            throw null;
        }
        String str2 = this.f344444m;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("pagePath");
            throw null;
        }
        String str3 = this.f344445n;
        if (str3 == null) {
            kotlin.jvm.internal.o.o("sessionBuffer");
            throw null;
        }
        ((com.tencent.mm.plugin.appbrand.trade.a) g2Var).getClass();
        s0.f(str, str2, str3, 2, 1);
        return super.onTouchEvent(motionEvent);
    }
}
