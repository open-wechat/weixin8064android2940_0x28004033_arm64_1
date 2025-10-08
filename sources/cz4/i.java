package cz4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f207143d;

    /* renamed from: e */
    public final /* synthetic */ o3 f207144e;

    public i(j jVar, o3 o3Var) {
        this.f207143d = jVar;
        this.f207144e = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageQueryOpenUIC$showSettingPermissionDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bz4.a.f18829a.e(105);
        j jVar = this.f207143d;
        View viewInflate = ad.b(jVar.getActivity()).inflate(R.layout.bmb, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        o3 o3Var = new o3(jVar.getActivity(), 0, 0, false, false);
        ((TextView) viewInflate.findViewById(R.id.czv)).setTextColor(jVar.getColor(R.color.a0c));
        ((TextView) viewInflate.findViewById(R.id.cza)).setTextColor(jVar.getColor(R.color.BW_0_Alpha_0_5));
        WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.cz7);
        weImageView.setIconColor(jVar.getColor(R.color.FG_0));
        o3Var.j(viewInflate);
        o3Var.A();
        weImageView.setOnClickListener(new e(o3Var, jVar));
        this.f207144e.z();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageQueryOpenUIC$showSettingPermissionDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
