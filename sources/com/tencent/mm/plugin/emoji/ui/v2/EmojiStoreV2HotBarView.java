package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;

/* loaded from: classes.dex */
public class EmojiStoreV2HotBarView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f92742d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f92743e;

    /* renamed from: f, reason: collision with root package name */
    public View f92744f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f92745g;

    /* renamed from: h, reason: collision with root package name */
    public View f92746h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f92747i;

    /* renamed from: m, reason: collision with root package name */
    public final View.OnClickListener f92748m;

    public EmojiStoreV2HotBarView(Context context) {
        super(context);
        this.f92748m = new j(this);
        a();
    }

    public void a() {
        View viewFindViewById = ((ViewGroup) ad.b(getContext()).inflate(R.layout.a7t, this)).findViewById(R.id.m7g);
        this.f92742d = viewFindViewById;
        this.f92743e = (TextView) viewFindViewById.findViewById(R.id.dbg);
        this.f92744f = this.f92742d.findViewById(R.id.dap);
        TextView textView = (TextView) this.f92742d.findViewById(R.id.dc9);
        this.f92745g = textView;
        textView.setText(((Object) getResources().getText(R.string.f47056bz0)) + " ");
        View viewFindViewById2 = this.f92742d.findViewById(R.id.cvd);
        this.f92746h = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new k(this));
        this.f92747i = (TextView) this.f92742d.findViewById(R.id.k_3);
        b();
        setMoreOnClickListener(this.f92748m);
        if (com.tencent.mm.plugin.emoji.model.o.a().f92195c) {
            this.f92743e.setText(R.string.bwh);
        } else {
            this.f92743e.setText(R.string.bwg);
        }
    }

    public void b() {
        boolean zBooleanValue = ((Boolean) j1.u().d().m(y2.USERINFO_EMOJI_STORE_NEW_DESIGNER_EMOJI_BOOLEAN, Boolean.FALSE)).booleanValue();
        TextView textView = this.f92747i;
        if (textView != null) {
            textView.setVisibility(zBooleanValue ? 0 : 8);
        }
    }

    @Override // android.view.View
    public View getRootView() {
        return this.f92742d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setDesignerCatalogViewPadding(boolean z16) {
        if (this.f92744f == null || z16) {
            return;
        }
        int iH = is4.a.h(getContext(), R.dimen.f36687hp);
        int iH2 = is4.a.h(getContext(), R.dimen.f36695hx);
        int iH3 = is4.a.h(getContext(), R.dimen.i_);
        this.f92744f.setPadding(iH3, iH, iH3, iH2);
    }

    public void setDesignerEmojiViewVisibility(int i16) {
        View view = this.f92746h;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2HotBarView", "setDesignerEmojiViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2HotBarView", "setDesignerEmojiViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void setMoreOnClickListener(View.OnClickListener onClickListener) {
        TextView textView = this.f92745g;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        View view = this.f92742d;
        if (view == null) {
            super.setVisibility(i16);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2HotBarView", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2HotBarView", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public EmojiStoreV2HotBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f92748m = new j(this);
        a();
    }

    public EmojiStoreV2HotBarView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f92748m = new j(this);
        a();
    }
}
