package com.tencent.mm.plugin.fav.ui.gallery;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.zk0;

/* loaded from: classes13.dex */
public class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f95332d;

    public a1(e1 e1Var, f1 f1Var) {
        this.f95332d = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter$ViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e1 e1Var = this.f95332d;
        boolean z16 = !e1Var.f95352i.isChecked();
        n0 n0Var = l0.f95401a;
        int size = n0Var.f95407a.size();
        CheckBox checkBox = e1Var.f95352i;
        if (size < 9) {
            checkBox.setChecked(z16);
            ImageView imageView = e1Var.f95350g;
            if (z16) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        } else if (!z16) {
            checkBox.setChecked(z16);
        }
        f1 f1Var = e1Var.f95354n;
        if (f1Var.f95361i != null) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            w0 w0VarV = f1Var.v(iIntValue);
            m1 m1Var = (m1) f1Var.f95361i;
            m1Var.getClass();
            m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[onCheck] isChecked :%s pos:%s", Boolean.valueOf(z16), Integer.valueOf(iIntValue));
            ArrayList arrayList2 = n0Var.f95407a;
            r1 r1Var = m1Var.f95405a;
            if (!z16 || arrayList2.size() < 9) {
                ArrayList arrayList3 = n0Var.f95409c;
                if (z16) {
                    j0 j0Var = w0VarV.f95459b;
                    if (j0Var != null) {
                        m2.j("MicroMsg.ImageGallerySelectedHandle", "add : %s", j0Var);
                        arrayList2.remove(j0Var);
                        arrayList2.remove(n0Var.b(j0Var.f95396b.T));
                        arrayList2.add(j0Var);
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            ((r1) ((m0) it.next())).f95446g = true;
                        }
                    }
                } else {
                    j0 j0Var2 = w0VarV.f95459b;
                    if (j0Var2 != null) {
                        zk0 zk0Var = j0Var2.f95396b;
                        m2.j("MicroMsg.ImageGallerySelectedHandle", "remove : %s", zk0Var.T);
                        arrayList2.remove(j0Var2);
                        arrayList2.remove(n0Var.b(zk0Var.T));
                        Iterator it5 = arrayList3.iterator();
                        while (it5.hasNext()) {
                            ((r1) ((m0) it5.next())).f95446g = true;
                        }
                    }
                }
                h1 h1Var = r1Var.f95440a;
                int size2 = arrayList2.size();
                i0 i0Var = (i0) h1Var;
                if (i0Var.a()) {
                    i0Var.f95376c.b(size2 > 0);
                }
            } else {
                Context context = r1Var.f95442c;
                co.a.makeText(context, context.getResources().getString(R.string.c9r, 9), 1).show();
                r1Var.f95443d.notifyItemChanged(iIntValue);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter$ViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
