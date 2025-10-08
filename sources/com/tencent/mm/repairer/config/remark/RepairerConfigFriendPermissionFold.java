package com.tencent.mm.repairer.config.remark;

import bs4.a;
import com.tencent.mm.repairer.group.RepairerGroupRemark;
import com.tencent.mm.sdk.platformtools.z;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/repairer/config/remark/RepairerConfigFriendPermissionFold;", "Lur4/c;", "<init>", "()V", "bs4/a", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigFriendPermissionFold extends c {
    static {
        new a(null);
    }

    @Override // ur4.g
    public String b() {
        return "RepairerConfig_FriendPermissionFold";
    }

    @Override // ur4.g
    public String c() {
        return "\u3010Profile \u6539\u9020\u3011\u670b\u53cb\u6743\u9650\u6536\u7eb3\u89c4\u5219";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupRemark.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        boolean z16 = true;
        if (!(i16 == 788529167 || i16 == 788529166) && !vs4.c.a()) {
            z16 = false;
        }
        return Integer.valueOf(z16 ? 2 : 0);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_friend_permission_fold";
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u4e0d\u6536\u7eb3\u5168\u5c4f", "\u4e0d\u6536\u7eb3\u534a\u5c4f", "\u6536\u7eb3");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", "1", "2");
    }
}
