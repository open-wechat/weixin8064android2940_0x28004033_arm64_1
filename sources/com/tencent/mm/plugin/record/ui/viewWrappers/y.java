package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.record.ui.k2;
import java.util.ArrayList;
import oh3.f3;

/* loaded from: classes7.dex */
public class y implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ k2 f146368d;

    /* renamed from: e */
    public final /* synthetic */ boolean f146369e;

    /* renamed from: f */
    public final /* synthetic */ f3 f146370f;

    /* renamed from: g */
    public final /* synthetic */ rh3.b f146371g;

    /* renamed from: h */
    public final /* synthetic */ int f146372h;

    /* renamed from: i */
    public final /* synthetic */ z f146373i;

    public y(z zVar, k2 k2Var, boolean z16, f3 f3Var, rh3.b bVar, int i16) {
        this.f146373i = zVar;
        this.f146368d = k2Var;
        this.f146369e = z16;
        this.f146370f = f3Var;
        this.f146371g = bVar;
        this.f146372h = i16;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/viewWrappers/TextViewWrapper$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        TextView textView = (TextView) view;
        SpannableString spannableString = new SpannableString(textView.getText());
        z zVar = this.f146373i;
        spannableString.setSpan(new BackgroundColorSpan(zVar.f146374a.getResources().getColor(R.color.FG_3)), 0, textView.getText().length(), 33);
        textView.setText(spannableString);
        Resources resources = textView.getResources();
        zVar.f146378e = new o55.r(zVar.f146374a, textView);
        o55.r rVar = zVar.f146378e;
        rVar.C = true;
        rVar.f316751y = new v(this, resources);
        rVar.f316750x = new w(this, textView);
        rVar.L = new x(this, textView);
        if (view.getTag(R.id.ohu) instanceof int[]) {
            int[] iArr = (int[]) view.getTag(R.id.ohu);
            zVar.f146378e.n(iArr[0], iArr[1]);
        } else {
            zVar.f146378e.n(zVar.f146375b, zVar.f146376c);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/record/ui/viewWrappers/TextViewWrapper$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
