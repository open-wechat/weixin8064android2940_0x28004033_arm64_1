package pd;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.input.m3;
import h31.h;

/* loaded from: classes12.dex */
public final class b extends FrameLayout implements m3 {

    /* renamed from: d */
    public View f326613d;

    public b(Context context) {
        super(context);
        c cVar = d.G;
        if (cVar != null) {
            ((h) cVar).getClass();
            LayoutInflater.from(getContext()).inflate(R.layout.d4w, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(context).inflate(R.layout.ex, (ViewGroup) this, true);
        }
        ((Button) findViewById(R.id.gl3)).setText(R.string.a1b);
        setClickable(true);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.m3
    public void a(boolean z16) {
        setVisibility(z16 ? 8 : 0);
    }

    public View b() {
        if (this.f326613d == null) {
            this.f326613d = findViewById(R.id.gl3);
        }
        return this.f326613d;
    }
}
