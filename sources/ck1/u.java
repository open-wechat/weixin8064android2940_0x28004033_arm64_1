package ck1;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.BrandServiceIndexUI;
import com.tencent.mm.plugin.brandservice.ui.BrandServiceLocalSearchUI;
import sb0.e3;

/* loaded from: classes7.dex */
public class u implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BrandServiceIndexUI f24553d;

    public u(BrandServiceIndexUI brandServiceIndexUI) {
        this.f24553d = brandServiceIndexUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws ClassNotFoundException {
        BrandServiceIndexUI brandServiceIndexUI = this.f24553d;
        if (brandServiceIndexUI.f88565n) {
            Intent intent = new Intent(brandServiceIndexUI, (Class<?>) BrandServiceLocalSearchUI.class);
            intent.putExtra("is_return_result", brandServiceIndexUI.f88565n);
            intent.putExtra("intent_service_type", brandServiceIndexUI.f88561g);
            intent.addFlags(67108864);
            brandServiceIndexUI.startActivityForResult(intent, 1);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("intent_service_type", brandServiceIndexUI.f88561g);
            intent2.putExtra("detail_type", -7);
            int i16 = brandServiceIndexUI.f88561g;
            if (i16 == 251658241 || i16 == 0) {
                intent2.putExtra("Search_Scene", 7);
                intent2.putExtra("key_search_bar_title_suffix", brandServiceIndexUI.getString(R.string.o6b));
            } else if (i16 == 1) {
                intent2.putExtra("Search_Scene", 6);
                intent2.putExtra("key_search_bar_title_suffix", brandServiceIndexUI.getString(R.string.o6c));
            }
            ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
            es2.n.p(brandServiceIndexUI, ".ui.FTSBizDetailUI", intent2);
            ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
            mh4.l2.o();
        }
        return true;
    }
}
