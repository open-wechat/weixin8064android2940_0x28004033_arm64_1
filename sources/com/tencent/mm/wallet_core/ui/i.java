package com.tencent.mm.wallet_core.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditHintView f200832d;

    public i(EditHintView editHintView) {
        this.f200832d = editHintView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        int i17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wallet_core/ui/EditHintView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditHintView editHintView = this.f200832d;
        if (editHintView.f200717h.getVisibility() == 0) {
            if (!editHintView.f200729w || x8.K0(editHintView.getText())) {
                int i18 = editHintView.f200725s;
                if (i18 != 1) {
                    if (i18 == 3) {
                        editHintView.getContext();
                        i16 = nt0.w1.J() ? R.layout.d7v : R.layout.d68;
                        editHintView.getContext();
                        i17 = nt0.w1.J() ? R.string.khy : R.string.khv;
                    } else if (i18 == 4) {
                        editHintView.getContext();
                        i16 = nt0.w1.J() ? R.layout.a3i : R.layout.a3h;
                        i17 = R.string.bn0;
                    } else if (i18 == 9) {
                        i16 = R.layout.d7w;
                        i17 = R.string.kix;
                    } else if (i18 != 10) {
                        i16 = -1;
                        i17 = -1;
                    } else {
                        i16 = R.layout.d77;
                        i17 = R.string.kio;
                    }
                    if (i16 != -1) {
                        if (editHintView.D == null) {
                            Context context = editHintView.getContext();
                            editHintView.D = tw4.e1.v(context, editHintView.getResources().getString(i17), editHintView.getResources().getString(R.string.kmf), ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(i16, (ViewGroup) null), new j(editHintView));
                        }
                        editHintView.D.show();
                    }
                }
            } else {
                editHintView.f200716g.ClearInput();
            }
        }
        ie0.a.h(this, "com/tencent/mm/wallet_core/ui/EditHintView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
