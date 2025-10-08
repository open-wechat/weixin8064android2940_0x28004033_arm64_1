package com.tencent.mm.plugin.profile.half_screen;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/profile/half_screen/PhonePreviewUI;", "Lcom/tencent/mm/plugin/profile/half_screen/BaseRemarkUI;", "Landroid/widget/LinearLayout;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class PhonePreviewUI extends BaseRemarkUI<LinearLayout> {
    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean M6() {
        return false;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public View O6(String username, d3 contact) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(contact, "contact");
        List listH = com.tencent.mm.plugin.profile.j1.f144791a.h(contact, getIntent());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, 0, 0, is4.a.f(linearLayout.getContext(), R.dimen.amq));
        ArrayList arrayList = (ArrayList) listH;
        if (true ^ arrayList.isEmpty()) {
            View view = new View(getContext());
            view.setBackgroundColor(is4.a.d(view.getContext(), R.color.FG_3));
            linearLayout.addView(view, -1, is4.a.f(getContext(), R.dimen.f36456bg));
        }
        m2.j("MicroMsg.PhonePreviewUI", "phone list size: " + arrayList.size(), null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            View viewInflate = ad.b(getContext()).inflate(R.layout.f44790e13, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.snx)).setText(str);
            viewInflate.findViewById(R.id.snw).setOnClickListener(new b1(str, this));
            viewInflate.findViewById(R.id.snv).setOnClickListener(new c1(str, this));
            linearLayout.addView(viewInflate);
        }
        return linearLayout;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean Q6(d3 d3Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public long R6() {
        return -1L;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public int S6() {
        return R.string.gxv;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.ui.vas.VASActivity
    public boolean onClickDialogSpaceOnHalfScreenMode() {
        return false;
    }
}
