package vl3;

import android.view.View;
import android.widget.CheckBox;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f384346d;

    /* renamed from: e */
    public final /* synthetic */ s0 f384347e;

    /* renamed from: f */
    public final /* synthetic */ s f384348f;

    /* renamed from: g */
    public final /* synthetic */ int f384349g;

    public r(g gVar, s0 s0Var, s sVar, int i16) {
        this.f384346d = gVar;
        this.f384347e = s0Var;
        this.f384348f = sVar;
        this.f384349g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/data/RingtoneHistorySelectTingConverter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f384346d;
        gVar.f384329h = !gVar.f384329h;
        ((CheckBox) this.f384347e.n(R.id.btf)).setChecked(gVar.f384329h);
        this.f384348f.f384350e.invoke(Integer.valueOf(this.f384349g), gVar);
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/data/RingtoneHistorySelectTingConverter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
