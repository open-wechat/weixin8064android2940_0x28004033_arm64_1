package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;

/* loaded from: classes9.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final ea.i f146923a;

    /* renamed from: b, reason: collision with root package name */
    public final int f146924b;

    /* renamed from: c, reason: collision with root package name */
    public final int f146925c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f146926d;

    public c0(Context context, ea.i tab, int i16, int i17, String titleName) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tab, "tab");
        kotlin.jvm.internal.o.g(titleName, "titleName");
        this.f146923a = tab;
        this.f146924b = i16;
        this.f146925c = i17;
        tab.f219935a = this;
        View viewInflate = ad.b(context).inflate(R.layout.f45344dd0, (ViewGroup) null);
        tab.e(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.nuw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f146926d = textView;
        textView.setText(titleName);
        oj.p0(textView.getPaint());
    }

    public final void a(boolean z16) {
        int i16 = z16 ? R.color.aca : R.color.acb;
        TextView textView = this.f146926d;
        textView.setTextColor(is4.a.d(textView.getContext(), i16));
    }

    public String toString() {
        return "MusicPickerTabItem(tabType=" + this.f146924b + ", tabIndex=" + this.f146925c + ')';
    }
}
