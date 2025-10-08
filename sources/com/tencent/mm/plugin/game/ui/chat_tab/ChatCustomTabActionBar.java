package com.tencent.mm.plugin.game.ui.chat_tab;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class ChatCustomTabActionBar extends FrameLayout {

    /* renamed from: g */
    public static final /* synthetic */ int f132651g = 0;

    /* renamed from: d */
    public Context f132652d;

    /* renamed from: e */
    public View f132653e;

    /* renamed from: f */
    public TabLayout f132654f;

    public ChatCustomTabActionBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public final void a() {
        this.f132652d = getContext();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.bhw, (ViewGroup) this, false);
        View viewFindViewById = viewInflate.findViewById(R.id.actionbar_up_indicator);
        this.f132653e = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.game.ui.chat_tab.ChatCustomTabActionBar$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i16 = ChatCustomTabActionBar.f132651g;
                ChatCustomTabActionBar chatCustomTabActionBar = this.f132655d;
                chatCustomTabActionBar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/game/ui/chat_tab/ChatCustomTabActionBar", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", chatCustomTabActionBar, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/game/ui/chat_tab/ChatCustomTabActionBar", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", chatCustomTabActionBar, array2);
                ((Activity) chatCustomTabActionBar.f132652d).finish();
                ie0.a.h(chatCustomTabActionBar, "com/tencent/mm/plugin/game/ui/chat_tab/ChatCustomTabActionBar", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(chatCustomTabActionBar, "com/tencent/mm/plugin/game/ui/chat_tab/ChatCustomTabActionBar", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        this.f132654f = (TabLayout) viewInflate.findViewById(R.id.ofc);
        addView(viewInflate, new FrameLayout.LayoutParams(-1, nk.a(a3.f181960a)));
    }

    public final void b(ea.i iVar, int i16) {
        View view = iVar.f219940f;
        if (view == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.bgc);
        TextView textView2 = (TextView) iVar.f219940f.findViewById(R.id.nvo);
        String strTrim = iVar.f219937c.toString().trim();
        String strTrim2 = textView2.getText().toString().trim();
        textView.setText(strTrim);
        textView.setTypeface(Typeface.defaultFromStyle(i16));
        textView2.setText(strTrim2);
        textView2.setTypeface(Typeface.defaultFromStyle(i16));
    }

    public TabLayout getmTabs() {
        return this.f132654f;
    }

    public void setBackBtn(View.OnClickListener onClickListener) {
        this.f132653e.setOnClickListener(onClickListener);
    }

    public ChatCustomTabActionBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }
}
