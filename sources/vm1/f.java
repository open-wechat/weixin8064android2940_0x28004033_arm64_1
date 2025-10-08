package vm1;

import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.s20;

/* loaded from: classes13.dex */
public class f extends a {

    /* renamed from: g, reason: collision with root package name */
    public TextView f384607g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f384608h;

    @Override // vm1.a, vm1.j
    public void d(boolean z16, boolean z17) {
    }

    @Override // vm1.a
    public void g() {
        this.f384608h = (TextView) this.f384583c.findViewById(R.id.b7t);
        this.f384607g = (TextView) this.f384583c.findViewById(R.id.bc7);
    }

    @Override // vm1.a
    public void h() {
        if (this.f384581a.x0().f397578s == null || this.f384581a.x0().f397578s.size() <= 0) {
            return;
        }
        s20 s20Var = (s20) this.f384581a.x0().f397578s.get(0);
        TextView textView = this.f384585e;
        if (textView != null) {
            textView.setText(s20Var.f409521d);
        }
        if (this.f384607g != null) {
            if (TextUtils.isEmpty(s20Var.f409522e)) {
                this.f384607g.setVisibility(8);
            } else {
                this.f384607g.setText(s20Var.f409522e);
            }
        }
        if (this.f384608h != null) {
            if (TextUtils.isEmpty(s20Var.f409523f)) {
                this.f384608h.setVisibility(8);
            } else {
                this.f384608h.setText(s20Var.f409523f);
            }
        }
    }
}
