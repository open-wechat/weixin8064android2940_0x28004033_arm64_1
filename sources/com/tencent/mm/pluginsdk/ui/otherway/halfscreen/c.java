package com.tencent.mm.pluginsdk.ui.otherway.halfscreen;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import hl.k1;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oh5.n;
import ph5.d0;

/* loaded from: classes.dex */
public final class c extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f180519d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f180519d = oh5.h.a(new b(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        ArrayList arrayList = null;
        BaseMvvmActivity baseMvvmActivity = activity instanceof BaseMvvmActivity ? (BaseMvvmActivity) activity : null;
        if (baseMvvmActivity != null) {
            baseMvvmActivity.setMMTitle("");
            baseMvvmActivity.hideActionbarLine();
            baseMvvmActivity.hideActionBarOperationArea();
            androidx.appcompat.app.b supportActionBar = baseMvvmActivity.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.o();
            }
            p55.j bounceView = baseMvvmActivity.getBounceView();
            if (bounceView != null) {
                bounceView.setBounceEnabled(false);
            }
        }
        View viewInflate = ad.b(getContext()).inflate(R.layout.e_s, (ViewGroup) null);
        k1 k1Var = (k1) ((n) this.f180519d).getValue();
        if (k1Var.f262754b == null) {
            k1Var.f262754b = (FrameLayout) k1Var.f262753a.findViewById(R.id.gyb);
        }
        k1Var.f262754b.addView(viewInflate);
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("KEY_SIMPLE_MSG_ITEM");
        StringBuilder sb6 = new StringBuilder("get msgInfoStrs count: ");
        sb6.append(stringArrayListExtra != null ? Integer.valueOf(stringArrayListExtra.size()) : null);
        m2.j("MicroMsg.MultiShareHeaderUIC", sb6.toString(), null);
        if (stringArrayListExtra != null) {
            arrayList = new ArrayList(d0.q(stringArrayListExtra, 10));
            for (String str : stringArrayListExtra) {
                yn4.a aVar = new yn4.a();
                o.d(str);
                aVar.fromXml(str);
                arrayList.add(aVar);
            }
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.odf);
        if (textView != null) {
            Activity context = getContext();
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(arrayList != null ? arrayList.size() : 1);
            textView.setText(context.getString(R.string.o7r, objArr));
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.cwk);
        if (textView2 != null) {
            textView2.setOnClickListener(new a(arrayList, this));
        }
    }
}
