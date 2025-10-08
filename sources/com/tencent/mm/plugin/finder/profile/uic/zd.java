package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileQQMusicLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class zd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ de f117566d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd(de deVar) {
        super(0);
        this.f117566d = deVar;
    }

    @Override // di5.a
    public Object invoke() {
        de deVar = this.f117566d;
        String username = deVar.getUsername();
        String strE = np2.c.e(deVar.getContext());
        AppCompatActivity context = deVar.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        return new FinderProfileQQMusicLoader(23, username, strE, jzVar != null ? jzVar.J3() : null);
    }
}
