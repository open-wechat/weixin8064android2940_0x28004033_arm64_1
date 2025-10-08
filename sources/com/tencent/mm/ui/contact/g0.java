package com.tencent.mm.ui.contact;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MaskLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class g0 extends RelativeLayout {

    /* renamed from: d */
    public final Context f193792d;

    /* renamed from: e */
    public View f193793e;

    /* renamed from: f */
    public View f193794f;

    /* renamed from: g */
    public TextView f193795g;

    public g0(Context context, f0 f0Var) {
        super(context);
        this.f193793e = null;
        this.f193794f = null;
        this.f193795g = null;
        this.f193792d = context;
        View.inflate(getContext(), R.layout.dd, this);
        View viewFindViewById = findViewById(R.id.cg7);
        this.f193793e = viewFindViewById;
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.n7);
        this.f193794f = viewFindViewById2;
        ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
        layoutParams.height = (int) (is4.a.f(context, R.dimen.ao) * is4.a.A(context));
        this.f193794f.setLayoutParams(layoutParams);
        this.f193795g = (TextView) this.f193794f.findViewById(R.id.n9);
        this.f193793e.setOnClickListener(new d0(this, f0Var));
        this.f193794f.setOnTouchListener(new e0(this));
        ImageView imageView = (ImageView) ((MaskLayout) this.f193794f.findViewById(R.id.n8)).getContentView();
        int iOrdinal = f0Var.ordinal();
        if (iOrdinal == 0) {
            this.f193795g.setText(R.string.dw);
            com.tencent.mm.modelavatar.y.b(getContext(), imageView, R.raw.default_chatroom);
            return;
        }
        if (iOrdinal == 1) {
            this.f193795g.setText(R.string.e4);
            com.tencent.mm.modelavatar.y.b(getContext(), imageView, R.raw.default_contactlabel);
        } else if (iOrdinal == 2) {
            this.f193794f.setBackgroundResource(R.drawable.q2);
            this.f193795g.setText(R.string.e3);
            com.tencent.mm.modelavatar.y.b(getContext(), imageView, R.raw.default_ipcall);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            this.f193795g.setText(R.string.e5);
            com.tencent.mm.modelavatar.y.b(getContext(), imageView, R.drawable.c09);
        }
    }

    public void setVisible(boolean z16) {
        View view = this.f193793e;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/AddressUIEntranceHeaderView", "setVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/contact/AddressUIEntranceHeaderView", "setVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
