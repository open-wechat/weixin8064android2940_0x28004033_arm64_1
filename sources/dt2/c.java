package dt2;

import android.content.Intent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.g0;
import androidx.lifecycle.j0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.plugin.gallery.ui.MediaTabAlbumUI;
import com.tencent.mm.plugin.gallery.view.AlbumFooterBarView;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import wq4.ky5;

/* loaded from: classes4.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public WeakReference f215960d;

    /* renamed from: e */
    public final ky5 f215961e;

    /* renamed from: f */
    public final boolean f215962f;

    /* renamed from: g */
    public final j0 f215963g;

    /* renamed from: h */
    public final g0 f215964h;

    /* renamed from: i */
    public LinearLayout f215965i;

    /* renamed from: m */
    public ImageButton f215966m;

    /* renamed from: n */
    public TextView f215967n;

    /* renamed from: o */
    public LinearLayout f215968o;

    /* renamed from: p */
    public TextView f215969p;

    /* renamed from: q */
    public int f215970q;

    /* renamed from: r */
    public di5.a f215971r;

    public c(WeakReference weakReference, ky5 ky5Var) {
        LinearLayout linearLayout;
        AlbumPreviewUI albumPreviewUI;
        AlbumPreviewUI albumPreviewUI2;
        Intent intent;
        this.f215960d = weakReference;
        this.f215961e = ky5Var;
        boolean booleanExtra = (weakReference == null || (albumPreviewUI2 = (AlbumPreviewUI) weakReference.get()) == null || (intent = albumPreviewUI2.getIntent()) == null) ? false : intent.getBooleanExtra("key_sns_publish_template", false);
        this.f215962f = booleanExtra;
        a[] aVarArr = a.f215958d;
        j0 j0Var = new j0(0);
        this.f215963g = j0Var;
        this.f215964h = j0Var;
        this.f215970q = 1;
        this.f215971r = b.f215959d;
        WeakReference weakReference2 = this.f215960d;
        if (weakReference2 != null && (albumPreviewUI = (AlbumPreviewUI) weakReference2.get()) != null) {
            this.f215965i = (LinearLayout) albumPreviewUI.findViewById(R.id.o17);
            this.f215966m = (ImageButton) albumPreviewUI.findViewById(R.id.o12);
            this.f215967n = (TextView) albumPreviewUI.findViewById(R.id.o1l);
            if (albumPreviewUI instanceof MediaTabAlbumUI) {
                AlbumFooterBarView albumFooterBarViewH7 = ((MediaTabAlbumUI) albumPreviewUI).H7();
                albumFooterBarViewH7 = albumFooterBarViewH7 instanceof View ? albumFooterBarViewH7 : null;
                if (albumFooterBarViewH7 != null) {
                    this.f215965i = (LinearLayout) albumFooterBarViewH7.findViewById(R.id.o17);
                    this.f215966m = (ImageButton) albumFooterBarViewH7.findViewById(R.id.o12);
                    this.f215967n = (TextView) albumFooterBarViewH7.findViewById(R.id.o1l);
                }
            }
            TextView textView = this.f215967n;
            if (textView != null) {
                textView.setTextSize(0, is4.a.f(albumPreviewUI, R.dimen.ia));
            }
            this.f215968o = (LinearLayout) albumPreviewUI.findViewById(R.id.o10);
            this.f215969p = (TextView) albumPreviewUI.findViewById(R.id.o11);
        }
        ImageButton imageButton = this.f215966m;
        if (imageButton != null) {
            imageButton.setOnClickListener(this);
        }
        TextView textView2 = this.f215967n;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        if (booleanExtra && (linearLayout = this.f215965i) != null) {
            linearLayout.setVisibility(0);
        }
        if ((ky5Var != null ? ky5Var.f403605e : null) != null) {
            ((ps0.i) ((fs0.g) n0.c(fs0.g.class))).da(true);
            b(0);
        }
    }

    public final boolean a() {
        Integer num = (Integer) this.f215964h.getValue();
        a[] aVarArr = a.f215958d;
        return num == null || num.intValue() != 0;
    }

    public final void b(int i16) {
        j0 j0Var = this.f215963g;
        if (i16 == 0) {
            ImageButton imageButton = this.f215966m;
            if (imageButton != null) {
                imageButton.setSelected(true);
            }
            ImageButton imageButton2 = this.f215966m;
            if (imageButton2 != null) {
                imageButton2.setEnabled(false);
            }
            TextView textView = this.f215967n;
            if (textView != null) {
                textView.setClickable(false);
            }
            a[] aVarArr = a.f215958d;
            j0Var.setValue(2);
            this.f215970q = 2;
        } else if (a()) {
            ImageButton imageButton3 = this.f215966m;
            if (imageButton3 != null) {
                imageButton3.setSelected(true);
            }
            ImageButton imageButton4 = this.f215966m;
            if (imageButton4 != null) {
                imageButton4.setEnabled(true);
            }
            TextView textView2 = this.f215967n;
            if (textView2 != null) {
                textView2.setClickable(true);
            }
            a[] aVarArr2 = a.f215958d;
            j0Var.setValue(1);
            this.f215970q = 1;
        }
        if (a()) {
            ((ps0.i) ((fs0.g) n0.c(fs0.g.class))).da(true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/mjtemplate/AlbumTemplateUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if ((numValueOf != null && numValueOf.intValue() == R.id.o12) || (numValueOf != null && numValueOf.intValue() == R.id.o1l)) {
            Integer num = (Integer) this.f215964h.getValue();
            a[] aVarArr = a.f215958d;
            if (num != null && num.intValue() == 2) {
                m2.s("MicroMsg.GalleryTemplateUI", "onClick: not enable to change", null);
                ie0.a.h(this, "com/tencent/mm/plugin/gallery/mjtemplate/AlbumTemplateUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            if (!a() && !((Boolean) this.f215971r.invoke()).booleanValue()) {
                m2.s("MicroMsg.GalleryTemplateUI", "not enable to select", null);
                ie0.a.h(this, "com/tencent/mm/plugin/gallery/mjtemplate/AlbumTemplateUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            j0 j0Var = this.f215963g;
            if (a()) {
                a[] aVarArr2 = a.f215958d;
                i16 = 0;
            } else {
                a[] aVarArr3 = a.f215958d;
                i16 = 1;
            }
            j0Var.setValue(i16);
            ImageButton imageButton = this.f215966m;
            if (imageButton != null) {
                imageButton.setSelected(a());
            }
            if (a()) {
                ((ps0.i) ((fs0.g) n0.c(fs0.g.class))).da(true);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/mjtemplate/AlbumTemplateUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
