package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.LinkedList;
import wq4.bh2;
import wq4.zg2;

/* loaded from: classes2.dex */
public final class n1 extends b22.n {

    /* renamed from: o, reason: collision with root package name */
    public boolean f96267o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // b22.n, b22.q
    public void B3(int i16, String str) {
        super.B3(i16, str);
        M3();
    }

    @Override // b22.n, b22.q
    public void C3(int i16, String str) {
        super.C3(i16, str);
        M3();
    }

    @Override // b22.n
    public void K3() {
        TextView textView;
        super.K3();
        this.f96267o = getIntent().getBooleanExtra("key_drawer_mode", false);
        TextView textView2 = this.f11285i;
        if (textView2 != null) {
            textView2.setText(getString(R.string.euk));
        }
        if (!this.f96267o || (textView = this.f11285i) == null) {
            return;
        }
        textView.setTextColor(a3.a(R.color.FG_2));
    }

    @Override // b22.n
    public boolean L3() {
        bh2 bh2Var;
        zg2 zg2Var = (zg2) this.f11289d;
        LinkedList list = null;
        if ((zg2Var != null ? (bh2) zg2Var.getCustom(11) : null) == null) {
            return true;
        }
        zg2 zg2Var2 = (zg2) this.f11289d;
        if (zg2Var2 != null && (bh2Var = (bh2) zg2Var2.getCustom(11)) != null) {
            list = bh2Var.getList(0);
        }
        return list == null || list.isEmpty();
    }

    public final void M3() {
        TextView textView = (TextView) findViewById(R.id.dft);
        if (textView != null) {
            textView.setVisibility(0);
            textView.setTextColor(a3.a(R.color.FG_2));
            textView.setText(getString(R.string.euk));
        }
    }
}
