package rd1;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.report.g2;
import com.tencent.mm.plugin.appbrand.report.s0;
import java.util.Map;

/* loaded from: classes8.dex */
public final class w extends q {

    /* renamed from: i */
    public final String f344447i;

    /* renamed from: m */
    public final TextView f344448m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, Map params, di5.l onViewCreated) {
        super(context);
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(onViewCreated, "onViewCreated");
        View.inflate(context, R.layout.dn, this);
        View viewFindViewById = findViewById(R.id.hri);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        setIcon((ImageView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.hrj);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f344448m = textView;
        this.f344447i = String.valueOf(params.get("key_appid"));
        textView.setText(String.valueOf(params.get("key_content")));
        setMOnViewCreated(onViewCreated);
        a(String.valueOf(params.get("key_img_url")), false);
        a(String.valueOf(params.get("key_img_url_dark")), true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        if (((g2) bv4.n0.c(g2.class)) != null) {
            String str = this.f344447i;
            if (str == null) {
                kotlin.jvm.internal.o.o("appId");
                throw null;
            }
            s0.k(str, 1, 5, 3);
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (((g2) bv4.n0.c(g2.class)) != null) {
            String str = this.f344447i;
            if (str == null) {
                kotlin.jvm.internal.o.o("appId");
                throw null;
            }
            s0.k(str, 2, 5, 3);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // rd1.q
    public void setColor(int i16) {
        if (getMStyleColor() == i16) {
            return;
        }
        TextView textView = this.f344448m;
        if (i16 == -1) {
            textView.setTextColor(-1);
        } else {
            textView.setTextColor(-16777216);
        }
        b(i16);
        setMStyleColor(i16);
    }
}
