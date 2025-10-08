package vp1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class j {

    /* renamed from: a */
    public final PopupWindow f385322a;

    /* renamed from: b */
    public final View f385323b;

    /* renamed from: c */
    public final i f385324c;

    public j(Context context, View view, i iVar) {
        this.f385324c = iVar;
        this.f385323b = view;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.a5l, (ViewGroup) null);
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, false);
        this.f385322a = popupWindow;
        popupWindow.setClippingEnabled(false);
        viewInflate.findViewById(R.id.plc).setOnClickListener(new e(this));
        viewInflate.findViewById(R.id.pl_).setOnClickListener(new f(this));
        viewInflate.findViewById(R.id.plb).setOnClickListener(new g(this));
        viewInflate.findViewById(R.id.plk).setOnClickListener(new h(this));
    }
}
