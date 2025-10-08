package qt2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f340050d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v3 f340051e;

    public u3(v3 v3Var, String str) {
        this.f340051e = v3Var;
        this.f340050d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        v3 v3Var = this.f340051e;
        ImagePreviewUI imagePreviewUI = v3Var.f340066c;
        s2 s2Var = imagePreviewUI.f130176f;
        ArrayList arrayList = imagePreviewUI.f130178h;
        ArrayList arrayList2 = s2Var.f340012h;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        s2Var.h();
        s2Var.notifyDataSetChanged();
        ImagePreviewUI imagePreviewUI2 = v3Var.f340066c;
        b5 b5Var = (b5) imagePreviewUI2.f130177g.getAdapter();
        ArrayList arrayList3 = imagePreviewUI2.f130178h;
        ArrayList arrayList4 = b5Var.f339744h;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        b5Var.notifyDataSetChanged();
        imagePreviewUI2.f130182n.clear();
        imagePreviewUI2.f130182n.addAll(v3Var.f340064a);
        imagePreviewUI2.C1.q0(imagePreviewUI2.R6());
        imagePreviewUI2.f130201x.setText(imagePreviewUI2.getContext().getString(R.string.f48032fj0));
        if (aw0.b3.s() && (((i16 = imagePreviewUI2.M) == 3 || i16 == 16) && imagePreviewUI2.f130189r)) {
            imagePreviewUI2.Y6();
        } else {
            imagePreviewUI2.f130204y.setVisibility(8);
        }
        if (imagePreviewUI2.f130182n.contains(st2.a0.g(this.f340050d))) {
            return;
        }
        imagePreviewUI2.E.performClick();
    }
}
