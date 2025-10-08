package com.tencent.mm.repairer.config.profile;

import as4.a;
import as4.b;
import com.tencent.mm.repairer.group.RepairerGroupProfile;
import com.tencent.mm.sdk.platformtools.y8;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import oh5.g;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/repairer/config/profile/RepairerConfigSendCardFromCard;", "Lur4/h;", "<init>", "()V", "as4/b", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class RepairerConfigSendCardFromCard extends h {

    /* renamed from: a, reason: collision with root package name */
    public static final b f181742a = new b(null);

    /* renamed from: b, reason: collision with root package name */
    public static final g f181743b = oh5.h.a(a.f9014d);

    @Override // ur4.g
    public String b() {
        return "RepairerConfig_SendCardFromCard";
    }

    @Override // ur4.g
    public String c() {
        return "\u964c\u751f\u4eba\u540d\u7247\u7ee7\u7eed\u8f6c\u53d1";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupProfile.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        int i17 = 1;
        if (!((i16 == 788529167 || i16 == 788529166) || c.a()) && !y8.b(z.f182623h)) {
            i17 = 0;
        }
        return Integer.valueOf(i17);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_send_card_from_card";
    }
}
