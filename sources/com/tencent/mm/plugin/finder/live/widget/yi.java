package com.tencent.mm.plugin.finder.live.widget;

import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class yi {

    /* renamed from: j, reason: collision with root package name */
    public static final HashSet f113697j = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f113698a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f113699b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.viewmodel.f6 f113700c;

    /* renamed from: d, reason: collision with root package name */
    public int f113701d;

    /* renamed from: e, reason: collision with root package name */
    public final View f113702e;

    /* renamed from: f, reason: collision with root package name */
    public CheckBox f113703f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f113704g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f113705h;

    /* renamed from: i, reason: collision with root package name */
    public String f113706i;

    public yi(MMActivity activity, ViewGroup licenseContainer, boolean z16, com.tencent.mm.plugin.finder.live.viewmodel.f6 callback) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(licenseContainer, "licenseContainer");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f113698a = activity;
        this.f113699b = z16;
        this.f113700c = callback;
        x52.nl nlVar = x52.nl.f420402a;
        this.f113701d = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_LIVE_KNOW_GAME_LICENSE_UPDATE_INT_SYNC, 0);
        this.f113706i = "";
        this.f113702e = licenseContainer;
        licenseContainer.setOnClickListener(new wi(this));
        View viewFindViewById = licenseContainer.findViewById(R.id.l0i);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f113703f = (CheckBox) viewFindViewById;
        b().setOnCheckedChangeListener(new xi(this));
        View viewFindViewById2 = licenseContainer.findViewById(R.id.l0k);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f113704g = textView;
        SpannableString spannableStringH = com.tencent.mm.plugin.finder.assist.b3.f96532a.h(activity, R.string.dgc, this.f113705h);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableStringH);
    }

    public final void a() {
        if (this.f113699b) {
            this.f113701d = 0;
        }
        int i16 = this.f113701d;
        View view = this.f113702e;
        if (i16 != 1) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveGamePostLicenseWidget", "checkLicenseState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveGamePostLicenseWidget", "checkLicenseState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveGamePostLicenseWidget", "checkLicenseState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveGamePostLicenseWidget", "checkLicenseState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        b().setChecked(true);
        this.f113700c.onChange();
    }

    public final CheckBox b() {
        CheckBox checkBox = this.f113703f;
        if (checkBox != null) {
            return checkBox;
        }
        kotlin.jvm.internal.o.o("checkBox");
        throw null;
    }
}
