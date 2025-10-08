package y62;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class iw implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rw f430939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f430940e;

    public iw(rw rwVar, int i16) {
        this.f430939d = rwVar;
        this.f430940e = i16;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        rw rwVar = this.f430939d;
        TextView textViewQ3 = rwVar.Q3();
        if (textViewQ3 != null) {
            textViewQ3.setVisibility(8);
        }
        TextView textView = (TextView) rwVar.findViewById(R.id.hp5);
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = (TextView) rwVar.findViewById(R.id.hp5);
        if (textView2 == null) {
            return;
        }
        textView2.setText("+" + this.f430940e);
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        rw rwVar = this.f430939d;
        TextView textViewQ3 = rwVar.Q3();
        if (textViewQ3 != null) {
            textViewQ3.setVisibility(0);
        }
        TextView textView = (TextView) rwVar.findViewById(R.id.hp5);
        if (textView != null) {
            textView.setVisibility(8);
        }
        MMPAGView mMPAGViewO3 = rwVar.O3();
        if (mMPAGViewO3 != null) {
            mMPAGViewO3.i(this);
        }
    }

    @Override // s65.v1
    public void d(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
