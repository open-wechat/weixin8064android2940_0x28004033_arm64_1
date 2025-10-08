package b13;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class h implements c {

    /* renamed from: d, reason: collision with root package name */
    public final View f11005d;

    /* renamed from: e, reason: collision with root package name */
    public String f11006e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f11007f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f11008g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageButton f11009h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewGroup f11010i;

    public h(c13.h hVar, Context context) {
        View viewFindViewById = ((Activity) context).findViewById(R.id.in_);
        this.f11007f = (TextView) viewFindViewById.findViewById(R.id.in8);
        this.f11008g = (TextView) viewFindViewById.findViewById(R.id.in9);
        this.f11009h = (ImageButton) viewFindViewById.findViewById(R.id.inh);
        this.f11010i = (ViewGroup) viewFindViewById.findViewById(R.id.ini);
        this.f11005d = viewFindViewById;
    }

    @Override // b13.c
    public String getPreText() {
        return "";
    }

    @Override // b13.c
    public void setText(String str) {
        View view = this.f11005d;
        view.getWidth();
        view.getHeight();
        if (str != null && !str.equals("")) {
            this.f11008g.setText(str);
        }
        String str2 = this.f11006e;
        TextView textView = this.f11007f;
        if (str2 == null || str2.equals("")) {
            textView.setText(R.string.ggg);
        } else {
            textView.setText(this.f11006e);
        }
        View view2 = this.f11005d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/NewItemOverlay", "initInfo", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/location/ui/NewItemOverlay", "initInfo", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.invalidate();
    }
}
