package bh2;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import j42.a0;
import kotlin.jvm.internal.o;
import md2.j4;
import oh5.f0;
import pp2.f5;
import qh2.x;
import wq4.jp1;
import wq4.mj;

/* loaded from: classes2.dex */
public final class m {

    /* renamed from: a */
    public static final m f15936a = new m();

    public final void a(Context context, FinderItem finderItem, String username, int i16) {
        f0 f0Var;
        o.g(context, "context");
        o.g(finderItem, "finderItem");
        o.g(username, "username");
        mj mjVarE = a0.e(finderItem);
        if (mjVarE != null) {
            String string = mjVarE.getString(0);
            if (string == null || string.length() == 0) {
                m2.e("NewSquareUtil", "jumpProfile: error username is null, feedId=".concat(v.t(finderItem.getId())), null);
                return;
            }
            j4 j4Var = j4.f304079a;
            String string2 = mjVarE.getString(0);
            if (string2 == null) {
                string2 = "";
            }
            jp1 liveInfo = finderItem.getLiveInfo();
            j4Var.G(string2, "", context, 0L, liveInfo != null ? v.t(liveInfo.getLong(0)) : "", 0);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            Intent intent = new Intent();
            ((vf2.k) ((dc5.g) n0.c(dc5.g.class))).getClass();
            x xVar = x.f337126a;
            intent.putExtra("key_click_tab_context_id", x.f337131f);
            intent.putExtra("finder_username", username);
            intent.putExtra("key_from_comment_scene", i16);
            f5 f5Var = (f5) n0.c(f5.class);
            ((vf2.k) ((dc5.g) n0.c(dc5.g.class))).getClass();
            ((w6) f5Var).Zb(x.f337127b, intent);
            ((j0) n0.c(j0.class)).pe(context, intent);
        }
        m2.j("FinderLiveSquareTabLifeCycleReport", "enterProfile", null);
        hg2.a.f261458d = "page_profile";
    }
}
