package gx4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.OnLayoutChangedLinearLayout;
import java.util.Iterator;
import y45.p2;

/* loaded from: classes9.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f256953d;

    public c(l lVar) {
        this.f256953d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar = this.f256953d;
        lVar.f256986x = lVar.f256969d.getController().f199262t0;
        if (!lVar.f256976n) {
            m2.e("ChattingCompat", "start chatting but last chatting does't be close!", null);
            lVar.b();
        }
        boolean zIsFinishing = lVar.f256969d.isFinishing();
        k kVar = k.ACTIVITY_PAUSE;
        if (!zIsFinishing) {
            if (!(lVar.f256982t == kVar) && lVar.f256976n) {
                lVar.f256976n = false;
                Iterator it = lVar.f256984v.iterator();
                while (it.hasNext()) {
                    ((wm.q) it.next()).I4();
                }
                Intent intentPutExtra = new Intent().putExtra("Chat_User", lVar.f256979q);
                intentPutExtra.putExtra("Chat_Self", lVar.f256980r);
                Bundle bundle = lVar.f256981s;
                if (bundle != null) {
                    intentPutExtra.putExtras(bundle);
                }
                intentPutExtra.putExtra("img_gallery_enter_from_chatting_ui", true);
                lVar.f256971f.getArguments().putAll(c2.e(intentPutExtra));
                l.a(lVar, false);
                View view = lVar.f256971f.getView();
                (view != null ? (OnLayoutChangedLinearLayout) view.findViewById(R.id.bkb) : null).setOnChattingLayoutChangedListener(lVar.A);
                lVar.f256974i.setTranslationX((lVar.d().getDecorView().getWidth() == 0 ? lVar.f256969d.getResources().getDisplayMetrics().widthPixels : lVar.d().getDecorView().getWidth()) - 0.1f);
                lVar.f256974i.setVisibility(0);
                p2.d(lVar);
                return;
            }
        }
        m2.s("ChattingCompat", "[startChattingRunnable] pass! isPause:%s mChattingClosed:%s", Boolean.valueOf(lVar.f256982t == kVar), Boolean.valueOf(lVar.f256976n));
        lVar.f256978p = true;
    }
}
