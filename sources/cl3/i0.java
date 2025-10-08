package cl3;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.gif.MMWXGFJNI;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class i0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFileListUI f24843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r6 f24844e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pl3.l1 f24845f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pl3.v1 f24846g;

    public i0(RepairerFileListUI repairerFileListUI, r6 r6Var, pl3.l1 l1Var, pl3.v1 v1Var) {
        this.f24843d = repairerFileListUI;
        this.f24844e = r6Var;
        this.f24845f = l1Var;
        this.f24846g = v1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        z7 z7Var;
        com.tencent.mm.vfs.x1 x1VarM;
        String str;
        int itemId = menuItem.getItemId();
        r6 r6Var = this.f24844e;
        RepairerFileListUI repairerFileListUI = this.f24843d;
        if (itemId == 1) {
            ll3.b bVar = ll3.b.f298699a;
            String strO = r6Var.o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            bVar.a(repairerFileListUI, strO);
            return;
        }
        pl3.l1 l1Var = this.f24845f;
        if (itemId == 2) {
            r6Var.l();
            int i17 = RepairerFileListUI.g;
            WxRecyclerView wxRecyclerViewA = repairerFileListUI.M6().a();
            kotlin.jvm.internal.o.f(wxRecyclerViewA, "getRecyclerView(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewA);
            if (mvvmListA != null) {
                mvvmListA.t(l1Var.f328251b);
                return;
            }
            return;
        }
        if (itemId != 3) {
            if (itemId != 4) {
                return;
            }
            ArrayList arrayListD = ph5.c0.d(r6Var.o());
            Intent intent = new Intent();
            intent.putExtra("remark_image_path", arrayListD);
            intent.putExtra("selected_item", 0);
            intent.putExtra("view_only", true);
            intent.setClassName(repairerFileListUI.getContext(), "com.tencent.mm.ui.media.MediaGalleryContainerUI");
            intent.putStringArrayListExtra("key_intent_action_uic_list", ph5.c0.d("com.tencent.mm.ui.media.profile.DiskImageGalleryUI"));
            AppCompatActivity context = repairerFileListUI.getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/repairer/ui/RepairerFileListUI$observeState$3$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/repairer/ui/RepairerFileListUI$observeState$3$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        String str2 = this.f24846g.f328322f;
        String str3 = l1Var.f328251b.f328229d.f199918b;
        String str4 = null;
        z7 z7VarA = str2 == null ? null : z7.a(str2);
        if (z7VarA == null) {
            z7Var = new z7(null, null, e8.k(str3, false, false), null, null);
        } else {
            boolean zIsEmpty = str3.isEmpty();
            String strK = z7VarA.f199965f;
            if (!zIsEmpty) {
                strK = e8.k(strK + '/' + str3, false, false);
            }
            z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
        }
        int i18 = RepairerFileListUI.g;
        repairerFileListUI.getClass();
        try {
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7Var, null);
            if ((!z2VarO.a() || (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) == null || x1VarM.f199922f) ? false : true) {
                if (com.tencent.mm.sdk.platformtools.y1.g(w6.i(z7Var.toString(), false))) {
                    String strDa = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).da(w6.i(z7Var.toString(), false), 1);
                    ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).getClass();
                    byte[] bArrNativeGetAigcInfoFromFile = MMWXGFJNI.nativeGetAigcInfoFromFile(strDa);
                    kotlin.jvm.internal.o.d(bArrNativeGetAigcInfoFromFile);
                    str = new String(bArrNativeGetAigcInfoFromFile, wk5.c.f393260a);
                } else {
                    qt1.u uVar = (qt1.u) bv4.n0.c(qt1.u.class);
                    String strI = w6.i(z7Var.toString(), false);
                    if (strI == null) {
                        strI = "";
                    }
                    ((nt1.z) uVar).getClass();
                    byte[] bArrNativeGetAigcInfoFromFile2 = MMWXGFJNI.nativeGetAigcInfoFromFile(strI);
                    if (bArrNativeGetAigcInfoFromFile2 == null) {
                        str4 = "\u6587\u4ef6\u7f3a\u5931Exif-UserComment";
                    } else {
                        str = new String(bArrNativeGetAigcInfoFromFile2, wk5.c.f393260a);
                    }
                }
                str4 = str;
            } else {
                str4 = "\u6587\u4ef6\u4e0d\u5b58\u5728";
            }
        } catch (Exception unused) {
        }
        if (str4 == null) {
            str4 = "\u65e0Exif\u4fe1\u606f";
        }
        com.tencent.mm.sdk.platformtools.b0.e(str4);
        AppCompatActivity context2 = repairerFileListUI.getContext();
        int i19 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context2);
        b4Var.f198353c = str4;
        b4Var.c();
    }
}
