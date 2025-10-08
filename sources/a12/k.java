package a12;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.fav.ui.FavoriteIndexUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import vz1.o1;

/* loaded from: classes10.dex */
public class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f471d;

    public k(n nVar) {
        this.f471d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/widget/FavHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f471d;
        int i16 = nVar.f484n;
        if (i16 == 1 || i16 == 3) {
            m2.j("MicroMsg.FavHeaderView", "click clear fav item", null);
            m mVar = nVar.f480g;
            if (mVar != null) {
                FavoriteIndexUI favoriteIndexUI = (FavoriteIndexUI) mVar;
                favoriteIndexUI.getClass();
                Intent intent = new Intent();
                intent.putExtra("key_enter_fav_cleanui_from", 0);
                o1.C0(favoriteIndexUI.getContext(), ".ui.FavCleanUI", intent, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
