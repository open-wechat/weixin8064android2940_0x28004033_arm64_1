package wd1;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes8.dex */
public final class m1 extends p1 {

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f390687g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f390688h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f390689i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f390690m;

    /* JADX WARN: Illegal instructions before constructor call */
    public m1(ViewGroup parent, List items, r1 itemAdapter) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(items, "items");
        kotlin.jvm.internal.o.g(itemAdapter, "itemAdapter");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f44154fo, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        super(viewInflate, items, itemAdapter);
        View viewFindViewById = this.f390724d.findViewById(R.id.h5n);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f390687g = (ImageView) viewFindViewById;
        View viewFindViewById2 = this.f390724d.findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f390688h = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.f390724d.findViewById(R.id.nqr);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f390689i = textView;
        View viewFindViewById4 = this.f390724d.findViewById(R.id.mkg);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f390690m = (ImageView) viewFindViewById4;
        this.f390724d.setImportantForAccessibility(1);
        textView.setImportantForAccessibility(2);
    }

    @Override // wd1.p1
    public void h(h1 item) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(item, "item");
        Drawable drawableI7 = ie.g.a().i7();
        ImageView imageView = this.f390687g;
        if (drawableI7 != null) {
            imageView.setImageDrawable(drawableI7);
        } else {
            drawableI7 = null;
        }
        if (drawableI7 == null) {
            imageView.setImageDrawable(null);
        }
        be1.h hVar = (be1.h) bv4.n0.c(be1.h.class);
        if (hVar == null) {
            hVar = be1.b.f14694a;
        }
        TextView textView = this.f390688h;
        CharSequence charSequenceQ8 = hVar.Q8(textView.getContext(), item.f390662b, textView.getTextSize());
        if (charSequenceQ8 == null) {
            charSequenceQ8 = "";
        }
        textView.setText(charSequenceQ8);
        boolean zIsEmpty = TextUtils.isEmpty(item.f390663c);
        TextView textView2 = this.f390689i;
        if (zIsEmpty) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            String str = item.f390663c;
            textView2.setText(str != null ? str : "");
        }
        Bitmap bitmap = item.f390665e;
        if (bitmap == null) {
            if (item.f390667g.length() > 0) {
                wt0.d0.f417016a.b(imageView, item.f390667g, null, new l1(this));
                return;
            }
            return;
        }
        Bitmap bitmapP0 = com.tencent.mm.sdk.platformtools.x.p0(bitmap, false, is4.a.b(this.f390724d.getContext(), 4) * 1.0f, false, null);
        if (bitmapP0 != null) {
            imageView.setImageBitmap(bitmapP0);
            return;
        }
        Drawable drawableI72 = ie.g.a().i7();
        if (drawableI72 != null) {
            imageView.setImageDrawable(drawableI72);
        } else {
            drawableI72 = null;
        }
        if (drawableI72 == null) {
            imageView.setImageDrawable(null);
        }
    }

    @Override // wd1.p1
    public void j(boolean z16) {
        TextView textView = this.f390688h;
        ImageView imageView = this.f390690m;
        if (z16) {
            textView.setContentDescription(textView.getText());
            imageView.setVisibility(0);
            imageView.setContentDescription(imageView.getContext().getString(R.string.f46274r5));
        } else {
            textView.setContentDescription(((Object) textView.getText()) + ' ' + imageView.getContext().getString(R.string.f46276r7));
            imageView.setVisibility(4);
        }
    }
}
