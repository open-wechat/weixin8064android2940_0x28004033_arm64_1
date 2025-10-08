package ko1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.clean.CleanService$SelectedItems;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheNewUI;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheProgressUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import nt0.p7;

/* loaded from: classes10.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanCacheNewUI f292540d;

    public x0(CleanCacheNewUI cleanCacheNewUI) {
        this.f292540d = cleanCacheNewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        Integer[] numArr;
        int i16;
        int iIntValue;
        Iterator it;
        long j16;
        long j17;
        int iIntValue2;
        int i17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$initUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer[][] numArr2 = CleanCacheNewUI.f90267w;
        CleanCacheNewUI cleanCacheNewUI = this.f292540d;
        cleanCacheNewUI.getClass();
        com.tencent.mm.sdk.platformtools.r4.E("LATEST_STORAGE_DATA", rg0.j1.b().h(), 1).putLong("latest_clean_cache_time", System.currentTimeMillis());
        k0 k0Var = cleanCacheNewUI.f90269e;
        String str = "adapter";
        if (k0Var == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        int i18 = 0;
        for (m0 m0Var : k0Var.f292111d) {
            if (m0Var.f292223c && (i17 = m0Var.f292221a) >= 0) {
                i18 |= 1 << i17;
            }
        }
        String[] strArr = cleanCacheNewUI.f90279r;
        int length = strArr.length;
        int i19 = 0;
        while (true) {
            if (i19 >= length) {
                z16 = false;
                break;
            }
            if (strArr[i19].length() == 0) {
                z16 = true;
                break;
            }
            i19++;
        }
        if (z16) {
            i18 |= 8;
        }
        k0 k0Var2 = cleanCacheNewUI.f90269e;
        if (k0Var2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        Iterator it5 = k0Var2.f292111d.iterator();
        long j18 = 0;
        long j19 = 0;
        while (it5.hasNext()) {
            j19 += ((m0) it5.next()).f292224d;
        }
        k0 k0Var3 = cleanCacheNewUI.f90269e;
        if (k0Var3 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        List list = k0Var3.f292111d;
        StringBuilder sb6 = new StringBuilder();
        Iterator it6 = list.iterator();
        while (true) {
            boolean zHasNext = it6.hasNext();
            numArr = CleanCacheNewUI.f90268x;
            if (!zHasNext) {
                break;
            }
            m0 m0Var2 = (m0) it6.next();
            boolean z17 = m0Var2.f292223c;
            long j26 = m0Var2.f292222b;
            if (z17) {
                it = it6;
                j16 = j26;
                j17 = j16;
            } else {
                it = it6;
                j16 = j26;
                j17 = m0Var2.f292224d;
            }
            if (j17 > 0) {
                int i26 = m0Var2.f292221a;
                if (i26 == -1) {
                    iIntValue2 = 2;
                } else if (i26 == -2) {
                    iIntValue2 = 1;
                } else if (i26 >= 0 && i26 < 12) {
                    iIntValue2 = numArr[i26].intValue();
                }
                StringBuilder sb7 = new StringBuilder();
                sb7.append(iIntValue2);
                sb7.append(':');
                sb7.append(m0Var2.f292223c ? j16 : m0Var2.f292224d);
                sb7.append('#');
                sb6.append(sb7.toString());
            }
            it6 = it;
        }
        if (sb6.length() > 0) {
            sb6.setLength(sb6.length() - 1);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "let(...)");
        k0 k0Var4 = cleanCacheNewUI.f90269e;
        if (k0Var4 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        List list2 = k0Var4.f292111d;
        StringBuilder sb8 = new StringBuilder();
        Iterator it7 = list2.iterator();
        while (it7.hasNext()) {
            m0 m0Var3 = (m0) it7.next();
            Iterator it8 = it7;
            String str2 = str;
            if (m0Var3.f292222b > j18) {
                int i27 = m0Var3.f292221a;
                if (i27 == -1) {
                    iIntValue = 2;
                } else if (i27 == -2) {
                    iIntValue = 1;
                } else if (i27 >= 0 && i27 < 12) {
                    iIntValue = numArr[i27].intValue();
                }
                StringBuilder sb9 = new StringBuilder();
                sb9.append(iIntValue);
                sb9.append(':');
                sb9.append(m0Var3.f292222b);
                sb9.append('#');
                sb8.append(sb9.toString());
            }
            str = str2;
            it7 = it8;
            j18 = 0;
        }
        String str3 = str;
        if (sb8.length() > 0) {
            sb8.setLength(sb8.length() - 1);
        }
        String string2 = sb8.toString();
        kotlin.jvm.internal.o.f(string2, "let(...)");
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[8];
        ho1.k0 k0Var5 = cleanCacheNewUI.f90274m;
        if (k0Var5 == null) {
            kotlin.jvm.internal.o.o("session");
            throw null;
        }
        lVarArr[0] = new oh5.l("storage_manage_sessionid", k0Var5.f263675b);
        String str4 = cleanCacheNewUI.f90275n;
        if (str4 == null) {
            kotlin.jvm.internal.o.o("cleanSessionID");
            throw null;
        }
        lVarArr[1] = new oh5.l("cache_remove_sessionid", str4);
        lVarArr[2] = new oh5.l("cache_remove_size", Long.valueOf(j19));
        k0 k0Var6 = cleanCacheNewUI.f90269e;
        if (k0Var6 == null) {
            kotlin.jvm.internal.o.o(str3);
            throw null;
        }
        Iterator it9 = k0Var6.f292111d.iterator();
        long j27 = 0;
        while (it9.hasNext()) {
            j27 += ((m0) it9.next()).f292222b;
            str3 = str3;
        }
        String str5 = str3;
        lVarArr[3] = new oh5.l("cache_remove_size_optional", Long.valueOf(j27));
        lVarArr[4] = new oh5.l("cache_remove_content", string);
        lVarArr[5] = new oh5.l("cache_remove_content_optional", string2);
        lVarArr[6] = new oh5.l("receive_visual_content_select", Integer.valueOf(CleanCacheNewUI.L6(cleanCacheNewUI, -2)));
        lVarArr[7] = new oh5.l("send_visual_content_select", Integer.valueOf(CleanCacheNewUI.L6(cleanCacheNewUI, -1)));
        ((kq1.a) vVar).yc("cache_remove_button", "view_clk", ph5.c1.j(lVarArr), 32903);
        bv4.m mVarC = bv4.n0.c(p7.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.clean.CleanService");
        com.tencent.mm.sdk.platformtools.r4.E("mmkv_compress_original_media_unfinished", rg0.j1.b().h(), 1).A("clean_cache_estimated_detail", string);
        Intent intentPutExtra = new Intent(cleanCacheNewUI, (Class<?>) CleanCacheProgressUI.class).putExtra("session", cleanCacheNewUI.f90273i);
        k0 k0Var7 = cleanCacheNewUI.f90269e;
        if (k0Var7 == null) {
            kotlin.jvm.internal.o.o(str5);
            throw null;
        }
        byte[] bArr = new byte[21];
        for (int i28 = 0; i28 < 21; i28++) {
            bArr[i28] = 127;
        }
        for (m0 m0Var4 : k0Var7.f292111d) {
            if (m0Var4.f292223c && (i16 = m0Var4.f292221a) >= 0) {
                for (Integer num : CleanCacheNewUI.f90267w[i16]) {
                    bArr[num.intValue()] = 1;
                }
            }
        }
        Intent intentPutExtra2 = intentPutExtra.putExtra("tagSet", bArr).putExtra("groupFlags", i18).putExtra("size", j19);
        k0 k0Var8 = cleanCacheNewUI.f90269e;
        if (k0Var8 == null) {
            kotlin.jvm.internal.o.o(str5);
            throw null;
        }
        Intent intentPutExtra3 = intentPutExtra2.putExtra("fsSize", k0Var8.w());
        CleanService$SelectedItems cleanService$SelectedItems = new CleanService$SelectedItems();
        CleanService$SelectedItems[] cleanService$SelectedItemsArr = cleanCacheNewUI.f90281t;
        cleanService$SelectedItems.d(cleanService$SelectedItemsArr[0]);
        cleanService$SelectedItems.d(cleanService$SelectedItemsArr[1]);
        Intent intentPutExtra4 = intentPutExtra3.putExtra("media", cleanService$SelectedItems).putExtra("appIds", cleanCacheNewUI.f90279r).putExtra("appSize", cleanCacheNewUI.f90280s);
        String str6 = cleanCacheNewUI.f90275n;
        if (str6 == null) {
            kotlin.jvm.internal.o.o("cleanSessionID");
            throw null;
        }
        Intent intentPutExtra5 = intentPutExtra4.putExtra("cleanSessionID", str6);
        kotlin.jvm.internal.o.f(intentPutExtra5, "putExtra(...)");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intentPutExtra5);
        Collections.reverse(arrayList2);
        ie0.a.d(cleanCacheNewUI, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI", "startCleanCache", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cleanCacheNewUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(cleanCacheNewUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI", "startCleanCache", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cleanCacheNewUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$initUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
