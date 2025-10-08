package ei4;

import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public class a implements ci4.n {

    /* renamed from: a, reason: collision with root package name */
    public final fi4.d f221702a;

    /* renamed from: b, reason: collision with root package name */
    public final ci4.m f221703b;

    public a(fi4.d data) {
        o.g(data, "data");
        this.f221702a = data;
        this.f221703b = ci4.m.f23924g;
    }

    @Override // ci4.n
    public void b(h3 holder) {
        TextView textView;
        o.g(holder, "holder");
        n nVar = holder instanceof n ? (n) holder : null;
        if (nVar == null || (textView = (TextView) ((oh5.n) ((ji4.d) nVar).f280258d).getValue()) == null) {
            return;
        }
        textView.setText(this.f221702a.getTitle());
    }

    @Override // ci4.n
    public ci4.m getType() {
        return this.f221703b;
    }

    @Override // gi4.g
    public String v() {
        return "box-title-" + this.f221702a.getTitle();
    }

    @Override // gi4.g
    public void w() {
    }
}
