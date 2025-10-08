package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.LinkedList;
import wq4.lk2;

/* loaded from: classes2.dex */
public final class v9 implements pp2.x8 {
    @Override // pp2.x8
    public boolean a(lk2 ctrInfo) {
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        if (ctrInfo.f404135e == 28) {
            LinkedList show_infos = ctrInfo.f404137g;
            kotlin.jvm.internal.o.f(show_infos, "show_infos");
            if (!show_infos.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTransform", "initPostRecordTemplateRedDotListener >> addRedDotCtrlInfo show info is not empty", null);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_POST_RECORD_TEMPLATE_NEW_TIPS_INT, 1);
                ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().R0("ProfileActionSheetPublish", new int[]{1023});
                ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().R0("PersonalCenterActionSheetPost", new int[]{1023});
                ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().R0("ProfilePublish", new int[]{1023});
                ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().R0("TLCamera", new int[]{1023});
                b32.s1 s1VarB = b32.h.f11556a.b(ctrInfo.f404144q);
                if (s1VarB != null && s1VarB.P0()) {
                    ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("ProfileActionSheetPublish");
                    ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("PersonalCenterActionSheetPost");
                    ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("ProfilePublish");
                    ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("TLCamera");
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTransform", "initPostRecordTemplateRedDotListener >> addRedDotCtrlInfo show info is empty", null);
            }
        }
        return false;
    }
}
