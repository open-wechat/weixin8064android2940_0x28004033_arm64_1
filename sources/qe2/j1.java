package qe2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import wq4.ur1;

/* loaded from: classes.dex */
public final class j1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final ArrayList f336192d = new ArrayList();

    /* renamed from: e */
    public boolean f336193e;

    /* renamed from: f */
    public di5.p f336194f;

    /* renamed from: g */
    public di5.q f336195g;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f336192d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.atw, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new z0(this, viewInflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02a4  */
    @Override // androidx.recyclerview.widget.c2
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(qe2.z0 r17, int r18) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe2.j1.onBindViewHolder(qe2.z0, int):void");
    }

    public final void w(TextView textView, int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryPanelListAdapter", "setStatusBtn haveJoinLive:" + this.f336193e + ", status:" + i16 + ",statusWording:" + str + '!', null);
        if (!this.f336193e) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        if (str == null || str.length() == 0) {
            textView.setText(textView.getContext().getResources().getString(R.string.dpo));
            textView.setEnabled(false);
            return;
        }
        if (i16 == 0) {
            textView.setText(str);
            textView.setEnabled(true);
            return;
        }
        if (i16 == 1) {
            textView.setText(str);
            textView.setEnabled(false);
        } else if (i16 == 2) {
            textView.setText(str);
            textView.setEnabled(true);
        } else {
            if (i16 != 3) {
                return;
            }
            textView.setText(str);
            textView.setEnabled(true);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16, List payloads) {
        z0 holder = (z0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i16);
            return;
        }
        for (Object obj : payloads) {
            if ((obj instanceof Integer) && kotlin.jvm.internal.o.b(obj, 1)) {
                TextView textView = holder.f336331i;
                kotlin.jvm.internal.o.f(textView, "<get-status>(...)");
                ArrayList arrayList = this.f336192d;
                int integer = ((ur1) arrayList.get(i16)).getInteger(7);
                String string = ((ur1) arrayList.get(i16)).getString(8);
                boolean z16 = x8.f182599a;
                if (string == null) {
                    string = "";
                }
                w(textView, integer, string);
            }
        }
    }
}
