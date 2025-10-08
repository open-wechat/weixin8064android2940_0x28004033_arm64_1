package sh1;

import android.widget.LinearLayout;
import android.widget.Spinner;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckPackageContentUI f356269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.f f356270e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(CheckPackageContentUI checkPackageContentUI, com.tencent.wechat.aff.affroam.f fVar) {
        super(0);
        this.f356269d = checkPackageContentUI;
        this.f356270e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        CheckPackageContentUI checkPackageContentUI = this.f356269d;
        if (!checkPackageContentUI.isFinishing() && !checkPackageContentUI.isDestroyed()) {
            com.tencent.wechat.aff.affroam.f fVar = this.f356270e;
            int i16 = 0;
            boolean z16 = fVar == null;
            String str = checkPackageContentUI.f87381f;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.s(str, "Get Restore Conversation Failed!", null);
                String string = checkPackageContentUI.getString(R.string.mvj);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                CheckPackageContentUI.R6(checkPackageContentUI, string, null, checkPackageContentUI.getString(R.string.aby), new i0(checkPackageContentUI));
            } else {
                if (checkPackageContentUI.f87393u) {
                    LinearLayout linearLayout = checkPackageContentUI.f87383h;
                    if (linearLayout == null) {
                        kotlin.jvm.internal.o.o("mainContentLl");
                        throw null;
                    }
                    linearLayout.setVisibility(0);
                    checkPackageContentUI.T6().setVisibility(8);
                    checkPackageContentUI.f87393u = false;
                }
                ArrayList newItems = checkPackageContentUI.f87394v;
                HashSet hashSet = new HashSet();
                Iterator it = newItems.iterator();
                while (it.hasNext()) {
                    s sVar = (s) it.next();
                    String str2 = sVar.f356380c ? sVar.f356378a : null;
                    if (str2 != null) {
                        hashSet.add(str2);
                    }
                }
                newItems.clear();
                LinkedList linkedList = fVar.f202433d;
                kotlin.jvm.internal.o.f(linkedList, "getConversationId(...)");
                int i17 = 0;
                for (Object obj : linkedList) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    String str3 = (String) obj;
                    kotlin.jvm.internal.o.d(str3);
                    Object obj2 = fVar.f202434e.get(i17);
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    newItems.add(new s(str3, ((Number) obj2).longValue(), hashSet.contains(str3)));
                    i17 = i18;
                }
                Spinner spinner = checkPackageContentUI.f87384i;
                if (spinner == null) {
                    kotlin.jvm.internal.o.o("typeSpinner");
                    throw null;
                }
                CheckPackageContentUI.Q6(checkPackageContentUI, newItems, spinner.getSelectedItemPosition());
                w wVar = checkPackageContentUI.f87389q;
                if (wVar == null) {
                    kotlin.jvm.internal.o.o("conversationAdapter");
                    throw null;
                }
                kotlin.jvm.internal.o.g(newItems, "newItems");
                wVar.f356420e = newItems;
                if (!newItems.isEmpty()) {
                    Iterator it5 = newItems.iterator();
                    while (it5.hasNext()) {
                        if (((s) it5.next()).f356380c && (i16 = i16 + 1) < 0) {
                            ph5.c0.o();
                            throw null;
                        }
                    }
                }
                wVar.f356421f = i16;
                wVar.notifyDataSetChanged();
                com.tencent.mm.sdk.platformtools.m2.j(str, "loadDataImpl done", null);
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var = checkPackageContentUI.f87392t;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            checkPackageContentUI.f87392t = null;
        }
        return oh5.f0.f319900a;
    }
}
