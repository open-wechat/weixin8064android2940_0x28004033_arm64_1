package bb3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.uic.v4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class y implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ TextView f14068d;

    /* renamed from: e */
    public final /* synthetic */ MusicMvMakerUI f14069e;

    /* renamed from: f */
    public final /* synthetic */ TextView f14070f;

    public y(TextView textView, MusicMvMakerUI musicMvMakerUI, TextView textView2) {
        this.f14068d = textView;
        this.f14069e = musicMvMakerUI;
        this.f14070f = textView2;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Integer num = (Integer) obj;
        TextView textView = this.f14068d;
        TextView textView2 = this.f14070f;
        MusicMvMakerUI musicMvMakerUI = this.f14069e;
        if (num != null && num.intValue() == 0) {
            if (textView != null) {
                textView.setTextColor(musicMvMakerUI.getResources().getColor(R.color.BW_100_Alpha_0_8));
            }
            if (textView2 != null) {
                textView2.setTextColor(musicMvMakerUI.getResources().getColor(R.color.BW_100_Alpha_0_3));
            }
            MusicMvMakerUI.M6(musicMvMakerUI);
            return;
        }
        if (textView2 != null) {
            textView2.setTextColor(musicMvMakerUI.getResources().getColor(R.color.BW_100_Alpha_0_8));
        }
        if (textView != null) {
            textView.setTextColor(musicMvMakerUI.getResources().getColor(R.color.BW_100_Alpha_0_3));
        }
        int i16 = MusicMvMakerUI.f142053v;
        musicMvMakerUI.getClass();
        ArrayList arrayList = ((v4) d05.z.f207384a.a(musicMvMakerUI).a(v4.class)).f142676h.f143239o;
        boolean z16 = false;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((ya3.c) it.next()).f433456e != 0) {
                    z16 = true;
                    break;
                }
            }
        }
        musicMvMakerUI.T6(z16);
    }
}
