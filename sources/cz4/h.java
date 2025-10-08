package cz4;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f207116d;

    public h(j jVar) {
        this.f207116d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageQueryOpenUIC$showSettingPermissionDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bz4.a.f18829a.e(104);
        String string = rg0.j1.u().d().l(274436, "").toString();
        j jVar = this.f207116d;
        String string2 = jVar.getActivity().getString(R.string.gbc, com.tencent.mm.sdk.platformtools.k2.d(), string, "setting", 0, 0);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        c01.b.c(jVar.getActivity(), string2, 0, true);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageQueryOpenUIC$showSettingPermissionDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
