package sp3;

import com.tencent.mm.plugin.setting.ui.setting.permission.BaseSettingPermissionUI;
import di5.l;
import java.util.HashMap;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ HashMap f357905d;

    /* renamed from: e */
    public final /* synthetic */ BaseSettingPermissionUI f357906e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(HashMap map, BaseSettingPermissionUI baseSettingPermissionUI) {
        super(1);
        this.f357905d = map;
        this.f357906e = baseSettingPermissionUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x002e  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r8) throws java.lang.Exception {
        /*
            r7 = this;
            android.view.View r8 = (android.view.View) r8
            java.lang.String r0 = "it"
            kotlin.jvm.internal.o.g(r8, r0)
            boolean r0 = r8 instanceof com.tencent.mm.plugin.setting.ui.setting.view.SettingPermissionView
            r1 = 0
            if (r0 == 0) goto L10
            com.tencent.mm.plugin.setting.ui.setting.view.SettingPermissionView r8 = (com.tencent.mm.plugin.setting.ui.setting.view.SettingPermissionView) r8
            goto L11
        L10:
            r8 = r1
        L11:
            if (r8 == 0) goto L97
            java.lang.String r0 = r8.getPermission()
            java.util.HashMap r2 = r7.f357905d
            java.lang.Object r0 = r2.get(r0)
            java.util.List r0 = (java.util.List) r0
            r2 = 0
            if (r0 == 0) goto L2e
            java.lang.String r3 = r8.getBusiness()
            boolean r0 = r0.contains(r3)
            r3 = 1
            if (r0 != r3) goto L2e
            goto L2f
        L2e:
            r3 = r2
        L2f:
            com.tencent.mm.plugin.setting.ui.setting.permission.BaseSettingPermissionUI r0 = r7.f357906e
            java.lang.String r0 = r0.f151909e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "check permission:"
            r4.<init>(r5)
            java.lang.String r5 = r8.getPermission()
            r4.append(r5)
            java.lang.String r5 = ", business:"
            r4.append(r5)
            java.lang.String r6 = r8.getBusiness()
            r4.append(r6)
            java.lang.String r6 = ", ifInControl:"
            r4.append(r6)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r1)
            if (r3 != 0) goto L94
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            boolean r0 = vs4.c.a()
            if (r0 != 0) goto L6c
            r0 = 8
            r8.setVisibility(r0)
            goto L97
        L6c:
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "permission:"
            r1.<init>(r2)
            java.lang.String r2 = r8.getPermission()
            r1.append(r2)
            r1.append(r5)
            java.lang.String r8 = r8.getBusiness()
            r1.append(r8)
            java.lang.String r8 = " is not in controlSwitchMap"
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
            throw r0
        L94:
            r8.setVisibility(r2)
        L97:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: sp3.a.invoke(java.lang.Object):java.lang.Object");
    }
}
