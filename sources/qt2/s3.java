package qt2;

import android.util.SparseArray;
import android.view.View;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class s3 implements a5 {

    /* renamed from: a */
    public final /* synthetic */ ImagePreviewUI f340028a;

    public s3(ImagePreviewUI imagePreviewUI) {
        this.f340028a = imagePreviewUI;
    }

    public void a(View view, int i16) {
        Integer numValueOf = Integer.valueOf(i16);
        ImagePreviewUI imagePreviewUI = this.f340028a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "[onItemClick] position:%s %s", numValueOf, Boolean.valueOf(imagePreviewUI.f130187q));
        b5 b5Var = (b5) imagePreviewUI.f130177g.getAdapter();
        b5Var.f339752s = i16;
        b5Var.f339751r = i16;
        imagePreviewUI.f130175e.b(i16, false);
        if (imagePreviewUI.f130187q) {
            ft2.p0.f233476o = true;
        } else {
            ft2.p0.f233478q = true;
        }
    }

    public void b(int i16, int i17, int i18) {
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        Integer numValueOf3 = Integer.valueOf(i18);
        ImagePreviewUI imagePreviewUI = this.f340028a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUIChangelcai", "[onItemMoved] fromPos:%s, toPos:%s,visiblePos:%s, mPosition:%s", numValueOf, numValueOf2, numValueOf3, imagePreviewUI.f130184p);
        if (imagePreviewUI.f130187q) {
            st2.a0.r(imagePreviewUI.f130182n, i16, i17);
            ft2.p0.f233475n = true;
            return;
        }
        st2.a0.r(imagePreviewUI.f130178h, i16, i17);
        s2 s2Var = imagePreviewUI.f130176f;
        int iIntValue = imagePreviewUI.f130184p.intValue();
        s2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "[swapPosition]from:%s to:%s curPos:%s visiblePos:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(iIntValue), Integer.valueOf(i18));
        if (!s2Var.f340014m) {
            st2.a0.r(s2Var.f340012h, i16, i17);
            s2Var.f340016o = i18;
            SparseArray sparseArray = s2Var.f367770f;
            View view = (View) sparseArray.get(iIntValue);
            s2Var.f340017p = view;
            ((LinkedList) s2Var.f367768d).remove(view);
            s2Var.f367769e.clear();
            sparseArray.clear();
            s2Var.f340018q = true;
            s2Var.notifyDataSetChanged();
            s2Var.f340022u = i18;
        }
        imagePreviewUI.f130175e.b(i18, false);
        b5 b5Var = (b5) imagePreviewUI.f130177g.getAdapter();
        b5Var.f339752s = i18;
        b5Var.f339751r = i18;
        ft2.p0.f233477p = true;
    }
}
