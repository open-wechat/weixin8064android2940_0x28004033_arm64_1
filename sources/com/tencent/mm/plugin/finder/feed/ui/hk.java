package com.tencent.mm.plugin.finder.feed.ui;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class hk implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTestNumFormat f104371d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f104372e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f104373f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f104374g;

    public hk(FinderTestNumFormat finderTestNumFormat, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, kotlin.jvm.internal.f0 f0Var3) {
        this.f104371d = finderTestNumFormat;
        this.f104372e = f0Var;
        this.f104373f = f0Var2;
        this.f104374g = f0Var3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        String string3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderTestNumFormat$initCommentConfig$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderTestNumFormat.D;
        FinderTestNumFormat finderTestNumFormat = this.f104371d;
        Editable text = ((MMEditText) ((oh5.n) finderTestNumFormat.f103821v).getValue()).getText();
        kotlin.jvm.internal.f0 f0Var = this.f104372e;
        if (text != null) {
            if (!(text.length() > 0)) {
                text = null;
            }
            if (text != null && (string3 = text.toString()) != null) {
                f0Var.f292775d = Integer.parseInt(string3);
            }
        }
        Editable text2 = ((MMEditText) ((oh5.n) finderTestNumFormat.f103822w).getValue()).getText();
        kotlin.jvm.internal.f0 f0Var2 = this.f104373f;
        if (text2 != null) {
            if (!(text2.length() > 0)) {
                text2 = null;
            }
            if (text2 != null && (string2 = text2.toString()) != null) {
                f0Var2.f292775d = Integer.parseInt(string2);
            }
        }
        Editable text3 = ((MMEditText) ((oh5.n) finderTestNumFormat.f103823x).getValue()).getText();
        kotlin.jvm.internal.f0 f0Var3 = this.f104374g;
        if (text3 != null) {
            Editable editable = text3.length() > 0 ? text3 : null;
            if (editable != null && (string = editable.toString()) != null) {
                f0Var3.f292775d = Integer.parseInt(string);
            }
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COMMENT_INTERVAL_INT_SYNC, Integer.valueOf(f0Var.f292775d));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COMMENT_INTERVAL_COUNT_INT_SYNC, Integer.valueOf(f0Var2.f292775d));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COMMENT_INTERVAL_SPEED_INT_SYNC, Integer.valueOf(f0Var3.f292775d));
        tw4.u7.makeText(finderTestNumFormat, "\u8bbe\u7f6e\u6210\u529f", 0).show();
        finderTestNumFormat.T6();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderTestNumFormat$initCommentConfig$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
