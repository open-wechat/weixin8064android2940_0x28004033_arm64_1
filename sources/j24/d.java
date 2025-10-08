package j24;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class d extends o9.i {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;

    /* renamed from: n, reason: collision with root package name */
    public View f276265n;

    /* renamed from: o, reason: collision with root package name */
    public View f276266o;

    /* renamed from: p, reason: collision with root package name */
    public View f276267p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f276268q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f276269r;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f276270s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f276271t;

    /* renamed from: u, reason: collision with root package name */
    public View f276272u;

    /* renamed from: v, reason: collision with root package name */
    public ImageView f276273v;

    /* renamed from: w, reason: collision with root package name */
    public di5.a f276274w;

    /* renamed from: x, reason: collision with root package name */
    public di5.a f276275x;

    /* renamed from: y, reason: collision with root package name */
    public di5.a f276276y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f276277z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(context, 0);
        kotlin.jvm.internal.o.g(context, "context");
        this.f276277z = true;
        this.C = true;
        this.E = true;
        setContentView(R.layout.cwd);
    }

    @Override // o9.i, androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        View view;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(134218752);
            window.clearFlags(2);
        }
        this.f276265n = findViewById(R.id.nll);
        this.f276266o = findViewById(R.id.nlt);
        this.f276267p = findViewById(R.id.nlq);
        this.f276268q = (ImageView) findViewById(R.id.nlm);
        this.f276269r = (ImageView) findViewById(R.id.nlu);
        this.f276270s = (ImageView) findViewById(R.id.nlr);
        this.f276271t = (TextView) findViewById(R.id.nls);
        this.f276272u = findViewById(R.id.nln);
        this.f276272u = findViewById(R.id.nln);
        this.f276273v = (ImageView) findViewById(R.id.nlo);
        int color = getContext().getResources().getColor(R.color.f35373ac);
        ImageView imageView = this.f276268q;
        if (imageView != null) {
            imageView.setImageDrawable(gk.e(getContext(), R.raw.delete_icon_nor, color));
        }
        ImageView imageView2 = this.f276269r;
        if (imageView2 != null) {
            imageView2.setImageDrawable(gk.e(getContext(), R.raw.icons_outlined_refresh, getContext().getResources().getColor(R.color.BW_0_Alpha_0_9)));
        }
        ImageView imageView3 = this.f276273v;
        if (imageView3 != null) {
            imageView3.setImageDrawable(gk.e(getContext(), R.raw.icons_outlined_circle_star, getContext().getResources().getColor(R.color.BW_0_Alpha_0_9)));
        }
        View view2 = this.f276266o;
        if (view2 != null) {
            view2.setOnClickListener(new c(this));
        }
        if (this.A && (view = this.f276266o) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/GalleryDeleteDialog", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/story/ui/view/gallery/GalleryDeleteDialog", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f276277z) {
            View view3 = this.f276265n;
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/GalleryDeleteDialog", "initDelBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/story/ui/view/gallery/GalleryDeleteDialog", "initDelBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view4 = this.f276265n;
            if (view4 != null) {
                view4.setOnClickListener(new a(this));
            }
        } else {
            View view5 = this.f276265n;
            if (view5 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/GalleryDeleteDialog", "initDelBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/story/ui/view/gallery/GalleryDeleteDialog", "initDelBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (this.C) {
            View view6 = this.f276267p;
            if (view6 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/GalleryDeleteDialog", "initPrivacyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/story/ui/view/gallery/GalleryDeleteDialog", "initPrivacyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view7 = this.f276267p;
            if (view7 != null) {
                view7.setOnClickListener(new b(this));
            }
            if (this.B) {
                ImageView imageView4 = this.f276270s;
                if (imageView4 != null) {
                    imageView4.setImageDrawable(gk.e(getContext(), R.raw.icons_outlined_unlock, getContext().getResources().getColor(R.color.BW_0_Alpha_0_9)));
                }
                TextView textView = this.f276271t;
                if (textView != null) {
                    textView.setText(getContext().getString(R.string.jlu));
                }
            } else {
                ImageView imageView5 = this.f276270s;
                if (imageView5 != null) {
                    imageView5.setImageDrawable(gk.e(getContext(), R.raw.icons_outlined_lock, getContext().getResources().getColor(R.color.BW_0_Alpha_0_9)));
                }
                TextView textView2 = this.f276271t;
                if (textView2 != null) {
                    textView2.setText(getContext().getString(R.string.jlv));
                }
            }
        } else {
            View view8 = this.f276267p;
            if (view8 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view8, arrayList5.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/GalleryDeleteDialog", "initPrivacyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/story/ui/view/gallery/GalleryDeleteDialog", "initPrivacyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (this.E) {
        }
        View view9 = this.f276272u;
        if (view9 != null) {
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view9, arrayList6.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/GalleryDeleteDialog", "initFavoriteBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/story/ui/view/gallery/GalleryDeleteDialog", "initFavoriteBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById = findViewById(R.id.f40673cv0);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.color.a9e);
        }
    }
}
