package h15;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import tw4.d5;

/* loaded from: classes7.dex */
public class c extends d5 {

    /* renamed from: c, reason: collision with root package name */
    public long f258078c;

    /* renamed from: d, reason: collision with root package name */
    public final q3 f258079d;

    public c(View view) {
        super(view);
        this.f258078c = 3000L;
        this.f258079d = new b(this);
    }

    public static c a(Context context, String str, long j16, boolean z16) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d1d, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.f43533oe3);
        if (str == null) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
        }
        c cVar = new c(viewInflate);
        cVar.setFocusable(false);
        cVar.setContentView(viewInflate);
        cVar.setWidth(-1);
        if (z16) {
            cVar.setHeight(-1);
        } else {
            cVar.setHeight(-2);
        }
        cVar.setAnimationStyle(R.style.f50137rn);
        cVar.f258078c = j16;
        return cVar;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i16, int i17) {
        super.showAsDropDown(view, i16, i17);
        q3 q3Var = this.f258079d;
        q3Var.removeMessages(256);
        q3Var.sendEmptyMessageDelayed(256, this.f258078c);
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View view, int i16, int i17, int i18) {
        super.showAtLocation(view, i16, i17, i18);
        q3 q3Var = this.f258079d;
        q3Var.removeMessages(256);
        q3Var.sendEmptyMessageDelayed(256, this.f258078c);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        super.showAsDropDown(view);
        q3 q3Var = this.f258079d;
        q3Var.removeMessages(256);
        q3Var.sendEmptyMessageDelayed(256, this.f258078c);
    }
}
