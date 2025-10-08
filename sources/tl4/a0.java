package tl4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class a0 {

    /* renamed from: a */
    public final PopupWindow f365588a;

    /* renamed from: b */
    public final View f365589b;

    /* renamed from: c */
    public z f365590c;

    public a0(Context context, View view) {
        this.f365589b = view;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d_d, (ViewGroup) null);
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, false);
        this.f365588a = popupWindow;
        popupWindow.setClippingEnabled(false);
        viewInflate.findViewById(R.id.plc).setOnClickListener(new v(this));
        viewInflate.findViewById(R.id.pl_).setOnClickListener(new w(this));
        viewInflate.findViewById(R.id.plb).setOnClickListener(new x(this));
        viewInflate.findViewById(R.id.plk).setOnClickListener(new y(this));
    }
}
