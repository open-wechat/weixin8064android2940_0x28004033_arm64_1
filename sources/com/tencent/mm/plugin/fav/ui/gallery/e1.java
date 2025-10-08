package com.tencent.mm.plugin.fav.ui.gallery;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class e1 extends h3 {

    /* renamed from: d */
    public final ImageView f95347d;

    /* renamed from: e */
    public final View f95348e;

    /* renamed from: f */
    public final TextView f95349f;

    /* renamed from: g */
    public final ImageView f95350g;

    /* renamed from: h */
    public final View f95351h;

    /* renamed from: i */
    public final CheckBox f95352i;

    /* renamed from: m */
    public final View f95353m;

    /* renamed from: n */
    public final /* synthetic */ f1 f95354n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(f1 f1Var, View view) {
        super(view);
        this.f95354n = f1Var;
        d1 d1Var = new d1(this);
        ImageView imageView = (ImageView) view.findViewById(R.id.gtj);
        this.f95347d = imageView;
        View viewFindViewById = view.findViewById(R.id.p0s);
        this.f95348e = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.mwq);
        this.f95351h = viewFindViewById2;
        TextView textView = (TextView) view.findViewById(R.id.p0p);
        this.f95349f = textView;
        this.f95350g = (ImageView) view.findViewById(R.id.gtn);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.jdh);
        this.f95352i = checkBox;
        View viewFindViewById3 = view.findViewById(R.id.jdi);
        this.f95353m = viewFindViewById3;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter$ViewHolder", "<init>", "(Lcom/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter$ViewHolder", "<init>", "(Lcom/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        checkBox.setVisibility(8);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter$ViewHolder", "<init>", "(Lcom/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter$ViewHolder", "<init>", "(Lcom/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(8);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter$ViewHolder", "<init>", "(Lcom/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter$ViewHolder", "<init>", "(Lcom/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView.setOnTouchListener(new y0(this, f1Var));
        imageView.setOnClickListener(new z0(this, f1Var));
        imageView.setOnLongClickListener(d1Var);
        viewFindViewById3.setOnClickListener(new a1(this, f1Var));
    }
}
