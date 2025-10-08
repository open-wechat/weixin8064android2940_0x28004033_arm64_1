package com.tencent.mm.plugin.finder.live.viewmodel;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.m86;

/* loaded from: classes.dex */
public final class b extends UIComponent {

    /* renamed from: d */
    public final String f110495d;

    /* renamed from: e */
    public boolean f110496e;

    /* renamed from: f */
    public String f110497f;

    /* renamed from: g */
    public String f110498g;

    /* renamed from: h */
    public View f110499h;

    /* renamed from: i */
    public m86 f110500i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110495d = "Finder.FinderGameFinishUIC";
        this.f110496e = true;
        this.f110497f = "";
        this.f110498g = "";
    }

    public final View B3() {
        View view = this.f110499h;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    public final void C3() {
        View viewB3 = B3();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewB3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameFinishUIC", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewB3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameFinishUIC", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void D3(boolean z16, String title, String desc) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        this.f110496e = z16;
        this.f110497f = title;
        this.f110498g = desc;
    }

    public final void E3() {
        WeImageView weImageView = (WeImageView) B3().findViewById(R.id.g6b);
        if (this.f110496e) {
            weImageView.setImageResource(R.raw.finder_live_icon);
            weImageView.setIconColor(getResources().getColor(R.color.oq));
        } else {
            weImageView.setImageResource(R.raw.icons_filled_error);
            weImageView.setIconColor(getResources().getColor(R.color.oq));
        }
        ((TextView) B3().findViewById(R.id.g6g)).setText(this.f110497f);
        ((TextView) B3().findViewById(R.id.g6a)).setText(this.f110498g);
        B3().findViewById(R.id.g68).setOnClickListener(new a(this));
        View viewB3 = B3();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewB3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameFinishUIC", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewB3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameFinishUIC", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View viewFindViewById = findViewById(R.id.g67);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f110499h = viewFindViewById;
        m86 m86Var = new m86();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_FROM_THIRD_PARTY_SHARE");
        if (byteArrayExtra == null) {
            m86Var = null;
        } else {
            try {
                m86Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        this.f110500i = m86Var;
    }
}
