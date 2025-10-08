package xy0;

import android.content.Context;
import android.view.View;
import com.tencent.mm.picker.base.view.WheelView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public class e extends d implements View.OnClickListener {

    /* renamed from: p */
    public final i f428315p;

    /* renamed from: q */
    public final Context f428316q;

    public e(Context context) {
        super(context);
        this.f428315p = new i();
        this.f428316q = context;
    }

    @Override // xy0.d
    public boolean c() {
        this.f428309g.getClass();
        return false;
    }

    public WheelView d() {
        i iVar = this.f428315p;
        if (iVar.f428323a == null) {
            iVar.f428323a = new WheelView(this.f428316q);
        }
        return iVar.f428323a;
    }

    public void e() {
        if (this.f428309g.f387154a != null) {
            this.f428309g.f387154a.a(this.f428315p.f428324b.getCurrentItem());
        }
    }

    public void f(List list) {
        i iVar = this.f428315p;
        iVar.f428325c = list;
        iVar.f428324b.setAdapter(new py0.a(list));
        iVar.f428324b.setCurrentItem(0);
        iVar.f428324b.setIsOptions(true);
        h hVar = new h(iVar);
        if (list != null) {
            iVar.f428324b.setOnItemSelectedListener(hVar);
        }
        int i16 = this.f428309g.f387158e;
        if (iVar.f428325c != null) {
            iVar.f428324b.setCurrentItem(i16);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/picker/view/OptionsPickerView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (((String) view.getTag()).equals("submit")) {
            e();
        }
        a();
        ie0.a.h(this, "com/tencent/mm/picker/view/OptionsPickerView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
