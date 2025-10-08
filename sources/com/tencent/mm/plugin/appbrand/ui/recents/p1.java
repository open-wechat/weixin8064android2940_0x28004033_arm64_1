package com.tencent.mm.plugin.appbrand.ui.recents;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class p1 extends d2 {
    public p1(ArrayList arrayList, ArrayList arrayList2) {
        super(arrayList, arrayList2);
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        List list = this.f84836a;
        if (!(list.get(i16) instanceof AppBrandRecentTaskInfo)) {
            return true;
        }
        AppBrandRecentTaskInfo appBrandRecentTaskInfo = (AppBrandRecentTaskInfo) list.get(i16);
        AppBrandRecentTaskInfo appBrandRecentTaskInfo2 = (AppBrandRecentTaskInfo) this.f84837b.get(i17);
        long j16 = appBrandRecentTaskInfo.f71963p;
        long j17 = appBrandRecentTaskInfo2.f71963p;
        if (appBrandRecentTaskInfo.B == appBrandRecentTaskInfo2.B) {
            boolean z16 = x8.f182599a;
            String str = appBrandRecentTaskInfo.f71950y;
            if (str == null) {
                str = "";
            }
            if (str.equals(appBrandRecentTaskInfo2.f71950y)) {
                String str2 = appBrandRecentTaskInfo.f71949x;
                if ((str2 != null ? str2 : "").equals(appBrandRecentTaskInfo2.f71949x)) {
                    boolean z17 = appBrandRecentTaskInfo2.f71965r;
                    boolean z18 = appBrandRecentTaskInfo.f71965r;
                    if (z18 == z17 && (!z18 || ym5.l.c(appBrandRecentTaskInfo.f71966s, appBrandRecentTaskInfo2.f71966s))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        List list = this.f84836a;
        Class<?> cls = list.get(i16).getClass();
        List list2 = this.f84837b;
        if (!cls.equals(list2.get(i17).getClass()) || !(list.get(i16) instanceof AppBrandRecentTaskInfo)) {
            return false;
        }
        AppBrandRecentTaskInfo appBrandRecentTaskInfo = (AppBrandRecentTaskInfo) list.get(i16);
        AppBrandRecentTaskInfo appBrandRecentTaskInfo2 = (AppBrandRecentTaskInfo) list2.get(i17);
        return appBrandRecentTaskInfo.A == appBrandRecentTaskInfo2.A && appBrandRecentTaskInfo.f71948w.equals(appBrandRecentTaskInfo2.f71948w);
    }

    @Override // androidx.recyclerview.widget.b0
    public Object c(int i16, int i17) {
        List list = this.f84836a;
        if (i16 >= list.size()) {
            return null;
        }
        Bundle bundle = new Bundle();
        if (list.get(i16) instanceof AppBrandRecentTaskInfo) {
            AppBrandRecentTaskInfo appBrandRecentTaskInfo = (AppBrandRecentTaskInfo) list.get(i16);
            AppBrandRecentTaskInfo appBrandRecentTaskInfo2 = (AppBrandRecentTaskInfo) this.f84837b.get(i17);
            boolean z16 = appBrandRecentTaskInfo.B;
            boolean z17 = appBrandRecentTaskInfo2.B;
            if (z16 != z17) {
                bundle.putBoolean("star", z17);
            }
            boolean z18 = x8.f182599a;
            String str = appBrandRecentTaskInfo.f71950y;
            if (str == null) {
                str = "";
            }
            String str2 = appBrandRecentTaskInfo2.f71950y;
            if (!str.equals(str2 == null ? "" : str2)) {
                bundle.putString("icon", str2);
            }
            String str3 = appBrandRecentTaskInfo.f71949x;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = appBrandRecentTaskInfo2.f71949x;
            if (!str3.equals(str4 == null ? "" : str4)) {
                bundle.putString("nick_name", str4);
            }
            String str5 = appBrandRecentTaskInfo.f71966s;
            if (str5 == null) {
                str5 = "";
            }
            String str6 = appBrandRecentTaskInfo2.f71966s;
            if (!str5.equals(str6 == null ? "" : str6)) {
                bundle.putString("third_party_app_using_desc", str6);
            }
            boolean z19 = appBrandRecentTaskInfo.f71965r;
            boolean z26 = appBrandRecentTaskInfo2.f71965r;
            if (z19 != z26) {
                bundle.putInt("used_in_third_party_app", z26 ? 1 : 0);
                if (!z26) {
                    bundle.putString("third_party_app_using_desc", "");
                }
            }
        }
        if (bundle.size() <= 0) {
            return null;
        }
        return bundle;
    }
}
