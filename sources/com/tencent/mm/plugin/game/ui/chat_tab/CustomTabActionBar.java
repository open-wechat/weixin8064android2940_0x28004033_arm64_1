package com.tencent.mm.plugin.game.ui.chat_tab;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class CustomTabActionBar extends FrameLayout {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f132675g = 0;

    /* renamed from: d, reason: collision with root package name */
    public Context f132676d;

    /* renamed from: e, reason: collision with root package name */
    public View f132677e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f132678f;

    public CustomTabActionBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public final void a() {
        this.f132676d = getContext();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.bhv, (ViewGroup) this, false);
        this.f132677e = viewInflate.findViewById(R.id.actionbar_up_indicator);
        TextView textView = (TextView) viewInflate.findViewById(R.id.obc);
        this.f132678f = textView;
        com.tencent.mm.ui.f.b(textView, R.dimen.f36392r);
        this.f132677e.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.game.ui.chat_tab.CustomTabActionBar$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i16 = CustomTabActionBar.f132675g;
                CustomTabActionBar customTabActionBar = this.f132679d;
                customTabActionBar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/game/ui/chat_tab/CustomTabActionBar", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", customTabActionBar, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/game/ui/chat_tab/CustomTabActionBar", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", customTabActionBar, array2);
                ((Activity) customTabActionBar.f132676d).finish();
                ie0.a.h(customTabActionBar, "com/tencent/mm/plugin/game/ui/chat_tab/CustomTabActionBar", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(customTabActionBar, "com/tencent/mm/plugin/game/ui/chat_tab/CustomTabActionBar", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        addView(viewInflate, new FrameLayout.LayoutParams(-1, nk.a(a3.f181960a)));
    }

    public void setBackBtn(View.OnClickListener onClickListener) {
        this.f132677e.setOnClickListener(onClickListener);
    }

    public void setTitle(int i16) {
        this.f132678f.setText(i16);
    }

    public void setTitle(String str) {
        this.f132678f.setText(str);
    }

    public CustomTabActionBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }
}
