package vk2;

import com.tencent.mm.sdk.platformtools.m2;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class j implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f383788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f383789e;

    public j(String str, String str2) {
        this.f383788d = str;
        this.f383789e = str2;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        String str = this.f383788d;
        boolean z16 = str.length() == 0;
        String str2 = this.f383789e;
        if (z16) {
            g4Var.f(1001, str2);
        } else {
            g4Var.f(1001, str2);
        }
        m2.j("FinderLiveShoppingEditAdapter", "promotingWording:" + str, null);
    }
}
