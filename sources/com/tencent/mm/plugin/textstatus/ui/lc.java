package com.tencent.mm.plugin.textstatus.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class lc extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f164140d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f164140d = new ArrayList();
    }

    public final void B3(String str) {
        if (str == null || wk5.n0.K(str)) {
            int i16 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusLikeUIC", "markLike: failed", null);
            return;
        }
        ArrayList arrayList = this.f164140d;
        if (!arrayList.contains(str)) {
            arrayList.add(str);
        }
        String str2 = "[markLike] statusId = " + str + ", likeList = " + arrayList;
        int i17 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusLikeUIC", str2, null);
    }

    public final void C3(String str) {
        if (str == null || wk5.n0.K(str)) {
            int i16 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusLikeUIC", "markLike: failed", null);
            return;
        }
        ArrayList arrayList = this.f164140d;
        if (arrayList.contains(str)) {
            arrayList.remove(str);
        }
        String str2 = "[markUnLike] statusId = " + str + ", likeList = " + arrayList;
        int i17 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusLikeUIC", str2, null);
    }
}
