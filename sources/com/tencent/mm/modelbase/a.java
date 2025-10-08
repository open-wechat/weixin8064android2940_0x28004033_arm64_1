package com.tencent.mm.modelbase;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a */
    public static boolean f66476a = false;

    /* renamed from: b */
    public static String f66477b = "";

    /* renamed from: c */
    public static final HashSet f66478c = new HashSet();

    public static final void a(String str) {
        Collection collectionI0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AesGcmSessionKeySwitch", "setUseAesGcmSessionKeyCgiList [%s]", str);
        f66477b = str;
        HashSet hashSet = f66478c;
        hashSet.clear();
        int length = str.length() - 1;
        int i16 = 0;
        boolean z16 = false;
        while (i16 <= length) {
            boolean z17 = kotlin.jvm.internal.o.i(str.charAt(!z16 ? i16 : length), 32) <= 0;
            if (z16) {
                if (!z17) {
                    break;
                } else {
                    length--;
                }
            } else if (z17) {
                i16++;
            } else {
                z16 = true;
            }
        }
        List listE = new wk5.t(",").e(str.subSequence(i16, length + 1).toString(), 0);
        if (listE.isEmpty()) {
            collectionI0 = ph5.p0.f327427d;
        } else {
            ListIterator listIterator = listE.listIterator(listE.size());
            while (listIterator.hasPrevious()) {
                if (!(((String) listIterator.previous()).length() == 0)) {
                    collectionI0 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                    break;
                }
            }
            collectionI0 = ph5.p0.f327427d;
        }
        String[] strArr = (String[]) collectionI0.toArray(new String[0]);
        if (strArr.length > 0) {
            for (String str2 : strArr) {
                int iO = x8.O(str2, 0);
                if (iO > 0) {
                    hashSet.add(Integer.valueOf(iO));
                }
            }
        }
    }

    public static final void b() {
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            f66476a = r4.G().getInt("UseAesGcmSessionKeySwitch", 0) == 1;
            String string = r4.G().getString("UseAesGcmSessionKeyCgiList", "");
            kotlin.jvm.internal.o.d(string);
            a(string);
        } else {
            if (!rg0.j1.a()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AesGcmSessionKeySwitch", "account no ready.", null);
                return;
            }
            if (rg0.j1.s(eo4.e.class) == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AesGcmSessionKeySwitch", "config service is null.", null);
                return;
            }
            int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("UseAesGcmSessionKeySwitch", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AesGcmSessionKeySwitch", "MXM_DynaCfg_AV_Item_Key_UseAesGcmSessionKeySwitch %d", Integer.valueOf(iB));
            if (iB != r4.G().getInt("UseAesGcmSessionKeySwitch", 0)) {
                r4.G().putInt("UseAesGcmSessionKeySwitch", iB);
                r4.G().getClass();
            }
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("UseAesGcmSessionKeyCgiList");
            if (strD == null) {
                strD = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AesGcmSessionKeySwitch", "MXM_DynaCfg_AV_Item_Key_UseAesGcmSessionKeyCgiList %s", strD);
            a(strD);
            if (!kotlin.jvm.internal.o.b(strD, r4.G().getString("UseAesGcmSessionKeyCgiList", ""))) {
                r4.G().putString("UseAesGcmSessionKeyCgiList", strD);
                r4.G().getClass();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AesGcmSessionKeySwitch", "updateConfig UseAesGcmSessionKeySwitch:" + f66476a + " UseAesGcmSessionKeyCgiList:" + f66477b + " IsMainProcess:" + com.tencent.mm.sdk.platformtools.a3.q(), null);
    }
}
