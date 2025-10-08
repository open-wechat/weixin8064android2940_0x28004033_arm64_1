package fl3;

import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerFlutterEmojiBridgeUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class h1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFlutterEmojiBridgeUI f231375d;

    public h1(RepairerFlutterEmojiBridgeUI repairerFlutterEmojiBridgeUI) {
        this.f231375d = repairerFlutterEmojiBridgeUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerFlutterEmojiBridgeUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerFlutterEmojiBridgeUI repairerFlutterEmojiBridgeUI = this.f231375d;
        repairerFlutterEmojiBridgeUI.getClass();
        ((com.tencent.mm.feature.emoji.n1) ((com.tencent.mm.feature.emoji.api.e6) bv4.n0.c(com.tencent.mm.feature.emoji.api.e6.class))).getClass();
        bq.t tVarG = bq.t.g();
        com.tencent.mm.sdk.platformtools.u2 u2Var = tVarG.f17347j;
        ArrayList arrayList2 = (ArrayList) u2Var.get("download_custom");
        if (arrayList2 == null || tVarG.f17338a) {
            tVarG.f17338a = false;
            if (!((vg0.c) rg0.j1.p().a()).a()) {
                throw new UnsupportedOperationException("need get from main process");
            }
            uu4.l lVarC = com.tencent.mm.storage.r4.f().c();
            lVarC.getClass();
            arrayList2 = new ArrayList();
            arrayList2.addAll(lVarC.o2(81, true));
            u2Var.put("download_custom", arrayList2);
        }
        if (arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i16 = 0;
            while (true) {
                if (i16 >= size) {
                    break;
                }
                IEmojiInfo iEmojiInfo = (IEmojiInfo) arrayList2.get(i16);
                ((com.tencent.mm.feature.emoji.b1) ((com.tencent.mm.feature.emoji.api.d6) bv4.n0.c(com.tencent.mm.feature.emoji.api.d6.class))).getClass();
                rp.a aVarF = rp.a.f();
                kotlin.jvm.internal.o.f(aVarF, "getInstance(...)");
                byte[] bArrC = aVarF.c(iEmojiInfo);
                if (com.tencent.mm.sdk.platformtools.y1.h(bArrC) && bArrC != null) {
                    if (!(bArrC.length == 0)) {
                        String str = vj0.b.h() + "emoji/temp/decrypt/";
                        com.tencent.mm.vfs.w6.v(str);
                        String str2 = str + iEmojiInfo.getMd5();
                        com.tencent.mm.vfs.w6.a(str2, bArrC);
                        repairerFlutterEmojiBridgeUI.e.put("EmojiText", str2);
                        Toast.makeText((Context) repairerFlutterEmojiBridgeUI, (CharSequence) ("decrypt first WXAM success, path:" + str2), 0).show();
                        com.tencent.mm.sdk.platformtools.m2.j(repairerFlutterEmojiBridgeUI.g, "decrypt success, path:" + str2, null);
                        break;
                    }
                }
                i16++;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerFlutterEmojiBridgeUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
