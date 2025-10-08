package com.tencent.mm.ui.chatting.adapter;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class z extends h3 {

    /* renamed from: d */
    public final ImageView f186819d;

    /* renamed from: e */
    public final View f186820e;

    /* renamed from: f */
    public final TextView f186821f;

    /* renamed from: g */
    public final View f186822g;

    /* renamed from: h */
    public final CheckBox f186823h;

    /* renamed from: i */
    public final View f186824i;

    /* renamed from: m */
    public final View f186825m;

    /* renamed from: n */
    public final /* synthetic */ a0 f186826n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, View view) {
        super(view);
        this.f186826n = a0Var;
        ImageView imageView = (ImageView) view.findViewById(R.id.gtj);
        this.f186819d = imageView;
        View viewFindViewById = view.findViewById(R.id.p0s);
        this.f186820e = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.mwq);
        this.f186822g = viewFindViewById2;
        TextView textView = (TextView) view.findViewById(R.id.p0p);
        this.f186821f = textView;
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.jdh);
        this.f186823h = checkBox;
        View viewFindViewById3 = view.findViewById(R.id.jdi);
        this.f186824i = viewFindViewById3;
        this.f186825m = view.findViewById(R.id.rs);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter$ViewHolder", "<init>", "(Lcom/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter$ViewHolder", "<init>", "(Lcom/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        checkBox.setVisibility(8);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter$ViewHolder", "<init>", "(Lcom/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter$ViewHolder", "<init>", "(Lcom/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(8);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter$ViewHolder", "<init>", "(Lcom/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter$ViewHolder", "<init>", "(Lcom/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView.setOnClickListener(new x(this, a0Var));
        viewFindViewById3.setOnClickListener(new y(this, a0Var));
    }
}
