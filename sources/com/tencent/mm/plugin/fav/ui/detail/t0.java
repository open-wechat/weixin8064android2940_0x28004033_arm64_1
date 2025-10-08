package com.tencent.mm.plugin.fav.ui.detail;

import android.view.View;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import dl.dq;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import wq4.zk0;

/* loaded from: classes13.dex */
public class t0 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavoriteImgDetailUI f95193d;

    public t0(FavoriteImgDetailUI favoriteImgDetailUI) {
        this.f95193d = favoriteImgDetailUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws NoSuchAlgorithmException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/detail/FavoriteImgDetailUI$6", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        zk0 zk0Var = (zk0) view.getTag();
        FavoriteImgDetailUI favoriteImgDetailUI = this.f95193d;
        x0 x0Var = (x0) favoriteImgDetailUI.f95044q.get(zk0Var.T);
        FavoriteImgDetailUI.O6(favoriteImgDetailUI, x0Var);
        if (!x0Var.f95212d) {
            favoriteImgDetailUI.getClass();
            RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
            String strX = vz1.o1.x(x0Var.f95209a);
            dq dqVar = recogQBarOfImageFileEvent.f52008g;
            dqVar.f212628b = strX;
            dqVar.f212627a = System.currentTimeMillis();
            dqVar.f212632f = 2;
            recogQBarOfImageFileEvent.e();
            x0Var.f95212d = true;
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteImgDetailUI$6", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
