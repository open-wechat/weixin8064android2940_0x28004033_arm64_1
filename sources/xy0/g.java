package xy0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.picker.base.view.WheelView;
import com.tencent.mm.ui.kk;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import ty0.a$$a;

/* loaded from: classes14.dex */
public class g extends d implements View.OnClickListener {

    /* renamed from: p */
    public final n f428318p;

    /* renamed from: q */
    public final Context f428319q;

    /* renamed from: r */
    public final String f428320r;

    /* renamed from: s */
    public boolean f428321s;

    public g(Context context) {
        super(context);
        this.f428320r = "TimePickerView";
        this.f428321s = false;
        this.f428318p = new n(context);
        this.f428319q = context;
    }

    @Override // xy0.d
    public boolean c() {
        this.f428309g.getClass();
        return false;
    }

    public View d() {
        n nVar = this.f428318p;
        if (nVar.f428332a == null) {
            View viewInflate = LayoutInflater.from(this.f428319q).inflate(R.layout.byu, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.o8w);
            ((ViewGroup) viewInflate).removeView(linearLayout);
            linearLayout.setBackgroundColor(-1);
            nVar.f428332a = linearLayout;
        }
        return nVar.f428332a;
    }

    public List e() {
        return this.f428318p.e();
    }

    public void f() throws ParseException {
        if (this.f428309g.f387155b != null) {
            try {
                this.f428309g.f387155b.a(n.C.parse(this.f428318p.d()));
            } catch (ParseException e16) {
                kk.d(this.f428320r, e16, "", new Object[0]);
            }
        }
    }

    public void g(float f16) {
        n nVar = this.f428318p;
        if (nVar != null) {
            nVar.f428335d.setDividerHeight(f16);
            nVar.f428336e.setDividerHeight(f16);
            nVar.f428337f.setDividerHeight(f16);
            nVar.f428333b.setDividerHeight(f16);
            nVar.f428334c.setDividerHeight(f16);
            nVar.f428338g.setDividerHeight(f16);
        }
    }

    public void h(int i16, int i17, int i18, int i19) {
        n nVar = this.f428318p;
        nVar.f428335d.setPadding(i16, i17, i18, i19);
        nVar.f428336e.setPadding(i16, i17, i18, i19);
        nVar.f428337f.setPadding(i16, i17, i18, i19);
        nVar.f428333b.setPadding(i16, i17, i18, i19);
        nVar.f428334c.setPadding(i16, i17, i18, i19);
        nVar.f428338g.setPadding(i16, i17, i18, i19);
    }

    public void i() {
        n nVar = this.f428318p;
        WheelView[] wheelViewArr = {nVar.f428333b, nVar.f428334c, nVar.f428335d, nVar.f428336e, nVar.f428337f, nVar.f428338g};
        for (int i16 = 0; i16 < 6; i16++) {
            wheelViewArr[i16].a();
        }
        WheelView wheelView = nVar.f428333b;
        Runnable runnable = wheelView.f68205m;
        wheelView.removeCallbacks(runnable);
        wheelView.postDelayed(runnable, 200L);
        Runnable runnable2 = wheelView.f68205m;
        wheelView.removeCallbacks(runnable2);
        ((a$$a) runnable2).run();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ParseException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/picker/view/TimePickerView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (((String) view.getTag()).equals("submit")) {
            i();
            f();
        }
        a();
        ie0.a.h(this, "com/tencent/mm/picker/view/TimePickerView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public g(Context context, boolean z16) {
        super(context);
        this.f428320r = "TimePickerView";
        this.f428321s = false;
        this.f428318p = new n(context, z16);
        this.f428319q = context;
    }
}
