package hu1;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.s5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;
import tw4.t4;

/* loaded from: classes10.dex */
public final class g0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f265209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f265210e;

    public g0(h0 h0Var, Context context) {
        this.f265209d = h0Var;
        this.f265210e = context;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        cu1.h hVarMa;
        int itemId = menuItem.getItemId();
        h0 h0Var = this.f265209d;
        h0Var.getClass();
        Context context = this.f265210e;
        if (itemId == 0) {
            EmojiInfo emojiInfo = h0Var.f265211i;
            int i17 = emojiInfo.field_catalog;
            ht4.e0 e0Var = EmojiInfo.f183366z2;
            if (i17 == 17) {
                return;
            }
            ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            if (r4.f().c().X1(emojiInfo.getMd5()) == null) {
                ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                r4.f().c().R0(emojiInfo);
            }
            com.tencent.mm.feature.emoji.b0 b0Var = (com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class);
            if (b0Var != null && (hVarMa = b0Var.ma()) != null) {
                hVarMa.V(context, emojiInfo, h0Var.f383251a + 100000 + 1000000, h0Var.f383253c);
            }
            h0Var.c(3);
            return;
        }
        if (itemId == h0Var.f265213k) {
            EmojiInfo emojiInfo2 = h0Var.f265211i;
            if (x8.K0(emojiInfo2.getMd5())) {
                m2.s(h0Var.f265212j, "forward failed. emojiMsgWrap is null.", null);
                return;
            }
            new bx4.a().o(emojiInfo2.getMd5());
            ((com.tencent.mm.feature.emoji.b0) ((s5) n0.c(s5.class))).Ma(context, emojiInfo2.getMd5(), emojiInfo2);
            h0Var.c(1);
            return;
        }
        if (itemId != h0Var.f265215m) {
            if (itemId == h0Var.f265214l) {
                h0Var.c(5);
                int i18 = c4.f198366n;
                b4 b4Var = new b4(context);
                b4Var.f198357g = 2;
                b4Var.f198353c = context.getText(R.string.ggc);
                new lq.e(context, h0Var.f265211i, null, new d0(b4Var.c(), context, h0Var));
                return;
            }
            return;
        }
        Context context2 = this.f265210e;
        h0Var.getClass();
        if (qy1.d.g().l("clicfg_emoji_expose_config_switch_android", false, false, true)) {
            Bundle bundle = new Bundle();
            Bundle bundle2 = new Bundle();
            bundle.putString("appId", "wxalited4df4810a40b1d9ddc0cbea44d263fd9");
            bundle.putString("query", "{\"scene\":51}");
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(h0Var.f383258h);
            bundle2.putStringArrayList("k_outside_expose_proof_item_list", arrayList);
            if (x8.K0(h0Var.f383256f)) {
                bundle2.putString("k_username", h0Var.f383253c);
            } else {
                bundle2.putString("k_username", h0Var.f383256f);
            }
            bundle2.putLong("k_expose_msg_id", h0Var.f383257g);
            bundle2.putInt("k_expose_msg_type", 47);
            bundle.putBundle(WxaLiteAppInfo.KEY_EXTRA_DATA, bundle2);
            m2.j(h0Var.f265212j, "open liteapp:wxalited4df4810a40b1d9ddc0cbea44d263fd9,page:", null);
            i40.g0 g0Var = (i40.g0) n0.c(i40.g0.class);
            if (g0Var != null) {
                ((com.tencent.mm.feature.lite.i) g0Var).ae(context2, bundle, true, false, new e0(h0Var, context2));
            }
        } else {
            h0Var.a(context2);
        }
        h0Var.c(6);
    }
}
